package com.husj.farmacia.verificacion_cruzada.infraestructure.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import com.husj.farmacia.verificacion_cruzada.infraestructure.entities.MedEntity;
import com.husj.farmacia.verificacion_cruzada.infraestructure.entities.MedEntityId;
import com.husj.farmacia.verificacion_cruzada.infraestructure.repositories.MedRepository;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.husj.farmacia.verificacion_cruzada.data.Med;

@Service
public class MedsService {

    private final JdbcTemplate dinamicaDataSource;
    private final MedRepository medRepository;

    public MedsService(JdbcTemplate dinamicaDataSource, MedRepository medRepository) {
        this.dinamicaDataSource = dinamicaDataSource;
        this.medRepository = medRepository;
    }

    public List<Med> listAllMeds(String pattern) {
        List<Med> medicaList = dinamicaDataSource.query(
                """
                            SELECT
                                pr.OID as id,
                                pr.iprcodigo AS codigo,
                                pr.iprpriact AS principioActivo,
                                pr.IPRFORFAR AS formaFarmaceutica,
                                pr.IPRCONCEN AS concentracion,
                                lot.ILSCODIGO AS lote,
                                lot.ILSFECVEN AS vencimiento,
                                pr.IPRPRESCOM AS presentacionComercial,
                                pr.IPRREGSAN AS registroSanitario,
                                inn.IFICANTID AS cantidad,
                                alm.IALNOMBRE AS almacen
                            FROM INNFISICO inn
                            INNER JOIN INNPRODUC pr ON pr.oid = inn.INNPRODUC
                            INNER JOIN INNLOTSER lot ON lot.oid = inn.INNLOTSER
                            INNER JOIN INNALMACE alm ON alm.oid = inn.INNALMACE
                            WHERE alm.IALNOMBRE LIKE 'BODEGA FARMACIA'
                            AND pr.IPRTIPPRO = 2
                            AND lot.ILSFECVEN >= GETDATE()
                            AND pr.iprpriact LIKE ?
                        """,
                (rs, rowNum) -> new Med(
                        rs.getInt("id"),
                        rs.getString("codigo"),
                        rs.getString("principioActivo"),
                        rs.getString("formaFarmaceutica"),
                        rs.getString("concentracion"),
                        rs.getString("lote"),
                        rs.getDate("vencimiento"),
                        rs.getString("presentacionComercial"),
                        rs.getString("registroSanitario"),
                        rs.getInt("cantidad"),
                        rs.getString("almacen")),
                "%" + pattern + "%");
        return medicaList;
    }

    public List<String> generateBarCodes(List<Med> meds) {
        List<String> codes = new ArrayList<>();
        meds.forEach(med -> {
            codes.add(this.getBarCodeFromMed(med.getId(), med.getLote(), med.getCodigo()));
        });
        return codes;
    }

    public Med getMedFromDinamica(String medId) {
        List<Med> medicaList = dinamicaDataSource.query(
                """
                            SELECT
                                pr.OID AS id,
                                pr.iprcodigo AS codigo,
                                pr.iprpriact AS principioActivo,
                                pr.IPRFORFAR AS formaFarmaceutica,
                                pr.IPRCONCEN AS concentracion,
                                lot.ILSCODIGO AS lote,
                                lot.ILSFECVEN AS vencimiento,
                                pr.IPRPRESCOM AS presentacionComercial,
                                pr.IPRREGSAN AS registroSanitario,
                                inn.IFICANTID AS cantidad,
                                alm.IALNOMBRE AS almacen
                            FROM INNFISICO inn
                            INNER JOIN INNPRODUC pr ON pr.oid = inn.INNPRODUC
                            INNER JOIN INNLOTSER lot ON lot.oid = inn.INNLOTSER
                            INNER JOIN INNALMACE alm ON alm.oid = inn.INNALMACE
                            WHERE pr.IPRTIPPRO = 2
                            AND alm.IALNOMBRE LIKE 'BODEGA FARMACIA'
                            AND pr.iprcodigo = ?
                        """,
                (rs, rowNum) -> new Med(
                        rs.getInt("id"),
                        rs.getString("codigo"),
                        rs.getString("principioActivo"),
                        rs.getString("formaFarmaceutica"),
                        rs.getString("concentracion"),
                        rs.getString("lote"),
                        rs.getDate("vencimiento"),
                        rs.getString("presentacionComercial"),
                        rs.getString("registroSanitario"),
                        rs.getInt("cantidad"),
                        rs.getString("almacen")),
                medId);
        return medicaList.isEmpty() ? null : medicaList.get(0);
    }

    public Med getMedFromDinamica(String medId, String codigo, String lote) {
        List<Med> medicaList = dinamicaDataSource.query(
                """
                            SELECT
                                pr.OID AS id,
                                pr.iprcodigo AS codigo,
                                pr.iprpriact AS principioActivo,
                                pr.IPRFORFAR AS formaFarmaceutica,
                                pr.IPRCONCEN AS concentracion,
                                lot.ILSCODIGO AS lote,
                                lot.ILSFECVEN AS vencimiento,
                                pr.IPRPRESCOM AS presentacionComercial,
                                pr.IPRREGSAN AS registroSanitario,
                                inn.IFICANTID AS cantidad,
                                alm.IALNOMBRE AS almacen
                            FROM INNFISICO inn
                            INNER JOIN INNPRODUC pr ON pr.oid = inn.INNPRODUC
                            INNER JOIN INNLOTSER lot ON lot.oid = inn.INNLOTSER
                            INNER JOIN INNALMACE alm ON alm.oid = inn.INNALMACE
                            WHERE alm.IALNOMBRE LIKE 'BODEGA FARMACIA'
                            AND pr.IPRTIPPRO = 2
                            AND pr.OID = ?
                            AND pr.iprcodigo = ?
                            AND lot.ILSCODIGO = ?
                        """,
                (rs, rowNum) -> new Med(
                        rs.getInt("id"),
                        rs.getString("codigo"),
                        rs.getString("principioActivo"),
                        rs.getString("formaFarmaceutica"),
                        rs.getString("concentracion"),
                        rs.getString("lote"),
                        rs.getDate("vencimiento"),
                        rs.getString("presentacionComercial"),
                        rs.getString("registroSanitario"),
                        rs.getInt("cantidad"),
                        rs.getString("almacen")),
                medId, codigo, lote);
        return medicaList.isEmpty() ? null : medicaList.get(0);
    }

    public String getBarCodeFromMed(Integer medId, String lote, String codigo) {
        MedEntityId entityId = new MedEntityId();
        entityId.setId(medId);
        entityId.setLote(lote);
        entityId.setCodigo(codigo);

        Optional<MedEntity> medEntity = this.medRepository.findById(entityId);
        if (medEntity.isEmpty()) {
            // Si no existe, se crea un nuevo registro
            this.medRepository.save(new MedEntity(entityId, null));
            medEntity = this.medRepository.findById(entityId);
        }

        MedEntity entity = medEntity.get();
        String barCode = entity.getBarCode();

        if (barCode == null) {
            // Si no tiene código, lo generamos
            Med med = this.getMedFromDinamica(codigo);
            String newBarCode = med.generateGS1Data();
            entity.setBarCode(newBarCode);
            medRepository.save(entity);
        }

        return entity.getBarCode();
    }

}

package com.husj.farmacia.verificacion_cruzada.infraestructure.entities;

import jakarta.persistence.Embeddable;
import java.io.Serializable;

@Embeddable
public class MedEntityId implements Serializable {
    private Integer id;
    private String lote;
    private String codigo;

    public MedEntityId() {}

    public MedEntityId(Integer id, String lote, String codigo) {
        this.id = id;
        this.lote = lote;
        this.codigo = codigo;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }

    public String getLote() { return lote; }
    public void setLote(String lote) { this.lote = lote; }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }


    // hashCode y equals deben ser implementados para que JPA funcione correctamente
    @Override
    public int hashCode() {
        return id.hashCode() + lote.hashCode() + codigo.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        MedEntityId that = (MedEntityId) obj;
        return id.equals(that.id) && lote.equals(that.lote) && codigo.equals(that.codigo);
    }
}

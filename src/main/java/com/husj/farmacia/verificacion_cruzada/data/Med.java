package com.husj.farmacia.verificacion_cruzada.data;

import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.util.Date;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.datamatrix.DataMatrixWriter;
import com.google.zxing.pdf417.PDF417Writer;
public class Med {
    private Integer id;                     // Id dentro de dinámica
    private String codigo;                 // Código del medicamento
    private String principioActivo;        // Principio activo del medicamento
    private String formaFarmaceutica;      // Forma farmacéutica
    private String concentracion;          // Concentración del medicamento
    private String lote;                   // Código de lote
    private Date vencimiento;              // Fecha de vencimiento
    private String presentacionComercial;  // Presentación comercial
    private String registroSanitario;      // Registro sanitario
    private int cantidad;                  // Cantidad disponible
    private String almacen;                // Ubicación o almacén

    public Med() {}

    public Med(Integer id, String codigo, String principioActivo, String formaFarmaceutica,
               String concentracion, String lote, Date vencimiento, String presentacionComercial,
               String registroSanitario, int cantidad, String almacen) {
        this.id = id;
        this.codigo = codigo;
        this.principioActivo = principioActivo;
        this.formaFarmaceutica = formaFarmaceutica;
        this.concentracion = concentracion;
        this.lote = lote;
        this.vencimiento = vencimiento;
        this.presentacionComercial = presentacionComercial;
        this.registroSanitario = registroSanitario;
        this.cantidad = cantidad;
        this.almacen = almacen;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    
    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }
    
    public String getLote() { return lote; }
    public void setLote(String lote) { this.lote = lote; }
    
    public String getPrincipioActivo() { return principioActivo; }
    public void setPrincipioActivo(String principioActivo) { this.principioActivo = principioActivo; }
    
    public String getFormaFarmaceutica() { return formaFarmaceutica; }
    public void setFormaFarmaceutica(String formaFarmaceutica) { this.formaFarmaceutica = formaFarmaceutica; }
    
    public String getConcentracion() { return concentracion; }
    public void setConcentracion(String concentracion) { this.concentracion = concentracion; }
    
    public Date getVencimiento() { return vencimiento; }
    public void setVencimiento(Date vencimiento) { this.vencimiento = vencimiento; }
    
    public String getPresentacionComercial() { return presentacionComercial; }
    public void setPresentacionComercial(String presentacionComercial) { this.presentacionComercial = presentacionComercial; }
    
    public String getRegistroSanitario() { return registroSanitario; }
    public void setRegistroSanitario(String registroSanitario) { this.registroSanitario = registroSanitario; }
    
    public int getCantidad() { return cantidad; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }
    
    public String getAlmacen() { return almacen; }
    public void setAlmacen(String almacen) { this.almacen = almacen; }

    public String generateGS1Data() {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS");
        // Formatear la fecha
        String vencimientoFormatted = dateFormat.format(vencimiento);

        // Formato GS1 (con identificadores de aplicación)
        String gs1Data = "(01)" + codigo                   // GTIN (AI 01)
                + "(17)" + vencimientoFormatted           // Fecha de vencimiento (AI 17)
                + "(10)" + lote                           // Lote (AI 10)
                + "(240)" + principioActivo               // Principio activo (AI 240)
                + "(91)" + almacen;                       // Almacén (ejemplo de AI personalizado 91)

        return gs1Data;
    }

    // Método para generar la imagen DataMatrix con los datos GS1
    private void generateDataMatrixImage(String data, Path filePath) throws Exception {
        int width = 200;   // Anchura de la imagen
        int height = 200;  // Altura de la imagen

        DataMatrixWriter dataMatrixWriter = new DataMatrixWriter();
        BitMatrix bitMatrix = dataMatrixWriter.encode(data, BarcodeFormat.DATA_MATRIX, width, height);

        // Guarda la imagen en formato PNG
        MatrixToImageWriter.writeToPath(bitMatrix, "PNG", filePath);
    }

    // Método para generar el código DataMatrix y guardarlo
    public void generateBarcode() {
        String gs1Data = generateGS1Data(); // Generar los datos en formato GS1
        Path filePath = Paths.get("C:/Users/dm312/Downloads", "codigo_gs1_" + codigo + ".png");

        try {
            generateDataMatrixImage(gs1Data, filePath); // Generar y guardar el DataMatrix
            System.out.println("Código GS1 DataMatrix generado exitosamente en: " + filePath);
        } catch (Exception e) {
            System.err.println("Error generando el código de barras: " + e.getMessage());
        }
    }

}


package com.mycompany.proyectosis2.modelo;

import java.math.BigDecimal;

public class OrdenanzaExcel {

    private int filaExcel;
    private int idOrdenanza;
    private String concepto;
    private String subconcepto;
    private String descripcion;
    private String pueblo;
    private String tipoCalculo;
    private String acumulable;
    private BigDecimal precioFijo;
    private BigDecimal kgIncluidos;
    private BigDecimal precioKg;
    private BigDecimal porcentajeSobreOtroConcepto;
    private Integer sobreQueConcepto;
    private BigDecimal iva;

    public OrdenanzaExcel() {
        this.precioFijo = BigDecimal.ZERO;
        this.kgIncluidos = BigDecimal.ZERO;
        this.precioKg = BigDecimal.ZERO;
        this.porcentajeSobreOtroConcepto = BigDecimal.ZERO;
        this.iva = BigDecimal.ZERO;
    }

    public boolean esAcumulable() {
        return "S".equalsIgnoreCase(acumulable) || "SI".equalsIgnoreCase(acumulable);
    }

    public boolean tienePrecioFijo() {
        return precioFijo != null && precioFijo.compareTo(BigDecimal.ZERO) > 0;
    }

    public boolean tienePrecioKg() {
        return precioKg != null && precioKg.compareTo(BigDecimal.ZERO) > 0;
    }

    public boolean seCalculaSobreOtroConcepto() {
        return porcentajeSobreOtroConcepto != null
                && porcentajeSobreOtroConcepto.compareTo(BigDecimal.ZERO) > 0
                && sobreQueConcepto != null;
    }

    public int getFilaExcel() {
        return filaExcel;
    }

    public void setFilaExcel(int filaExcel) {
        this.filaExcel = filaExcel;
    }

    public int getIdOrdenanza() {
        return idOrdenanza;
    }

    public void setIdOrdenanza(int idOrdenanza) {
        this.idOrdenanza = idOrdenanza;
    }

    public String getConcepto() {
        return concepto;
    }

    public void setConcepto(String concepto) {
        this.concepto = concepto;
    }

    public String getSubconcepto() {
        return subconcepto;
    }

    public void setSubconcepto(String subconcepto) {
        this.subconcepto = subconcepto;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getPueblo() {
        return pueblo;
    }

    public void setPueblo(String pueblo) {
        this.pueblo = pueblo;
    }

    public String getTipoCalculo() {
        return tipoCalculo;
    }

    public void setTipoCalculo(String tipoCalculo) {
        this.tipoCalculo = tipoCalculo;
    }

    public String getAcumulable() {
        return acumulable;
    }

    public void setAcumulable(String acumulable) {
        this.acumulable = acumulable;
    }

    public BigDecimal getPrecioFijo() {
        return precioFijo;
    }

    public void setPrecioFijo(BigDecimal precioFijo) {
        this.precioFijo = precioFijo == null ? BigDecimal.ZERO : precioFijo;
    }

    public BigDecimal getKgIncluidos() {
        return kgIncluidos;
    }

    public void setKgIncluidos(BigDecimal kgIncluidos) {
        this.kgIncluidos = kgIncluidos == null ? BigDecimal.ZERO : kgIncluidos;
    }

    public BigDecimal getPrecioKg() {
        return precioKg;
    }

    public void setPrecioKg(BigDecimal precioKg) {
        this.precioKg = precioKg == null ? BigDecimal.ZERO : precioKg;
    }

    public BigDecimal getPorcentajeSobreOtroConcepto() {
        return porcentajeSobreOtroConcepto;
    }

    public void setPorcentajeSobreOtroConcepto(BigDecimal porcentajeSobreOtroConcepto) {
        this.porcentajeSobreOtroConcepto = porcentajeSobreOtroConcepto == null ? BigDecimal.ZERO : porcentajeSobreOtroConcepto;
    }

    public Integer getSobreQueConcepto() {
        return sobreQueConcepto;
    }

    public void setSobreQueConcepto(Integer sobreQueConcepto) {
        this.sobreQueConcepto = sobreQueConcepto;
    }

    public BigDecimal getIva() {
        return iva;
    }

    public void setIva(BigDecimal iva) {
        this.iva = iva == null ? BigDecimal.ZERO : iva;
    }
}
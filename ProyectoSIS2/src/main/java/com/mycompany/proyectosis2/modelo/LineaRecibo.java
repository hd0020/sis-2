package com.mycompany.proyectosis2.modelo;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Objects;

public class LineaRecibo {

    private String concepto;
    private String subconcepto;
    private BigDecimal kgIncluidos;
    private BigDecimal baseImponible;
    private BigDecimal porcentajeIVA;
    private BigDecimal importeIVA;
    private BigDecimal porcentajeBonificacion;
    private BigDecimal importeBonificacion;

    public LineaRecibo() {
        this.kgIncluidos = BigDecimal.ZERO;
        this.baseImponible = BigDecimal.ZERO;
        this.porcentajeIVA = BigDecimal.ZERO;
        this.importeIVA = BigDecimal.ZERO;
        this.porcentajeBonificacion = BigDecimal.ZERO;
        this.importeBonificacion = BigDecimal.ZERO;
    }

    public LineaRecibo(String concepto, String subconcepto, BigDecimal kgIncluidos, BigDecimal baseImponible, BigDecimal porcentajeIVA) {
        this();
        this.concepto = concepto;
        this.subconcepto = subconcepto;
        this.kgIncluidos = valorSeguro(kgIncluidos);
        this.baseImponible = valorSeguro(baseImponible);
        this.porcentajeIVA = valorSeguro(porcentajeIVA);
        recalcularImporteIVA();
    }

    public void aplicarBonificacion(BigDecimal porcentajeBonificacion) {
        this.porcentajeBonificacion = valorSeguro(porcentajeBonificacion);
        this.importeBonificacion = this.baseImponible
                .multiply(this.porcentajeBonificacion)
                .divide(BigDecimal.valueOf(100), 10, RoundingMode.HALF_UP);
        this.baseImponible = this.baseImponible.subtract(this.importeBonificacion);
        recalcularImporteIVA();
    }

    public void recalcularImporteIVA() {
        this.importeIVA = this.baseImponible
                .multiply(this.porcentajeIVA)
                .divide(BigDecimal.valueOf(100), 10, RoundingMode.HALF_UP);
    }

    public BigDecimal getTotalLinea() {
        return baseImponible.add(importeIVA);
    }

    private static BigDecimal valorSeguro(BigDecimal valor) {
        return valor == null ? BigDecimal.ZERO : valor;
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

    public BigDecimal getKgIncluidos() {
        return kgIncluidos;
    }

    public void setKgIncluidos(BigDecimal kgIncluidos) {
        this.kgIncluidos = valorSeguro(kgIncluidos);
    }

    public BigDecimal getBaseImponible() {
        return baseImponible;
    }

    public void setBaseImponible(BigDecimal baseImponible) {
        this.baseImponible = valorSeguro(baseImponible);
        recalcularImporteIVA();
    }

    public BigDecimal getPorcentajeIVA() {
        return porcentajeIVA;
    }

    public void setPorcentajeIVA(BigDecimal porcentajeIVA) {
        this.porcentajeIVA = valorSeguro(porcentajeIVA);
        recalcularImporteIVA();
    }

    public BigDecimal getImporteIVA() {
        return importeIVA;
    }

    public void setImporteIVA(BigDecimal importeIVA) {
        this.importeIVA = valorSeguro(importeIVA);
    }

    public BigDecimal getPorcentajeBonificacion() {
        return porcentajeBonificacion;
    }

    public void setPorcentajeBonificacion(BigDecimal porcentajeBonificacion) {
        this.porcentajeBonificacion = valorSeguro(porcentajeBonificacion);
    }

    public BigDecimal getImporteBonificacion() {
        return importeBonificacion;
    }

    public void setImporteBonificacion(BigDecimal importeBonificacion) {
        this.importeBonificacion = valorSeguro(importeBonificacion);
    }

    @Override
    public String toString() {
        return "LineaRecibo{" +
                "concepto='" + concepto + '\'' +
                ", subconcepto='" + subconcepto + '\'' +
                ", kgIncluidos=" + kgIncluidos +
                ", baseImponible=" + baseImponible +
                ", porcentajeIVA=" + porcentajeIVA +
                ", importeIVA=" + importeIVA +
                ", porcentajeBonificacion=" + porcentajeBonificacion +
                ", importeBonificacion=" + importeBonificacion +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof LineaRecibo)) {
            return false;
        }
        LineaRecibo that = (LineaRecibo) o;
        return Objects.equals(concepto, that.concepto)
                && Objects.equals(subconcepto, that.subconcepto)
                && Objects.equals(kgIncluidos, that.kgIncluidos)
                && Objects.equals(baseImponible, that.baseImponible)
                && Objects.equals(porcentajeIVA, that.porcentajeIVA)
                && Objects.equals(importeIVA, that.importeIVA)
                && Objects.equals(porcentajeBonificacion, that.porcentajeBonificacion)
                && Objects.equals(importeBonificacion, that.importeBonificacion);
    }

    @Override
    public int hashCode() {
        return Objects.hash(concepto, subconcepto, kgIncluidos, baseImponible, porcentajeIVA, importeIVA, porcentajeBonificacion, importeBonificacion);
    }
}
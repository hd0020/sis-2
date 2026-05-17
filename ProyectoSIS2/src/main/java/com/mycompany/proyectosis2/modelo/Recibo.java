package com.mycompany.proyectosis2.modelo;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class Recibo {

    private int idRecibo;
    private int idFilaExcel;

    private String nombre;
    private String primerApellido;
    private String segundoApellido;
    private String nif;
    private String iban;
    private String direccion;
    private String email;

    private LocalDate fechaAlta;
    private LocalDate fechaBaja;
    private LocalDate fechaRecibo;
    private LocalDate fechaPadron;

    private String exencion;
    private BigDecimal porcentajeBonificacion;
    private String tipoCalculo;
    private int kgGenerados;

    private BigDecimal totalBaseImponible;
    private BigDecimal totalIVA;
    private BigDecimal totalRecibo;

    private final List<LineaRecibo> lineas;

    public Recibo() {
        this.lineas = new ArrayList<>();
        this.exencion = "N";
        this.porcentajeBonificacion = BigDecimal.ZERO;
        this.totalBaseImponible = BigDecimal.ZERO;
        this.totalIVA = BigDecimal.ZERO;
        this.totalRecibo = BigDecimal.ZERO;
    }

    public void agregarLinea(LineaRecibo linea) {
        if (linea != null) {
            this.lineas.add(linea);
            recalcularTotales();
        }
    }

    public void limpiarLineas() {
        this.lineas.clear();
        recalcularTotales();
    }

    public void recalcularTotales() {
        BigDecimal base = BigDecimal.ZERO;
        BigDecimal iva = BigDecimal.ZERO;

        for (LineaRecibo linea : lineas) {
            base = base.add(linea.getBaseImponible());
            iva = iva.add(linea.getImporteIVA());
        }

        this.totalBaseImponible = base;
        this.totalIVA = iva;
        this.totalRecibo = esExento() ? BigDecimal.ZERO : base.add(iva);
    }

    public boolean esExento() {
        return "S".equalsIgnoreCase(exencion) || "SI".equalsIgnoreCase(exencion);
    }

    public String getApellidosCompletos() {
        StringBuilder sb = new StringBuilder();

        if (primerApellido != null && !primerApellido.isBlank()) {
            sb.append(primerApellido.trim());
        }

        if (segundoApellido != null && !segundoApellido.isBlank()) {
            if (sb.length() > 0) {
                sb.append(' ');
            }
            sb.append(segundoApellido.trim());
        }

        return sb.toString();
    }

    public int getIdRecibo() {
        return idRecibo;
    }

    public void setIdRecibo(int idRecibo) {
        this.idRecibo = idRecibo;
    }

    public int getIdFilaExcel() {
        return idFilaExcel;
    }

    public void setIdFilaExcel(int idFilaExcel) {
        this.idFilaExcel = idFilaExcel;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPrimerApellido() {
        return primerApellido;
    }

    public void setPrimerApellido(String primerApellido) {
        this.primerApellido = primerApellido;
    }

    public String getSegundoApellido() {
        return segundoApellido;
    }

    public void setSegundoApellido(String segundoApellido) {
        this.segundoApellido = segundoApellido;
    }

    public String getNif() {
        return nif;
    }

    public void setNif(String nif) {
        this.nif = nif;
    }

    public String getIban() {
        return iban;
    }

    public void setIban(String iban) {
        this.iban = iban;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    
    public LocalDate getFechaAlta() {
        return fechaAlta;
    }

    public void setFechaAlta(LocalDate fechaAlta) {
        this.fechaAlta = fechaAlta;
    }

    public LocalDate getFechaBaja() {
        return fechaBaja;
    }

    public void setFechaBaja(LocalDate fechaBaja) {
        this.fechaBaja = fechaBaja;
    }

    public LocalDate getFechaRecibo() {
        return fechaRecibo;
    }

    public void setFechaRecibo(LocalDate fechaRecibo) {
        this.fechaRecibo = fechaRecibo;
    }

    public LocalDate getFechaPadron() {
        return fechaPadron;
    }

    public void setFechaPadron(LocalDate fechaPadron) {
        this.fechaPadron = fechaPadron;
    }

    public String getExencion() {
        return exencion;
    }

    public void setExencion(String exencion) {
        this.exencion = exencion;
        recalcularTotales();
    }

    public BigDecimal getPorcentajeBonificacion() {
        return porcentajeBonificacion;
    }

    public void setPorcentajeBonificacion(BigDecimal porcentajeBonificacion) {
        this.porcentajeBonificacion = porcentajeBonificacion == null ? BigDecimal.ZERO : porcentajeBonificacion;
    }

    public String getTipoCalculo() {
        return tipoCalculo;
    }

    public void setTipoCalculo(String tipoCalculo) {
        this.tipoCalculo = tipoCalculo;
    }

    public int getKgGenerados() {
        return kgGenerados;
    }

    public void setKgGenerados(int kgGenerados) {
        this.kgGenerados = kgGenerados;
    }

    public BigDecimal getTotalBaseImponible() {
        return totalBaseImponible;
    }

    public void setTotalBaseImponible(BigDecimal totalBaseImponible) {
        this.totalBaseImponible = totalBaseImponible == null ? BigDecimal.ZERO : totalBaseImponible;
    }

    public BigDecimal getTotalIVA() {
        return totalIVA;
    }

    public void setTotalIVA(BigDecimal totalIVA) {
        this.totalIVA = totalIVA == null ? BigDecimal.ZERO : totalIVA;
    }

    public BigDecimal getTotalRecibo() {
        return totalRecibo;
    }

    public void setTotalRecibo(BigDecimal totalRecibo) {
        this.totalRecibo = totalRecibo == null ? BigDecimal.ZERO : totalRecibo;
    }

    public List<LineaRecibo> getLineas() {
        return Collections.unmodifiableList(lineas);
    }

    @Override
    public String toString() {
        return "Recibo{" +
                "idRecibo=" + idRecibo +
                ", idFilaExcel=" + idFilaExcel +
                ", nombre='" + nombre + '\'' +
                ", primerApellido='" + primerApellido + '\'' +
                ", segundoApellido='" + segundoApellido + '\'' +
                ", nif='" + nif + '\'' +
                ", iban='" + iban + '\'' +
                ", kgGenerados=" + kgGenerados +
                ", totalBaseImponible=" + totalBaseImponible +
                ", totalIVA=" + totalIVA +
                ", totalRecibo=" + totalRecibo +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (!(o instanceof Recibo)) {
            return false;
        }
        Recibo recibo = (Recibo) o;
        return idRecibo == recibo.idRecibo;
    }

    @Override
    public int hashCode() {
        return Objects.hash(idRecibo);
    }
}
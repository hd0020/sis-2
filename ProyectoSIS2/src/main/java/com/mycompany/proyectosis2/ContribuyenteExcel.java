package com.mycompany.proyectosis2.modelo;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ContribuyenteExcel {

    private int filaExcel;
    private String direccion;
    private String numero;
    private String paisCCC;
    private String nombre;
    private String primerApellido;
    private String segundoApellido;
    private String nif;
    private String ccc;
    private String iban;
    private String email;
    private String exencion;
    private BigDecimal bonificacion;
    private int kgGenerados;
    private LocalDate fechaAlta;
    private LocalDate fechaBaja;
    private String conceptosACobrar;
    private List<Integer> idsConceptosACobrar;

    public ContribuyenteExcel() {
        this.bonificacion = BigDecimal.ZERO;
        this.idsConceptosACobrar = new ArrayList<>();
    }

    public boolean tieneDatosCorrectosParaRecibo() {
        return nif != null && !nif.isBlank() && iban != null && !iban.isBlank();
    }

    public boolean estaActivoEn(PeriodoImpositivo periodo) {
        return periodo.contribuyenteActivo(fechaAlta, fechaBaja);
    }

    public String getDireccionCompleta() {
        if (numero == null || numero.isBlank()) {
            return direccion == null ? "" : direccion;
        }

        if (direccion == null || direccion.isBlank()) {
            return numero;
        }

        return direccion + ", " + numero;
    }

    public String getNombreCompleto() {
        StringBuilder sb = new StringBuilder();

        if (nombre != null && !nombre.isBlank()) {
            sb.append(nombre.trim());
        }

        if (primerApellido != null && !primerApellido.isBlank()) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(primerApellido.trim());
        }

        if (segundoApellido != null && !segundoApellido.isBlank()) {
            if (sb.length() > 0) {
                sb.append(" ");
            }
            sb.append(segundoApellido.trim());
        }

        return sb.toString();
    }

    public boolean esExento() {
        return "S".equalsIgnoreCase(exencion) || "SI".equalsIgnoreCase(exencion);
    }

    private List<Integer> parsearConceptos(String texto) {
        List<Integer> ids = new ArrayList<>();

        if (texto == null || texto.isBlank()) {
            return ids;
        }

        String[] partes = texto.trim().split("\\s+");

        for (String parte : partes) {
            try {
                ids.add(Integer.parseInt(parte));
            } catch (NumberFormatException ignored) {
            }
        }

        return ids;
    }

    public int getFilaExcel() {
        return filaExcel;
    }

    public void setFilaExcel(int filaExcel) {
        this.filaExcel = filaExcel;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getPaisCCC() {
        return paisCCC;
    }

    public void setPaisCCC(String paisCCC) {
        this.paisCCC = paisCCC;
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

    public String getCcc() {
        return ccc;
    }

    public void setCcc(String ccc) {
        this.ccc = ccc;
    }

    public String getIban() {
        return iban;
    }

    public void setIban(String iban) {
        this.iban = iban;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getExencion() {
        return exencion;
    }

    public void setExencion(String exencion) {
        this.exencion = exencion;
    }

    public BigDecimal getBonificacion() {
        return bonificacion;
    }

    public void setBonificacion(BigDecimal bonificacion) {
        this.bonificacion = bonificacion == null ? BigDecimal.ZERO : bonificacion;
    }

    public int getKgGenerados() {
        return kgGenerados;
    }

    public void setKgGenerados(int kgGenerados) {
        this.kgGenerados = kgGenerados;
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

    public String getConceptosACobrar() {
        return conceptosACobrar;
    }

    public void setConceptosACobrar(String conceptosACobrar) {
        this.conceptosACobrar = conceptosACobrar;
        this.idsConceptosACobrar = parsearConceptos(conceptosACobrar);
    }

    public List<Integer> getIdsConceptosACobrar() {
        return Collections.unmodifiableList(idsConceptosACobrar);
    }
}
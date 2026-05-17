package com.mycompany.proyectosis2.modelo;

import java.time.LocalDate;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class PeriodoImpositivo {

    private static final Pattern FORMATO_PERIODO = Pattern.compile("^([1-4])T\\s+(\\d{4})$", Pattern.CASE_INSENSITIVE);

    private final int trimestre;
    private final int anio;
    private final LocalDate fechaInicio;
    private final LocalDate fechaFin;

    private PeriodoImpositivo(int trimestre, int anio) {
        this.trimestre = trimestre;
        this.anio = anio;

        int mesInicio = ((trimestre - 1) * 3) + 1;

        this.fechaInicio = LocalDate.of(anio, mesInicio, 1);
        this.fechaFin = fechaInicio.plusMonths(3).minusDays(1);
    }

    public static PeriodoImpositivo parsear(String entrada) {
        if (entrada == null) {
            throw new IllegalArgumentException("El periodo no puede estar vacío.");
        }

        Matcher matcher = FORMATO_PERIODO.matcher(entrada.trim().toUpperCase(Locale.ROOT));

        if (!matcher.matches()) {
            throw new IllegalArgumentException("Formato de periodo incorrecto. Ejemplo válido: 1T 2026");
        }

        int trimestre = Integer.parseInt(matcher.group(1));
        int anio = Integer.parseInt(matcher.group(2));

        return new PeriodoImpositivo(trimestre, anio);
    }

    public boolean incluye(LocalDate fecha) {
        return fecha != null && !fecha.isBefore(fechaInicio) && !fecha.isAfter(fechaFin);
    }

    public boolean contribuyenteActivo(LocalDate fechaAlta, LocalDate fechaBaja) {
        boolean altaAntesDeFin = fechaAlta == null || !fechaAlta.isAfter(fechaFin);
        boolean bajaDespuesDeInicio = fechaBaja == null || !fechaBaja.isBefore(fechaInicio);

        return altaAntesDeFin && bajaDespuesDeInicio;
    }

    public int getTrimestre() {
        return trimestre;
    }

    public int getAnio() {
        return anio;
    }

    public LocalDate getFechaInicio() {
        return fechaInicio;
    }

    public LocalDate getFechaFin() {
        return fechaFin;
    }

    public String getEtiqueta() {
        return trimestre + "T de " + anio;
    }

    @Override
    public String toString() {
        return trimestre + "T " + anio;
    }
}
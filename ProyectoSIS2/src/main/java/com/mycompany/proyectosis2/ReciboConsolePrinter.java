package com.mycompany.proyectosis2;

import com.mycompany.proyectosis2.modelo.LineaRecibo;
import com.mycompany.proyectosis2.modelo.PeriodoImpositivo;
import com.mycompany.proyectosis2.modelo.Recibo;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

public class ReciboConsolePrinter {

    private static final DateTimeFormatter FORMATO_FECHA = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public void imprimirRecibos(List<Recibo> recibos, PeriodoImpositivo periodo) {
        BigDecimal totalPadron = BigDecimal.ZERO;

        System.out.println("\n==============================");
        System.out.println("RECIBOS GENERADOS");
        System.out.println("==============================");
        System.out.println("Periodo: " + periodo.getEtiqueta());
        System.out.println("Fecha inicio: " + formatearFecha(periodo.getFechaInicio()));
        System.out.println("Fecha fin: " + formatearFecha(periodo.getFechaFin()));
        System.out.println();

        for (Recibo recibo : recibos) {
            totalPadron = totalPadron.add(recibo.getTotalRecibo());
            imprimirRecibo(recibo);
        }

        System.out.println("\n==============================");
        System.out.println("RESUMEN PADRÓN");
        System.out.println("==============================");
        System.out.println("Número total de recibos: " + recibos.size());
        System.out.println("Total padrón: " + formatearDecimal(totalPadron));
    }

    private void imprimirRecibo(Recibo recibo) {
        System.out.println("\n------------------------------------------------------------");
        System.out.println("RECIBO " + recibo.getIdRecibo());
        System.out.println("------------------------------------------------------------");

        System.out.println("Contribuyente:");
        System.out.println("Nombre: " + valorSeguro(recibo.getNombre()));
        System.out.println("Primer apellido: " + valorSeguro(recibo.getPrimerApellido()));
        System.out.println("Segundo apellido: " + valorSeguro(recibo.getSegundoApellido()));
        System.out.println("NIF/NIE: " + valorSeguro(recibo.getNif()));
        System.out.println("Dirección: " + valorSeguro(recibo.getDireccion()));
        System.out.println("IBAN: " + valorSeguro(recibo.getIban()));
        System.out.println("Fecha de alta: " + formatearFecha(recibo.getFechaAlta()));
        System.out.println("Exención: " + valorSeguro(recibo.getExencion()));
        System.out.println("Bonificación: " + formatearDecimal(recibo.getPorcentajeBonificacion()) + "%");

        System.out.println("\nDatos del recibo:");
        System.out.println("Fecha del recibo: " + formatearFecha(recibo.getFechaRecibo()));
        System.out.println("Fecha del padrón: " + formatearFecha(recibo.getFechaPadron()));
        System.out.println("Kg generados: " + recibo.getKgGenerados());
        System.out.println("Tipo de cálculo: " + valorSeguro(recibo.getTipoCalculo()));
        System.out.println("Base imponible total: " + formatearDecimal(recibo.getTotalBaseImponible()));
        System.out.println("IVA total: " + formatearDecimal(recibo.getTotalIVA()));
        System.out.println("Importe total del recibo: " + formatearDecimal(recibo.getTotalRecibo()));

        System.out.println("\nLíneas de recibo:");
        System.out.printf("%-22s %-22s %15s %12s %12s %15s%n",
                "Concepto",
                "Subconcepto",
                "Base",
                "IVA %",
                "IVA",
                "Bonificación %"
        );

        for (LineaRecibo linea : recibo.getLineas()) {
            System.out.printf("%-22s %-22s %15s %12s %12s %15s%n",
                    valorSeguro(linea.getConcepto()),
                    valorSeguro(linea.getSubconcepto()),
                    formatearDecimal(linea.getBaseImponible()),
                    formatearDecimal(linea.getPorcentajeIVA()),
                    formatearDecimal(linea.getImporteIVA()),
                    formatearDecimal(linea.getPorcentajeBonificacion())
            );
        }
    }

    private String formatearFecha(LocalDate fecha) {
        if (fecha == null) {
            return "";
        }

        return fecha.format(FORMATO_FECHA);
    }

    private String formatearDecimal(BigDecimal valor) {
        if (valor == null) {
            return "0.00";
        }

        return valor.setScale(2, RoundingMode.HALF_UP).toPlainString();
    }

    private String valorSeguro(String valor) {
        return valor == null ? "" : valor;
    }
}
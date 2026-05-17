package com.mycompany.proyectosis2;

import com.mycompany.proyectosis2.modelo.ContribuyenteExcel;
import com.mycompany.proyectosis2.modelo.DatosExcelRecibos;
import com.mycompany.proyectosis2.modelo.LineaRecibo;
import com.mycompany.proyectosis2.modelo.OrdenanzaExcel;
import com.mycompany.proyectosis2.modelo.PeriodoImpositivo;
import com.mycompany.proyectosis2.modelo.Recibo;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ReciboService {

    private static final int ID_INICIAL_RECIBO = 13889;

    public List<Recibo> generarRecibos(DatosExcelRecibos datos, PeriodoImpositivo periodo) {
        List<Recibo> recibos = new ArrayList<>();
        int idRecibo = ID_INICIAL_RECIBO;

        for (ContribuyenteExcel contribuyente : datos.getContribuyentes()) {
            if (!contribuyente.tieneDatosCorrectosParaRecibo()) {
                continue;
            }

            if (!contribuyente.estaActivoEn(periodo)) {
                continue;
            }

            List<OrdenanzaExcel> ordenanzas = datos.getOrdenanzasDeContribuyente(contribuyente);

            if (ordenanzas.isEmpty()) {
                continue;
            }

            Recibo recibo = crearReciboBase(contribuyente, periodo, idRecibo);
            recibo.setTipoCalculo(ordenanzas.get(0).getTipoCalculo());

            calcularLineas(recibo, contribuyente, ordenanzas);
            recibo.recalcularTotales();

            recibos.add(recibo);
            idRecibo++;
        }

        return recibos;
    }

    private Recibo crearReciboBase(ContribuyenteExcel contribuyente, PeriodoImpositivo periodo, int idRecibo) {
        Recibo recibo = new Recibo();

        recibo.setIdRecibo(idRecibo);
        recibo.setIdFilaExcel(contribuyente.getFilaExcel());
        recibo.setNombre(contribuyente.getNombre());
        recibo.setPrimerApellido(contribuyente.getPrimerApellido());
        recibo.setSegundoApellido(contribuyente.getSegundoApellido());
        recibo.setNif(contribuyente.getNif());
        recibo.setIban(contribuyente.getIban());
        recibo.setDireccion(contribuyente.getDireccionCompleta());
        recibo.setEmail(contribuyente.getEmail());
        recibo.setFechaAlta(contribuyente.getFechaAlta());
        recibo.setFechaBaja(contribuyente.getFechaBaja());
        recibo.setFechaPadron(periodo.getFechaFin());
        recibo.setFechaRecibo(LocalDate.now());
        recibo.setExencion(contribuyente.getExencion());
        recibo.setPorcentajeBonificacion(contribuyente.getBonificacion());
        recibo.setKgGenerados(contribuyente.getKgGenerados());

        return recibo;
    }

    private void calcularLineas(Recibo recibo, ContribuyenteExcel contribuyente, List<OrdenanzaExcel> ordenanzas) {
        Map<Integer, List<OrdenanzaExcel>> grupos = agruparPorIdOrdenanza(ordenanzas);
        Map<Integer, BigDecimal> basesPorConcepto = new LinkedHashMap<>();

        for (Map.Entry<Integer, List<OrdenanzaExcel>> entry : grupos.entrySet()) {
            if (!grupoCalculadoSobreOtroConcepto(entry.getValue())) {
                BigDecimal base = calcularConceptoDirecto(recibo, contribuyente, entry.getValue());
                basesPorConcepto.put(entry.getKey(), base);
            }
        }

        boolean generado;

        do {
            generado = false;

            for (Map.Entry<Integer, List<OrdenanzaExcel>> entry : grupos.entrySet()) {
                if (basesPorConcepto.containsKey(entry.getKey())) {
                    continue;
                }

                List<OrdenanzaExcel> grupo = entry.getValue();

                if (!grupoCalculadoSobreOtroConcepto(grupo)) {
                    continue;
                }

                OrdenanzaExcel ordenanza = grupo.get(0);
                Integer idConceptoReferencia = ordenanza.getSobreQueConcepto();

                if (idConceptoReferencia == null || !basesPorConcepto.containsKey(idConceptoReferencia)) {
                    continue;
                }

                BigDecimal baseReferencia = basesPorConcepto.get(idConceptoReferencia);
                BigDecimal base = baseReferencia
                        .multiply(ordenanza.getPorcentajeSobreOtroConcepto())
                        .divide(BigDecimal.valueOf(100), 10, RoundingMode.HALF_UP);

                LineaRecibo linea = new LineaRecibo(
                        ordenanza.getConcepto(),
                        ordenanza.getSubconcepto(),
                        BigDecimal.ZERO,
                        base,
                        ordenanza.getIva()
                );

                recibo.agregarLinea(linea);
                basesPorConcepto.put(entry.getKey(), base);
                generado = true;
            }

        } while (generado);
    }

    private BigDecimal calcularConceptoDirecto(Recibo recibo, ContribuyenteExcel contribuyente, List<OrdenanzaExcel> grupo) {
        boolean acumulable = grupo.stream().anyMatch(OrdenanzaExcel::esAcumulable);

        if (acumulable) {
            return calcularConceptoAcumulable(recibo, contribuyente, grupo);
        }

        return calcularConceptoNoAcumulable(recibo, contribuyente, grupo);
    }

    private BigDecimal calcularConceptoNoAcumulable(Recibo recibo, ContribuyenteExcel contribuyente, List<OrdenanzaExcel> grupo) {
        BigDecimal baseConcepto = BigDecimal.ZERO;
        int kgRestantes = contribuyente.getKgGenerados();

        for (OrdenanzaExcel ordenanza : grupo) {
            BigDecimal baseLinea = BigDecimal.ZERO;
            BigDecimal kgLinea = BigDecimal.ZERO;

            if (ordenanza.tienePrecioFijo()) {
                baseLinea = baseLinea.add(ordenanza.getPrecioFijo());

                int kgIncluidos = ordenanza.getKgIncluidos().intValue();

                if (kgIncluidos > 0) {
                    int kgDescontados = Math.min(kgRestantes, kgIncluidos);
                    kgRestantes -= kgDescontados;
                }
            }

            if (ordenanza.tienePrecioKg()) {
                int kgCobrados;

                if (ordenanza.tienePrecioFijo()) {
                    kgCobrados = Math.max(kgRestantes, 0);
                } else {
                    int limiteTramo = ordenanza.getKgIncluidos().intValue();
                    kgCobrados = Math.min(Math.max(kgRestantes, 0), limiteTramo);
                }

                kgLinea = BigDecimal.valueOf(kgCobrados);
                baseLinea = baseLinea.add(kgLinea.multiply(ordenanza.getPrecioKg()));
                kgRestantes -= kgCobrados;
            }

            LineaRecibo linea = new LineaRecibo(
                    ordenanza.getConcepto(),
                    ordenanza.getSubconcepto(),
                    kgLinea,
                    baseLinea,
                    ordenanza.getIva()
            );

            if (contribuyente.getBonificacion().compareTo(BigDecimal.ZERO) > 0) {
                linea.aplicarBonificacion(contribuyente.getBonificacion());
            }

            recibo.agregarLinea(linea);
            baseConcepto = baseConcepto.add(linea.getBaseImponible());
        }

        return baseConcepto;
    }

    private BigDecimal calcularConceptoAcumulable(Recibo recibo, ContribuyenteExcel contribuyente, List<OrdenanzaExcel> grupo) {
    BigDecimal baseConcepto = BigDecimal.ZERO;
    int kgGenerados = contribuyente.getKgGenerados();

    int kgIncluidosMinimo = 0;

    for (OrdenanzaExcel ordenanza : grupo) {
        if (ordenanza.tienePrecioFijo()) {
            kgIncluidosMinimo += ordenanza.getKgIncluidos().intValue();
        }
    }

    boolean kgCubiertosPorMinimo = kgGenerados <= kgIncluidosMinimo;
    int limiteAcumulado = kgIncluidosMinimo;
    boolean tramoAplicado = false;

    for (OrdenanzaExcel ordenanza : grupo) {
        BigDecimal baseLinea = BigDecimal.ZERO;
        BigDecimal kgLinea = BigDecimal.ZERO;

        if (ordenanza.tienePrecioFijo()) {
            baseLinea = ordenanza.getPrecioFijo();
        } else if (ordenanza.tienePrecioKg()) {
            limiteAcumulado += ordenanza.getKgIncluidos().intValue();

            if (!kgCubiertosPorMinimo && !tramoAplicado && kgGenerados <= limiteAcumulado) {
                kgLinea = BigDecimal.valueOf(kgGenerados);
                baseLinea = kgLinea.multiply(ordenanza.getPrecioKg());
                tramoAplicado = true;
            }
        }

        LineaRecibo linea = new LineaRecibo(
                ordenanza.getConcepto(),
                ordenanza.getSubconcepto(),
                kgLinea,
                baseLinea,
                ordenanza.getIva()
        );

        if (contribuyente.getBonificacion().compareTo(BigDecimal.ZERO) > 0) {
            linea.aplicarBonificacion(contribuyente.getBonificacion());
        }

        recibo.agregarLinea(linea);
        baseConcepto = baseConcepto.add(linea.getBaseImponible());
    }

    return baseConcepto;
    }

    private Map<Integer, List<OrdenanzaExcel>> agruparPorIdOrdenanza(List<OrdenanzaExcel> ordenanzas) {
        Map<Integer, List<OrdenanzaExcel>> grupos = new LinkedHashMap<>();

        for (OrdenanzaExcel ordenanza : ordenanzas) {
            grupos.computeIfAbsent(ordenanza.getIdOrdenanza(), id -> new ArrayList<>()).add(ordenanza);
        }

        return grupos;
    }

    private boolean grupoCalculadoSobreOtroConcepto(List<OrdenanzaExcel> grupo) {
        return !grupo.isEmpty() && grupo.get(0).seCalculaSobreOtroConcepto();
    }
}
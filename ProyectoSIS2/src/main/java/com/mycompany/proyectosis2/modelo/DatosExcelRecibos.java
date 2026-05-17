package com.mycompany.proyectosis2.modelo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class DatosExcelRecibos {

    private final List<ContribuyenteExcel> contribuyentes;
    private final List<OrdenanzaExcel> ordenanzas;
    private final Map<Integer, List<OrdenanzaExcel>> ordenanzasPorId;

    public DatosExcelRecibos(List<ContribuyenteExcel> contribuyentes, List<OrdenanzaExcel> ordenanzas) {
        this.contribuyentes = contribuyentes == null ? new ArrayList<>() : new ArrayList<>(contribuyentes);
        this.ordenanzas = ordenanzas == null ? new ArrayList<>() : new ArrayList<>(ordenanzas);
        this.ordenanzasPorId = new LinkedHashMap<>();
        cargarMapaOrdenanzas();
    }

    private void cargarMapaOrdenanzas() {
        for (OrdenanzaExcel ordenanza : ordenanzas) {
            ordenanzasPorId
                    .computeIfAbsent(ordenanza.getIdOrdenanza(), id -> new ArrayList<>())
                    .add(ordenanza);
        }
    }

    public List<OrdenanzaExcel> getOrdenanzasDeContribuyente(ContribuyenteExcel contribuyente) {
        List<OrdenanzaExcel> resultado = new ArrayList<>();

        if (contribuyente == null) {
            return resultado;
        }

        for (Integer idConcepto : contribuyente.getIdsConceptosACobrar()) {
            List<OrdenanzaExcel> lineas = ordenanzasPorId.get(idConcepto);

            if (lineas != null) {
                resultado.addAll(lineas);
            }
        }

        return resultado;
    }

    public Map<Integer, List<OrdenanzaExcel>> getOrdenanzasPorId() {
        Map<Integer, List<OrdenanzaExcel>> copia = new HashMap<>();

        for (Map.Entry<Integer, List<OrdenanzaExcel>> entry : ordenanzasPorId.entrySet()) {
            copia.put(entry.getKey(), Collections.unmodifiableList(entry.getValue()));
        }

        return Collections.unmodifiableMap(copia);
    }

    public List<ContribuyenteExcel> getContribuyentes() {
        return Collections.unmodifiableList(contribuyentes);
    }

    public List<OrdenanzaExcel> getOrdenanzas() {
        return Collections.unmodifiableList(ordenanzas);
    }
}
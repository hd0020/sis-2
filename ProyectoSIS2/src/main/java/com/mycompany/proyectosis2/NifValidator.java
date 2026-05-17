package com.mycompany.proyectosis2;

import java.util.HashSet;
import java.util.Set;
import org.apache.poi.ss.usermodel.Row;
import org.w3c.dom.Document;

public class NifValidator {

    private static final Set<String> nifProcesados = new HashSet<>();
    private static final String LETRAS = "TRWAGMYFPDXBNJZSQVHLCKE";

    public static void resetear() {
        nifProcesados.clear();
    }

    public static String validar(String nif, String nom, String a1, String a2,
                                 Document doc, int fila, Row filaExcel, int[] contadores) {

        if (nif == null || nif.trim().isEmpty()) {
            XmlManager.insertarErrorNIF(doc, fila, "", nom, a1, a2, "NIF BLANCO");
            contadores[0]++;
            return null;
        }

        String limpio = nif.toUpperCase().trim().replaceAll("[^0-9A-Z]", "");
        String corregido;

        if (esNifNieSinLetra(limpio)) {
            corregido = limpio + calcularLetra(limpio);
            Utils.actualizarCelda(filaExcel, 6, corregido);
        } else {
            if (!esFormatoNifNieCompleto(limpio)) {
                XmlManager.insertarErrorNIF(doc, fila, limpio, nom, a1, a2, "NIF ERRONEO");
                contadores[0]++;
                return null;
            }

            corregido = limpio.substring(0, 8) + calcularLetra(limpio.substring(0, 8));

            if (!limpio.equals(corregido)) {
                XmlManager.insertarErrorNIF(doc, fila, limpio, nom, a1, a2, "NIF ERRONEO");
                contadores[0]++;
                Utils.actualizarCelda(filaExcel, 6, corregido);
            }
        }

        if (nifProcesados.contains(corregido)) {
            XmlManager.insertarErrorNIF(doc, fila, corregido, nom, a1, a2, "NIF DUPLICADO");
            contadores[0]++;
            return null;
        }

        nifProcesados.add(corregido);
        return corregido;
    }

    private static boolean esNifNieSinLetra(String valor) {
        return valor.matches("[0-9]{8}") || valor.matches("[XYZ][0-9]{7}");
    }

    private static boolean esFormatoNifNieCompleto(String valor) {
        return valor.matches("[0-9]{8}[A-Z]") || valor.matches("[XYZ][0-9]{7}[A-Z]");
    }

    private static char calcularLetra(String cuerpo) {
        String baseCalculo = cuerpo
                .replace("X", "0")
                .replace("Y", "1")
                .replace("Z", "2");

        long numero = Long.parseLong(baseCalculo);
        return LETRAS.charAt((int) (numero % 23));
    }
}
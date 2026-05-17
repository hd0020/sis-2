package com.mycompany.proyectosis2;

import java.util.HashMap;
import java.util.Map;

import org.apache.poi.ss.usermodel.Row;

public class EmailGenerator {

    private static final Map<String, Integer> mapaEmails = new HashMap<>();

    public static void generar(Row fila, String nom, String ap1, String ap2, int col) {

        String clave = nom.substring(0,1).toLowerCase()
                + ap1.substring(0,1).toLowerCase()
                + (ap2.isEmpty() ? "" : ap2.substring(0,1).toLowerCase());

        int count = mapaEmails.getOrDefault(clave, 0);
        mapaEmails.put(clave, count + 1);

        Utils.actualizarCelda(fila, col,
                clave + String.format("%02d", count) + "@tasabasura2026.com");
    }
}
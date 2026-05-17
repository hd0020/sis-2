package com.mycompany.proyectosis2;

import java.math.BigInteger;
import java.util.Locale;
import org.apache.poi.ss.usermodel.Row;
import org.w3c.dom.Document;

public class CccValidator {

    private static final int[] PESOS = {1, 2, 4, 8, 5, 10, 9, 7, 3, 6};

    public static String validar(String ccc, String paisCCC, String nom, String ap1, String ap2,
                                 Document doc, int fila, Row filaExcel, int[] contadores) {

        String limpia = ccc == null ? "" : ccc.replaceAll("[^0-9]", "");

        if (limpia.length() != 20) {
            XmlManager.insertarErrorCCC(doc, fila, nom, ap1 + " " + ap2, ccc, "IMPOSIBLE GENERAR IBAN");
            contadores[1]++;
            contadores[2]++;
            return null;
        }

        String cccCorregido = corregirCCC(limpia);

        if (!limpia.equals(cccCorregido)) {
            XmlManager.insertarErrorCCC(doc, fila, nom, ap1 + " " + ap2, ccc, "CCC ERRONEO");
            contadores[1]++;
            Utils.actualizarCelda(filaExcel, 7, cccCorregido);
        }

        String pais = paisCCC == null ? "" : paisCCC.trim().toUpperCase(Locale.ROOT);

        if (!pais.matches("[A-Z]{2}")) {
            pais = "ES";
        }

        return generarIBAN(pais, cccCorregido);
    }

    private static String corregirCCC(String ccc) {
        String entidad = ccc.substring(0, 4);
        String oficina = ccc.substring(4, 8);
        String cuenta = ccc.substring(10, 20);

        String primerDigito = calcularDigitoControl("00" + entidad + oficina);
        String segundoDigito = calcularDigitoControl(cuenta);

        return entidad + oficina + primerDigito + segundoDigito + cuenta;
    }

    private static String calcularDigitoControl(String numero) {
        int suma = 0;

        for (int i = 0; i < numero.length(); i++) {
            suma += Character.getNumericValue(numero.charAt(i)) * PESOS[i];
        }

        int resto = suma % 11;
        int digito = 11 - resto;

        if (digito == 10) {
            return "1";
        }

        if (digito == 11) {
            return "0";
        }

        return String.valueOf(digito);
    }

    private static String generarIBAN(String pais, String ccc) {
        String paisNumerico = convertirPaisANumeros(pais);
        String numeroCalculo = ccc + paisNumerico + "00";

        BigInteger valor = new BigInteger(numeroCalculo);
        int resto = valor.mod(BigInteger.valueOf(97)).intValue();
        int digitosControl = 98 - resto;

        return pais + String.format("%02d", digitosControl) + ccc;
    }

    private static String convertirPaisANumeros(String pais) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < pais.length(); i++) {
            int valor = pais.charAt(i) - 'A' + 10;
            sb.append(valor);
        }

        return sb.toString();
    }
}
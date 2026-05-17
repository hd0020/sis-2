package com.mycompany.proyectosis2;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.w3c.dom.Document;

public class ExcelProcessor {

    public void procesar(String rutaExcel) {

        int[] contadores = new int[3];
        int contadorTotalCuentas = 0;

        NifValidator.resetear();

        try (FileInputStream fis = new FileInputStream(new File(rutaExcel));
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet hojaContribuyentes = workbook.getSheetAt(0);
            Sheet hojaOrdenanza = workbook.getSheetAt(1);

            for (Row r : hojaOrdenanza) {
                if (r != null) {
                    for (Cell cl : r) {
                        Utils.formatter.formatCellValue(cl);
                    }
                }
            }

            Document docNif = XmlManager.crearBaseXML("Contribuyentes");
            Document docCcc = XmlManager.crearBaseXML("Cuentas");

            for (int i = 1; i <= hojaContribuyentes.getLastRowNum(); i++) {

                Row fila = hojaContribuyentes.getRow(i);

                if (fila == null) {
                    continue;
                }

                String paisCCC = Utils.getCellValue(fila.getCell(2)).trim();
                String nombre = Utils.getCellValue(fila.getCell(3)).trim();
                String ap1 = Utils.getCellValue(fila.getCell(4)).trim();
                String ap2 = Utils.getCellValue(fila.getCell(5)).trim();
                String nif = Utils.getCellValue(fila.getCell(6)).trim();
                String ccc = Utils.getCellValue(fila.getCell(7)).trim();

                if (nombre.isEmpty() && nif.isEmpty()) {
                    continue;
                }

                contadorTotalCuentas++;

                String nifVal = NifValidator.validar(
                        nif, nombre, ap1, ap2, docNif, i, fila, contadores
                );

                String iban = CccValidator.validar(
                        ccc, paisCCC, nombre, ap1, ap2, docCcc, i, fila, contadores
                );

                if (nifVal != null && iban != null) {
                    Utils.actualizarCelda(fila, 8, iban);
                    EmailGenerator.generar(fila, nombre, ap1, ap2, 9);
                }
            }

            try (FileOutputStream fos = new FileOutputStream(rutaExcel)) {
                workbook.write(fos);
            }

            XmlManager.guardarXML(docNif, "resources/ErroresNifNie.xml");
            XmlManager.guardarXML(docCcc, "resources/ErroresCCC.xml");

            imprimirResumen(contadores, contadorTotalCuentas);

        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
        }
    }

    private void imprimirResumen(int[] contadores, int total) {
        System.out.println("\n========================================");
        System.out.println("RESUMEN");
        System.out.println("Errores NIF/NIE: " + contadores[0]);
        System.out.println("Total cuentas: " + total);
        System.out.println("Errores CCC: " + contadores[1]);
        System.out.println("Errores no subsanables: " + contadores[2]);
        System.out.println("========================================");
    }
}
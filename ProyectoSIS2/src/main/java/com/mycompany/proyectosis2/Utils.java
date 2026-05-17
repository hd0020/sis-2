package com.mycompany.proyectosis2;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;

public class Utils {

    public static final DataFormatter formatter = new DataFormatter();

    public static void actualizarCelda(Row fila, int col, String val) {
        Cell c = fila.getCell(col);
        if (c == null) {
            c = fila.createCell(col);
        }
        c.setCellValue(val);
    }

    public static String getCellValue(Cell cell) {
        return (cell == null) ? "" : formatter.formatCellValue(cell);
    }

    public static BigDecimal getCellBigDecimal(Cell cell) {
        String valor = getCellValue(cell).trim();

        if (valor.isBlank()) {
            return BigDecimal.ZERO;
        }

        valor = valor.replace("€", "")
                .replace("%", "")
                .replace(" ", "")
                .trim();

        if (valor.contains(",") && valor.contains(".")) {
            valor = valor.replace(".", "").replace(",", ".");
        } else {
            valor = valor.replace(",", ".");
        }

        try {
            return new BigDecimal(valor);
        } catch (NumberFormatException e) {
            return BigDecimal.ZERO;
        }
    }

    public static int getCellInteger(Cell cell) {
        return getCellBigDecimal(cell).intValue();
    }

    public static LocalDate getCellDate(Cell cell) {
        if (cell == null) {
            return null;
        }

        try {
            if (cell.getCellType() == org.apache.poi.ss.usermodel.CellType.NUMERIC) {
                return cell.getDateCellValue()
                        .toInstant()
                        .atZone(ZoneId.systemDefault())
                        .toLocalDate();
            }
        } catch (Exception ignored) {
        }

        String valor = getCellValue(cell).trim();

        if (valor.isBlank()) {
            return null;
        }

        DateTimeFormatter[] formatos = {
                DateTimeFormatter.ofPattern("d/M/yyyy"),
                DateTimeFormatter.ofPattern("dd/MM/yyyy"),
                DateTimeFormatter.ofPattern("yyyy-MM-dd")
        };

        for (DateTimeFormatter formato : formatos) {
            try {
                return LocalDate.parse(valor, formato);
            } catch (Exception ignored) {
            }
        }

        try {
            double excelDate = Double.parseDouble(valor.replace(",", "."));
            return DateUtil.getJavaDate(excelDate)
                    .toInstant()
                    .atZone(ZoneId.systemDefault())
                    .toLocalDate();
        } catch (Exception ignored) {
        }

        return null;
    }
}
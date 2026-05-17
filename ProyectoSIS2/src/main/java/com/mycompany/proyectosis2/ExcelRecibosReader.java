package com.mycompany.proyectosis2;

import com.mycompany.proyectosis2.modelo.ContribuyenteExcel;
import com.mycompany.proyectosis2.modelo.DatosExcelRecibos;
import com.mycompany.proyectosis2.modelo.OrdenanzaExcel;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelRecibosReader {

    public DatosExcelRecibos leer(String rutaExcel) {
        List<ContribuyenteExcel> contribuyentes = new ArrayList<>();
        List<OrdenanzaExcel> ordenanzas = new ArrayList<>();

        try (FileInputStream fis = new FileInputStream(new File(rutaExcel));
             Workbook workbook = new XSSFWorkbook(fis)) {

            Sheet hojaContribuyentes = workbook.getSheetAt(0);
            Sheet hojaOrdenanzas = workbook.getSheetAt(1);

            contribuyentes = leerContribuyentes(hojaContribuyentes);
            ordenanzas = leerOrdenanzas(hojaOrdenanzas);

        } catch (Exception e) {
            System.err.println("Error leyendo datos para recibos: " + e.getMessage());
        }

        return new DatosExcelRecibos(contribuyentes, ordenanzas);
    }

    private List<ContribuyenteExcel> leerContribuyentes(Sheet hoja) {
        List<ContribuyenteExcel> contribuyentes = new ArrayList<>();

        for (int i = 1; i <= hoja.getLastRowNum(); i++) {
            Row fila = hoja.getRow(i);

            if (fila == null || filaContribuyenteVacia(fila)) {
                continue;
            }

            ContribuyenteExcel contribuyente = new ContribuyenteExcel();

            contribuyente.setFilaExcel(fila.getRowNum() + 1);
            contribuyente.setDireccion(Utils.getCellValue(fila.getCell(0)).trim());
            contribuyente.setNumero(Utils.getCellValue(fila.getCell(1)).trim());
            contribuyente.setPaisCCC(Utils.getCellValue(fila.getCell(2)).trim());
            contribuyente.setNombre(Utils.getCellValue(fila.getCell(3)).trim());
            contribuyente.setPrimerApellido(Utils.getCellValue(fila.getCell(4)).trim());
            contribuyente.setSegundoApellido(Utils.getCellValue(fila.getCell(5)).trim());
            contribuyente.setNif(Utils.getCellValue(fila.getCell(6)).trim());
            contribuyente.setCcc(Utils.getCellValue(fila.getCell(7)).trim());
            contribuyente.setIban(Utils.getCellValue(fila.getCell(8)).trim());
            contribuyente.setEmail(Utils.getCellValue(fila.getCell(9)).trim());
            contribuyente.setExencion(Utils.getCellValue(fila.getCell(10)).trim());
            contribuyente.setBonificacion(Utils.getCellBigDecimal(fila.getCell(11)));
            contribuyente.setKgGenerados(Utils.getCellInteger(fila.getCell(12)));
            contribuyente.setFechaAlta(Utils.getCellDate(fila.getCell(13)));
            contribuyente.setFechaBaja(Utils.getCellDate(fila.getCell(14)));
            contribuyente.setConceptosACobrar(Utils.getCellValue(fila.getCell(15)).trim());

            contribuyentes.add(contribuyente);
        }

        return contribuyentes;
    }

    private List<OrdenanzaExcel> leerOrdenanzas(Sheet hoja) {
        List<OrdenanzaExcel> ordenanzas = new ArrayList<>();

        for (int i = 1; i <= hoja.getLastRowNum(); i++) {
            Row fila = hoja.getRow(i);

            if (fila == null || filaOrdenanzaVacia(fila)) {
                continue;
            }

            OrdenanzaExcel ordenanza = new OrdenanzaExcel();

            ordenanza.setFilaExcel(fila.getRowNum() + 1);
            ordenanza.setIdOrdenanza(Utils.getCellInteger(fila.getCell(0)));
            ordenanza.setConcepto(Utils.getCellValue(fila.getCell(1)).trim());
            ordenanza.setSubconcepto(Utils.getCellValue(fila.getCell(2)).trim());
            ordenanza.setDescripcion(Utils.getCellValue(fila.getCell(3)).trim());
            ordenanza.setPueblo(Utils.getCellValue(fila.getCell(4)).trim());
            ordenanza.setTipoCalculo(Utils.getCellValue(fila.getCell(5)).trim());
            ordenanza.setAcumulable(Utils.getCellValue(fila.getCell(6)).trim());
            ordenanza.setPrecioFijo(Utils.getCellBigDecimal(fila.getCell(7)));
            ordenanza.setKgIncluidos(Utils.getCellBigDecimal(fila.getCell(8)));
            ordenanza.setPrecioKg(Utils.getCellBigDecimal(fila.getCell(9)));
            ordenanza.setPorcentajeSobreOtroConcepto(Utils.getCellBigDecimal(fila.getCell(10)));

            String sobreQueConcepto = Utils.getCellValue(fila.getCell(11)).trim();

            if (!sobreQueConcepto.isBlank()) {
                ordenanza.setSobreQueConcepto(Utils.getCellInteger(fila.getCell(11)));
            }

            ordenanza.setIva(Utils.getCellBigDecimal(fila.getCell(12)));

            ordenanzas.add(ordenanza);
        }

        return ordenanzas;
    }

    private boolean filaContribuyenteVacia(Row fila) {
        return Utils.getCellValue(fila.getCell(0)).isBlank()
                && Utils.getCellValue(fila.getCell(3)).isBlank()
                && Utils.getCellValue(fila.getCell(6)).isBlank()
                && Utils.getCellValue(fila.getCell(7)).isBlank();
    }

    private boolean filaOrdenanzaVacia(Row fila) {
        return Utils.getCellValue(fila.getCell(0)).isBlank()
                && Utils.getCellValue(fila.getCell(1)).isBlank()
                && Utils.getCellValue(fila.getCell(2)).isBlank();
    }
}
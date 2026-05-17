package com.mycompany.proyectosis2;

import com.mycompany.proyectosis2.modelo.DatosExcelRecibos;
import com.mycompany.proyectosis2.modelo.PeriodoImpositivo;
import com.mycompany.proyectosis2.modelo.Recibo;
import java.util.List;

public class ProyectoSIS2 {

    public static void main(String[] args) {

        ConsolaService consolaService = new ConsolaService();
        PeriodoImpositivo periodo = consolaService.pedirPeriodoImpositivo();

        System.out.println("\n--- Iniciando procesamiento Excel/XML ---");

        ExcelProcessor processor = new ExcelProcessor();
        processor.procesar("resources/SistemasBasura.xlsx");

        ExcelRecibosReader reader = new ExcelRecibosReader();
        DatosExcelRecibos datos = reader.leer("resources/SistemasBasura.xlsx");

        ReciboService reciboService = new ReciboService();
        List<Recibo> recibos = reciboService.generarRecibos(datos, periodo);

        ReciboConsolePrinter printer = new ReciboConsolePrinter();
        printer.imprimirRecibos(recibos, periodo);

        RecibosXmlWriter recibosXmlWriter = new RecibosXmlWriter();
        recibosXmlWriter.generarXml(recibos, periodo, "resources/recibos.xml");
    }
}
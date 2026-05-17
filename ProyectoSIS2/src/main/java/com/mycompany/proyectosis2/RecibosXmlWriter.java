package com.mycompany.proyectosis2;

import com.mycompany.proyectosis2.modelo.PeriodoImpositivo;
import com.mycompany.proyectosis2.modelo.Recibo;
import java.io.File;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.List;
import java.util.Locale;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;
import org.w3c.dom.Document;
import org.w3c.dom.Element;

public class RecibosXmlWriter {

    public void generarXml(List<Recibo> recibos, PeriodoImpositivo periodo, String rutaSalida) {
        try {
            File archivoSalida = new File(rutaSalida);

            if (archivoSalida.getParentFile() != null) {
                archivoSalida.getParentFile().mkdirs();
            }

            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            DocumentBuilder builder = factory.newDocumentBuilder();
            Document documento = builder.newDocument();

            Element raiz = documento.createElement("Recibos");
            raiz.setAttribute("fechaPadron", periodo.getEtiqueta());
            raiz.setAttribute("totalPadron", formatoTotalPadron(calcularTotalPadron(recibos)));
            raiz.setAttribute("numeroTotalRecibos", String.valueOf(recibos.size()));
            documento.appendChild(raiz);

            for (Recibo recibo : recibos) {
                Element nodoRecibo = documento.createElement("Recibo");
                nodoRecibo.setAttribute("idRecibo", String.valueOf(recibo.getIdRecibo()));

                agregarElemento(documento, nodoRecibo, "Exencion", valorSeguro(recibo.getExencion()));
                agregarElemento(documento, nodoRecibo, "idFilaExcel", String.valueOf(recibo.getIdFilaExcel()));
                agregarElemento(documento, nodoRecibo, "nombre", valorSeguro(recibo.getNombre()));
                agregarElemento(documento, nodoRecibo, "primerApellido", valorSeguro(recibo.getPrimerApellido()));
                agregarElemento(documento, nodoRecibo, "segundoApellido", valorSeguro(recibo.getSegundoApellido()));
                agregarElemento(documento, nodoRecibo, "NIF", valorSeguro(recibo.getNif()));
                agregarElemento(documento, nodoRecibo, "IBAN", valorSeguro(recibo.getIban()));
                agregarElemento(documento, nodoRecibo, "kgGenerados", String.valueOf(recibo.getKgGenerados()));
                agregarElemento(documento, nodoRecibo, "baseImponibleRecibo", formatoDecimal(recibo.getTotalBaseImponible()));
                agregarElemento(documento, nodoRecibo, "ivaRecibo", formatoDecimal(recibo.getTotalIVA()));
                agregarElemento(documento, nodoRecibo, "totalRecibo", formatoDecimal(recibo.getTotalRecibo()));

                raiz.appendChild(nodoRecibo);
            }

            TransformerFactory transformerFactory = TransformerFactory.newInstance();
            Transformer transformer = transformerFactory.newTransformer();

            transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8");
            transformer.setOutputProperty(OutputKeys.INDENT, "yes");
            transformer.setOutputProperty(OutputKeys.METHOD, "xml");
            transformer.setOutputProperty("{http://xml.apache.org/xslt}indent-amount", "2");

            DOMSource source = new DOMSource(documento);
            StreamResult result = new StreamResult(archivoSalida);

            transformer.transform(source, result);

            System.out.println("XML de recibos generado correctamente en: " + rutaSalida);

        } catch (Exception e) {
            System.err.println("Error generando XML de recibos: " + e.getMessage());
        }
    }

    private void agregarElemento(Document documento, Element padre, String nombre, String valor) {
        Element elemento = documento.createElement(nombre);
        elemento.setTextContent(valor);
        padre.appendChild(elemento);
    }

    private BigDecimal calcularTotalPadron(List<Recibo> recibos) {
        BigDecimal total = BigDecimal.ZERO;

        for (Recibo recibo : recibos) {
            total = total.add(recibo.getTotalRecibo());
        }

        return total;
    }

    private String formatoTotalPadron(BigDecimal valor) {
        DecimalFormatSymbols symbols = new DecimalFormatSymbols(Locale.forLanguageTag("es-ES"));
        symbols.setDecimalSeparator(',');

        DecimalFormat decimalFormat = new DecimalFormat("0.00", symbols);
        return decimalFormat.format(valor.setScale(2, RoundingMode.HALF_UP));
    }

    private String formatoDecimal(BigDecimal valor) {
        if (valor == null) {
            return "0";
        }

        BigDecimal resultado = valor.setScale(2, RoundingMode.HALF_UP).stripTrailingZeros();
        return resultado.toPlainString();
    }

    private String valorSeguro(String valor) {
        return valor == null ? "" : valor;
    }
}
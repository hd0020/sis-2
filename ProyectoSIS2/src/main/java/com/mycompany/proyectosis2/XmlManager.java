package com.mycompany.proyectosis2;

import java.io.File;

import javax.xml.parsers.DocumentBuilderFactory;

import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.w3c.dom.Document;
import org.w3c.dom.Element;

public class XmlManager {

    public static Document crearBaseXML(String root) throws Exception {
        Document doc = DocumentBuilderFactory.newInstance()
                .newDocumentBuilder()
                .newDocument();

        doc.appendChild(doc.createElement(root));
        return doc;
    }

    public static void insertarErrorNIF(Document doc, int fila, String nif,
                                        String nom, String a1, String a2, String tipo) {

        Element c = doc.createElement("Contribuyente");
        c.setAttribute("id", String.valueOf(fila + 1));

        agregarHijo(doc, c, "NIF_NIE", nif);
        agregarHijo(doc, c, "Nombre", nom);
        agregarHijo(doc, c, "PrimerApellido", a1);
        agregarHijo(doc, c, "SegundoApellido", a2);
        agregarHijo(doc, c, "TipoError", tipo);

        doc.getDocumentElement().appendChild(c);
    }

    public static void insertarErrorCCC(Document doc, int fila, String nom,
                                        String aps, String ccc, String tipo) {

        Element c = doc.createElement("Cuenta");
        c.setAttribute("id", String.valueOf(fila + 1));

        agregarHijo(doc, c, "Nombre", nom);
        agregarHijo(doc, c, "Apellidos", aps);
        agregarHijo(doc, c, "CCCErroneo", ccc);
        agregarHijo(doc, c, "TipoError", tipo);

        doc.getDocumentElement().appendChild(c);
    }

    private static void agregarHijo(Document doc, Element padre,
                                    String tag, String texto) {

        Element hijo = doc.createElement(tag);
        hijo.setTextContent(texto != null ? texto : "");
        padre.appendChild(hijo);
    }

    public static void guardarXML(Document doc, String ruta) throws Exception {

        Transformer transformer = TransformerFactory.newInstance().newTransformer();

        transformer.setOutputProperty(OutputKeys.INDENT, "yes");
        transformer.setOutputProperty(
                "{http://xml.apache.org/xslt}indent-amount", "4"
        );

        transformer.transform(
                new DOMSource(doc),
                new StreamResult(new File(ruta))
        );
    }
}
package es.gossan.it.eaet.verifacu.xml;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.StringReader;
import java.io.StringWriter;

import javax.xml.XMLConstants;
import javax.xml.namespace.QName;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import javax.xml.transform.OutputKeys;
import javax.xml.transform.Transformer;
import javax.xml.transform.TransformerConfigurationException;
import javax.xml.transform.TransformerException;
import javax.xml.transform.TransformerFactory;
import javax.xml.transform.dom.DOMSource;
import javax.xml.transform.stream.StreamResult;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

import jakarta.xml.bind.JAXBContext;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.JAXBException;
import jakarta.xml.bind.Marshaller;
import jakarta.xml.bind.Unmarshaller;
import jakarta.xml.bind.annotation.XmlRootElement;

public class XMLUtils {

    private XMLUtils() {
        // Constructor privado para evitar instanciación
    }

    /**
     * Convierte un objeto a su representación XML como `String`.
     *
     * @param object
     *            Objeto a convertir.
     * @param <T>
     *            Tipo del objeto.
     * @return Representación XML del objeto como `String`.
     */
    public static <T> String convertObjectToString(T object) throws JAXBException {
        // Obtén la clase del objeto
        Class<?> clazz = object.getClass();

        // Crea el contexto JAXB para la clase del objeto
        JAXBContext jaxbContext = JAXBContext.newInstance(clazz);

        // Crea un Marshaller
        Marshaller marshaller = jaxbContext.createMarshaller();

        // Opcional: Configurar el Marshaller
        marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, false);

        // Si la clase no tiene @XmlRootElement, usa JAXBElement como envoltorio
        Object element;
        if (clazz.getAnnotation(XmlRootElement.class) == null) {
            // Crea un QName para el elemento raíz
            QName qName = new QName("http://www.default.com/namespace", clazz.getSimpleName());

            // Especifica explícitamente el tipo genérico para JAXBElement
            @SuppressWarnings("unchecked")
            JAXBElement<T> jaxbElement = new JAXBElement<>(qName, (Class<T>) clazz, object);
            element = jaxbElement;
        } else {
            element = object;
        }

        // Convierte el objeto (o el JAXBElement) a XML
        StringWriter stringWriter = new StringWriter();

        marshaller.marshal(element, stringWriter);

        return stringWriter.toString();
    }

    /**
     * Convierte un objeto `Document` a su representación XML como `String`.
     *
     * @param document
     *            Documento XML a convertir.
     * @return Representación XML como `String`.
     */
    public static String convertDocumentToString(Document document) throws TransformerException {
        Transformer transformer = getTransformer();
        StringWriter stringWriter = new StringWriter();

        transformer.transform(new DOMSource(document), new StreamResult(stringWriter));

        return stringWriter.toString();
    }

    /**
     * Convierte un XML como `String` a un objeto de tipo especificado.
     *
     * @param xml
     *            XML como `String`.
     * @param clazz
     *            Clase del tipo al que convertir.
     * @param <T>
     *            Tipo del objeto.
     * @return Objeto del tipo especificado.
     */
    public static <T> T convertStringToDto(String xml, Class<T> clazz) throws JAXBException {
        // Crea el contexto JAXB para la clase del objeto
        JAXBContext jaxbContext = JAXBContext.newInstance(clazz);

        // Crea un Unmarshaller
        Unmarshaller unmarshaller = jaxbContext.createUnmarshaller();

        // Convierte el XML a un objeto
        StringReader stringReader = new StringReader(xml);

        return clazz.cast(unmarshaller.unmarshal(stringReader));
    }

    /**
     * Convierte un objeto DTO a un `Document`.
     *
     * @param object
     *            Objeto a convertir.
     * @param <T>
     *            Tipo del objeto.
     * @return Representación como `Document`.
     */
    public static <T> Document convertObjecToDocument(T object) throws JAXBException, ParserConfigurationException, SAXException, IOException {
        return convertStringToDocument(convertObjectToString(object));
    }

    /**
     * Convierte un XML como `String` a un `Document`.
     *
     * @param xml
     *            XML como `String`.
     * @return Representación como `Document`.
     */
    public static Document convertStringToDocument(String xml) throws ParserConfigurationException, SAXException, IOException {
        Document document = getDocumentBuilderFactory().parse(new InputSource(new StringReader(xml)));

        // Eliminar el atributo standalone si está presente
        if (!document.getXmlStandalone()) {
            document.setXmlStandalone(true);
        }

        reinforceMapaIDs(document);

        return document;
    }

    /**
     * Convierte un array de bytes que representa un XML a un `Document`.
     *
     * @param xml
     *            Array de bytes que contiene el XML.
     * @return Representación como `Document`.
     */
    public static Document convertBytesToDocument(byte[] xml) throws ParserConfigurationException, SAXException, IOException {
        Document document = getDocumentBuilderFactory().parse(new ByteArrayInputStream(xml));

        // Eliminar el atributo standalone si está presente
        if (!document.getXmlStandalone()) {
            document.setXmlStandalone(true);
        }

        reinforceMapaIDs(document);

        return document;
    }

    /**
     * Convierte un objeto `Document` a un array de bytes.
     *
     * @param doc
     *            Documento a convertir.
     * @return Representación en bytes del documento.
     */
    public static byte[] convertDocumentToBytes(Document doc) throws TransformerException {
        Transformer transformer = getTransformer();
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        transformer.transform(new DOMSource(doc), new StreamResult(byteArrayOutputStream));
        return byteArrayOutputStream.toByteArray();
    }

    /**
     * Guarda un `Document` en un archivo.
     *
     * @param doc
     *            Documento a guardar.
     * @param filename
     *            Nombre del archivo donde guardar el documento.
     */
    public static void saveDocument(Document doc, String filename) throws FileNotFoundException, TransformerException {
        getTransformer().transform(new DOMSource(doc), new StreamResult(new FileOutputStream(filename)));
    }

    /**
     * Lee un archivo XML y lo convierte a un `Document`.
     *
     * @param filename
     *            Nombre del archivo XML.
     * @return Representación como `Document`.
     */
    public static Document readDocument(String filename) throws SAXException, IOException, ParserConfigurationException {
        Document document = getDocumentBuilderFactory().parse(new File(filename));

        // Eliminar el atributo standalone si está presente
        if (!document.getXmlStandalone()) {
            document.setXmlStandalone(true);
        }

        reinforceMapaIDs(document);

        return document;
    }

    /**
     * Refuerza el mapa de IDs del documento XML registrando manualmente los atributos relevantes como identificadores únicos (ID). Esto es necesario
     * para resolver correctamente las referencias en operaciones como la validación de firmas XML.
     *
     * @param document
     *            Objeto `Document` sobre el cual se refuerza el mapa de IDs.
     */
    private static void reinforceMapaIDs(Document document) {
        NodeList allNodes = document.getElementsByTagName("*");

        for (int i = 0; i < allNodes.getLength(); i++) {
            Element element = (Element) allNodes.item(i);

            // Detectar atributos que puedan ser ID
            if (element.hasAttribute("Id")) {
                element.setIdAttribute("Id", true);
            }

            // Detectar atributos que puedan ser ID
            if (element.hasAttribute("ID")) {
                element.setIdAttribute("ID", true);
            }

            // Si hay más atributos relevantes, añadirlos aquí
        }
    }

    /**
     * Crea un `DocumentBuilder` configurado para la manipulación segura de XML.
     *
     * @return Instancia de `DocumentBuilder`.
     */
    private static DocumentBuilder getDocumentBuilderFactory() throws ParserConfigurationException {
        DocumentBuilderFactory documentBuilderFactory = DocumentBuilderFactory.newInstance();

        documentBuilderFactory.setAttribute(XMLConstants.ACCESS_EXTERNAL_DTD, "");
        documentBuilderFactory.setAttribute(XMLConstants.ACCESS_EXTERNAL_SCHEMA, "");
        documentBuilderFactory.setNamespaceAware(true);
        documentBuilderFactory.setIgnoringComments(false); // Asegúrate de que los comentarios no se ignoren
        documentBuilderFactory.setCoalescing(false); // Evita la combinación de secciones CDATA
        documentBuilderFactory.setExpandEntityReferences(true); // Expande referencias de entidad, si aplica
        documentBuilderFactory.setIgnoringElementContentWhitespace(false); // Importante para espacios en blanco

        return documentBuilderFactory.newDocumentBuilder();
    }

    /**
     * Crea un `Transformer` configurado para convertir documentos XML.
     *
     * @return Instancia de `Transformer`.
     */
    private static Transformer getTransformer() throws TransformerConfigurationException {
        TransformerFactory transformerFactory = TransformerFactory.newInstance();
        Transformer transformer = transformerFactory.newTransformer();

        transformer.setOutputProperty(OutputKeys.ENCODING, "UTF-8"); // Especifica la codificación, como UTF-8.
        transformer.setOutputProperty(OutputKeys.INDENT, "no"); // Evita la indentación para que el XML generado sea legible.
        transformer.setOutputProperty(OutputKeys.OMIT_XML_DECLARATION, "no"); // Asegurarse de que la declaración no sea omitida.
        transformer.setOutputProperty(OutputKeys.METHOD, "xml");

        return transformer;
    }
}

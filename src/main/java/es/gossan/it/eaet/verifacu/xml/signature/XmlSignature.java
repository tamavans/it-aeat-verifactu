package es.gossan.it.eaet.verifacu.xml.signature;

import javax.xml.crypto.MarshalException;
import javax.xml.crypto.dsig.XMLSignature;
import javax.xml.crypto.dsig.XMLSignatureException;
import javax.xml.crypto.dsig.XMLSignatureFactory;
import javax.xml.crypto.dsig.dom.DOMValidateContext;

import org.w3c.dom.Document;
import org.w3c.dom.NodeList;

public class XmlSignature {

    private XmlSignature() {
        // Constructor privado para evitar instanciación
    }

    /**
     * Valida una firma en un documento XML.
     *
     * @param document
     *            Documento XML que contiene la firma a validar.
     * @return {@code true} si la firma es válida, {@code false} en caso contrario.
     */
    public static boolean validate(Document document) throws MarshalException, XMLSignatureException {
        // Buscar el nodo de la firma
        NodeList signatureNodes = document.getElementsByTagNameNS(XMLSignature.XMLNS, "Signature");

        if (signatureNodes.getLength() == 0) {
            throw new IllegalArgumentException("No se encontró ninguna firma en el documento.");
        }

        // Cargar la firma
        DOMValidateContext validateContext = new DOMValidateContext(new KeyValueKeySelector(), signatureNodes.item(0));
        validateContext.setProperty("org.jcp.xml.dsig.secureValidation", Boolean.TRUE);

        // Validar la firma
        XMLSignatureFactory xmlSignatureFactory = XMLSignatureFactory.getInstance("DOM");
        XMLSignature xmlSignature = xmlSignatureFactory.unmarshalXMLSignature(validateContext);

        return xmlSignature.validate(validateContext);
    }
}

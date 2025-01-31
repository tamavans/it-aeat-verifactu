package es.gossan.it.eaet.verifacu;

import java.io.IOException;
import java.security.KeyManagementException;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.util.ArrayList;
import java.util.List;

import javax.xml.crypto.MarshalException;
import javax.xml.crypto.dsig.XMLSignatureException;

import org.w3c.dom.Document;

import es.aeat.suministrolr.RegistroFacturaType;
import es.gossan.it.eaet.verifacu.cert.CertUtils;
import es.gossan.it.eaet.verifacu.service.ServiceResponseDTO;
import es.gossan.it.eaet.verifacu.service.ServiceResquestDTO;
import es.gossan.it.eaet.verifacu.xml.XMLUtils;
import es.gossan.it.eaet.verifacu.xml.signature.XmlSignature;

public class Prueba {
    public static void main(String[] args) {
        try {
            System.out.println(CertUtils.validatePKCS12("C:/tmp/GUTIERREZ_PEREZ_MANUEL___48927465W.p12", "a92bzs51"));
            System.out.println(CertUtils.getExpiryDatePKCS12("C:/tmp/GUTIERREZ_PEREZ_MANUEL___48927465W.p12", "a92bzs51"));

            // CertUtils.valida(args);

            remitirRegistro();

            // firmarRegistro();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void firmarRegistro() throws Exception {
        Signature signature = new Signature("PKCS12", "C:/tmp/GUTIERREZ_PEREZ_MANUEL___48927465W.p12", "a92bzs51");

        Document document1 = signature.signRegistroFacturacionAlta(RegistroFactura.generarRegistroAlta().getRegistroAlta());

        // System.out.println(xmlString);

        integridadFirma(document1);

        XMLUtils.saveDocument(document1, "C:\\tmp\\mgp.xml");

        Document document2 = XMLUtils.readDocument("C:\\tmp\\mgp.xml");

        XMLUtils.saveDocument(document2, "C:\\tmp\\mgp1.xml");

        integridadFirma(document2);

        integridadFirma(XMLUtils.convertStringToDocument(XMLUtils.convertDocumentToString(document2)));

        integridadFirma(XMLUtils.convertBytesToDocument(XMLUtils.convertDocumentToBytes(document2)));
    }

    private static void integridadFirma(Document document) throws MarshalException, XMLSignatureException {
        if (XmlSignature.validate(document)) {
            System.out.println("La firma es válida.");
        } else {
            System.out.println("La firma NO es válida.");
        }
    }

    private static void remitirRegistro()
            throws UnrecoverableKeyException, KeyManagementException, KeyStoreException, NoSuchAlgorithmException, CertificateException, IOException {
        List<RegistroFacturaType> listRegistroFactura = new ArrayList<>();
        listRegistroFactura.add(RegistroFactura.generarRegistroAlta());

        ServiceResquestDTO serviceResquest = new ServiceResquestDTO();

        serviceResquest.setCabecera(Cabecera.generarCabecera());
        serviceResquest.setListRegistroFactura(listRegistroFactura);

        ServiceVerifactu service = new ServiceVerifactu("PKCS12", "C:/tmp/GUTIERREZ_PEREZ_MANUEL___48927465W.p12", "a92bzs51", true);

        ServiceResponseDTO serviceResponseDTO = service.remision(serviceResquest);

        System.out.println(serviceResponseDTO.getCsv());
    }

}

package es.gossan.it.aeat.verifactu;

import java.io.InputStream;

public class SignaturePolicy {

    private SignaturePolicy() {
        // No permitimos instanciar
    }

    public static final String IDENTIFIER = "urn:oid:2.16.724.1.3.1.1.2.1.9";
    public static final String DOCUMENT_LOCATION_URL = "https://sede.administracion.gob.es/politica_de_firma_anexo_1.pdf";

    public static InputStream getDocumentStream() {
        return SignaturePolicy.class.getClassLoader().getResourceAsStream("signature/politica_de_firma_anexo_1.pdf");
    }
}

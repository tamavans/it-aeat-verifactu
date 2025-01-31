package es.gossan.it.eaet.verifacu.xml.signature;

import org.apache.xml.security.algorithms.MessageDigestAlgorithm;
import org.w3c.dom.Document;

import xades4j.XAdES4jException;
import xades4j.production.BasicSignatureOptions;
import xades4j.production.Enveloped;
import xades4j.production.SignatureAlgorithms;
import xades4j.production.XadesEpesSigningProfile;
import xades4j.production.XadesSigner;
import xades4j.properties.DataObjectDesc;
import xades4j.properties.DataObjectFormatProperty;
import xades4j.properties.IdentifierType;
import xades4j.properties.ObjectIdentifier;
import xades4j.properties.SignaturePolicyBase;
import xades4j.properties.SignaturePolicyIdentifierProperty;
import xades4j.providers.DataObjectPropertiesProvider;
import xades4j.providers.KeyingDataProvider;
import xades4j.providers.SignaturePolicyInfoProvider;
import xades4j.providers.impl.FileSystemKeyStoreKeyingDataProvider;
import xades4j.providers.impl.KeyStoreKeyingDataProvider;

public class SignatureXadesEnveloped {

    private KeyingDataProvider keyingDataProvider;
    private SignaturePolicyInfoProvider signaturePolicyInfoProvide;
    private DataObjectPropertiesProvider dataObjectPropertiesProvider;

    /**
     * Constructor para inicializar los proveedores de políticas y de claves para la firma.
     *
     * @param keyStoreType
     *            Tipo de almacén de claves (ej. "JKS").
     * @param keyStorePath
     *            Ruta al archivo del almacén de claves.
     * @param keyStorePassword
     *            Contraseña del almacén de claves.
     */
    public SignatureXadesEnveloped(String keyStoreType, String keyStorePath, String keyStorePassword) {
        signaturePolicyInfoProvide = new SignaturePolicyInfoProvider() {

            @Override
            public SignaturePolicyBase getSignaturePolicy() {
                return new SignaturePolicyIdentifierProperty(new ObjectIdentifier("urn:oid:2.16.724.1.3.1.1.2.1.9", IdentifierType.URI, ""),
                        SignatureXadesEnveloped.class.getClassLoader().getResourceAsStream("signature/politica_de_firma_anexo_1.pdf"))
                                .withLocationUrl("https://sede.administracion.gob.es/politica_de_firma_anexo_1.pdf");
            }
        };

        keyingDataProvider = createFileSystemKeyStoreProvider(keyStoreType, keyStorePath, keyStorePassword, true);

        dataObjectPropertiesProvider = new DataObjectPropertiesProvider() {

            @Override
            public void provideProperties(DataObjectDesc dataObj) {
                ObjectIdentifier objectIdentifier = new ObjectIdentifier("urn:oid:1.2.840.10003.5.109.10", IdentifierType.URI, "");
                dataObj.withDataObjectFormat(new DataObjectFormatProperty("text/xml").withIdentifier(objectIdentifier));
            }
        };
    }

    /**
     * Firma un documento XML utilizando las políticas y configuraciones XAdES.
     *
     * @param document
     *            Documento XML a firmar.
     * @return Documento XML firmado.
     */
    public Document sign(Document document) throws XAdES4jException {
        XadesSigner xadesSigner = new XadesEpesSigningProfile(keyingDataProvider, signaturePolicyInfoProvide)
                .withBasicSignatureOptions(new BasicSignatureOptions().includePublicKey(true))
                .withDataObjectPropertiesProvider(dataObjectPropertiesProvider)
                .withSignatureAlgorithms(new SignatureAlgorithms()
                        .withSignatureAlgorithm("RSA", org.apache.xml.security.signature.XMLSignature.ALGO_ID_SIGNATURE_RSA_SHA256)
                        .withDigestAlgorithmForReferenceProperties(MessageDigestAlgorithm.ALGO_ID_DIGEST_SHA1)
                        .withDigestAlgorithmForDataObjectReferences(MessageDigestAlgorithm.ALGO_ID_DIGEST_SHA256))
                .newSigner();

        new Enveloped(xadesSigner).sign(document.getDocumentElement());

        return document;
    }

    /**
     * Crea un proveedor de claves basado en el sistema de archivos.
     *
     * @param keyStoreType
     *            Tipo de almacén de claves (ej. "JKS").
     * @param keyStorePath
     *            Ruta al archivo del almacén de claves.
     * @param keyStorePwd
     *            Contraseña del almacén de claves.
     * @param returnFullChain
     *            Indica si se debe devolver la cadena completa de certificados.
     * @return Proveedor de claves configurado.
     */
    private FileSystemKeyStoreKeyingDataProvider createFileSystemKeyStoreProvider(String keyStoreType, String keyStorePath, String keyStorePwd,
            boolean returnFullChain) {
        return FileSystemKeyStoreKeyingDataProvider
                .builder(keyStoreType, keyStorePath, KeyStoreKeyingDataProvider.SigningCertificateSelector.single())
                .storePassword(new DirectPasswordProvider(keyStorePwd)).entryPassword(new DirectPasswordProvider(keyStorePwd))
                .fullChain(returnFullChain).build();
    }
}

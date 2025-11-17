package es.gossan.it.aeat.verifactu;

import java.io.FileInputStream;
import java.io.IOException;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.UnrecoverableKeyException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;

import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

import org.apache.cxf.configuration.jsse.TLSClientParameters;
import org.apache.cxf.endpoint.Client;
import org.apache.cxf.ext.logging.LoggingFeature;
import org.apache.cxf.frontend.ClientProxy;
import org.apache.cxf.transport.http.HTTPConduit;

import es.gossan.it.aeat.verifactu.respuestasuministro.RespuestaRegFactuSistemaFacturacionType;
import es.gossan.it.aeat.verifactu.service.LogEventSenderService;
import es.gossan.it.aeat.verifactu.service.ServiceException;
import es.gossan.it.aeat.verifactu.service.ServiceResponseDTO;
import es.gossan.it.aeat.verifactu.service.ServiceResquestDTO;
import es.gossan.it.aeat.verifactu.sistemafacturacion.SfPortTypePorRequerimiento;
import es.gossan.it.aeat.verifactu.sistemafacturacion.SfPortTypeVerifactu;
import es.gossan.it.aeat.verifactu.sistemafacturacion.SfRequerimiento;
import es.gossan.it.aeat.verifactu.sistemafacturacion.SfVerifactu;
import es.gossan.it.aeat.verifactu.suministrolr.RegFactuSistemaFacturacion;

/**
 * Clase ServiceVerifactu que proporciona funcionalidad para el envío de datos a través de sistemas de facturación.
 */
public class ServiceVerifactu {

    private static final String JAVAX_XML_ACCESS_EXTERNAL_DTD = "javax.xml.accessExternalDTD";
    private String keyStoreType;
    private String keyStorePath;
    private String keyStorePassword;
    private boolean test;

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
    public ServiceVerifactu(String keyStoreType, String keyStorePath, String keyStorePassword, boolean test) {
        this.keyStoreType = keyStoreType;
        this.keyStorePath = keyStorePath;
        this.keyStorePassword = keyStorePassword;
        this.test = test;
    }

    /**
     * Envía datos al sistema de facturación Verifactu y devuelve la respuesta.
     *
     * @param serviceResquestDTO
     *            Objeto con los datos de la solicitud.
     * @return ServiceResponseDTO con los datos de la respuesta del sistema Verifactu.
     */
    public ServiceResponseDTO remision(ServiceResquestDTO serviceResquestDTO) throws ServiceException {

        LogEventSenderService logOutSender = new LogEventSenderService();
        LogEventSenderService logInSender = new LogEventSenderService();

        try {
            configAllAccessExternalDTD();

            LoggingFeature loggingFeature = new LoggingFeature();
            loggingFeature.setPrettyLogging(true);
            loggingFeature.setVerbose(true);
            loggingFeature.setLogMultipart(true);
            loggingFeature.setLimit(-1); // sin truncamiento
            loggingFeature.setInMemThreshold(-1L); // mantener en memoria (por defecto ya es -1)
            loggingFeature.setOutSender(logOutSender);
            loggingFeature.setInSender(logInSender);

            SfVerifactu sfVerifactu = new SfVerifactu(loggingFeature);

            SfPortTypeVerifactu sfPortTypeVerifactu;

            if (test)
                sfPortTypeVerifactu = sfVerifactu.getSistemaVerifactuPruebas();
            else
                sfPortTypeVerifactu = sfVerifactu.getSistemaVerifactu();

            configureSSL(sfPortTypeVerifactu, keyStoreType, keyStorePath, keyStorePassword);

            RegFactuSistemaFacturacion regFactuSistemaFacturacion = new RegFactuSistemaFacturacion();

            regFactuSistemaFacturacion.setCabecera(serviceResquestDTO.getCabecera());
            regFactuSistemaFacturacion.getRegistroFactura().addAll(serviceResquestDTO.getListRegistroFactura());

            RespuestaRegFactuSistemaFacturacionType respuestaRegFactuSistemaFacturacionType = sfPortTypeVerifactu
                    .regFactuSistemaFacturacion(regFactuSistemaFacturacion);

            ServiceResponseDTO serviceResponse = new ServiceResponseDTO();

            serviceResponse.setCsv(respuestaRegFactuSistemaFacturacionType.getCSV());
            serviceResponse.setDatosPresentacion(respuestaRegFactuSistemaFacturacionType.getDatosPresentacion());
            serviceResponse.setTiempoEsperaEnvio(respuestaRegFactuSistemaFacturacionType.getTiempoEsperaEnvio());
            serviceResponse.setEstadoEnvio(respuestaRegFactuSistemaFacturacionType.getEstadoEnvio());
            serviceResponse.setRespuestaLinea(respuestaRegFactuSistemaFacturacionType.getRespuestaLinea());
            serviceResponse.setLogEventInSender(logInSender.getEvent());
            serviceResponse.setLogEventOutSender(logOutSender.getEvent());

            return serviceResponse;
        } catch (Exception ex) {
            throw new ServiceException(ex, logOutSender.getEvent(), logInSender.getEvent());
        } finally {
            configNoneAccessExternalDTD();
        }
    }

    /**
     * Envía datos al sistema de requerimientos y devuelve la respuesta.
     *
     * @param serviceResquestDTO
     *            Objeto con los datos de la solicitud.
     * @return ServiceResponseDTO con los datos de la respuesta del sistema de requerimientos.
     */
    public ServiceResponseDTO requerimiento(ServiceResquestDTO serviceResquestDTO) throws ServiceException {

        LogEventSenderService logOutSender = new LogEventSenderService();
        LogEventSenderService logInSender = new LogEventSenderService();

        try {
            configAllAccessExternalDTD();

            LoggingFeature loggingFeature = new LoggingFeature();
            loggingFeature.setPrettyLogging(true);
            loggingFeature.setVerbose(true);
            loggingFeature.setLogMultipart(true);
            loggingFeature.setLimit(-1); // sin truncamiento
            loggingFeature.setInMemThreshold(-1L); // mantener en memoria (por defecto ya es -1)
            loggingFeature.setOutSender(logOutSender);
            loggingFeature.setInSender(logInSender);

            SfRequerimiento sfRequerimiento = new SfRequerimiento(loggingFeature);

            SfPortTypePorRequerimiento sfPortTypePorRequerimiento;

            if (test)
                sfPortTypePorRequerimiento = sfRequerimiento.getSistemaRequerimientoPruebas();
            else
                sfPortTypePorRequerimiento = sfRequerimiento.getSistemaRequerimiento();

            configureSSL(sfPortTypePorRequerimiento, keyStoreType, keyStorePath, keyStorePassword);

            RegFactuSistemaFacturacion regFactuSistemaFacturacion = new RegFactuSistemaFacturacion();

            regFactuSistemaFacturacion.setCabecera(serviceResquestDTO.getCabecera());
            regFactuSistemaFacturacion.getRegistroFactura().addAll(serviceResquestDTO.getListRegistroFactura());

            RespuestaRegFactuSistemaFacturacionType respuestaRegFactuSistemaFacturacionType = sfPortTypePorRequerimiento
                    .regFactuSistemaFacturacion(regFactuSistemaFacturacion);

            ServiceResponseDTO serviceResponse = new ServiceResponseDTO();

            serviceResponse.setCsv(respuestaRegFactuSistemaFacturacionType.getCSV());
            serviceResponse.setDatosPresentacion(respuestaRegFactuSistemaFacturacionType.getDatosPresentacion());
            serviceResponse.setTiempoEsperaEnvio(respuestaRegFactuSistemaFacturacionType.getTiempoEsperaEnvio());
            serviceResponse.setEstadoEnvio(respuestaRegFactuSistemaFacturacionType.getEstadoEnvio());
            serviceResponse.setRespuestaLinea(respuestaRegFactuSistemaFacturacionType.getRespuestaLinea());
            serviceResponse.setLogEventInSender(logInSender.getEvent());
            serviceResponse.setLogEventOutSender(logOutSender.getEvent());

            return serviceResponse;
        } catch (Exception ex) {
            throw new ServiceException(ex, logOutSender.getEvent(), logInSender.getEvent());
        } finally {
            configNoneAccessExternalDTD();
        }
    }

    /**
     * Configura el contexto SSL para la comunicación segura.
     *
     * @param soapClientProxy
     *            Objeto proxy del cliente SOAP.
     * @param keyStoreType
     *            Tipo de almacén de claves.
     * @param keyStorePath
     *            Ruta al archivo del almacén de claves.
     * @param keyStorePassword
     *            Contraseña del almacén de claves.
     */
    private static void configureSSL(Object soapClientProxy, String keyStoreType, String keyStorePath, String keyStorePassword)
            throws KeyStoreException, NoSuchAlgorithmException, CertificateException, IOException, UnrecoverableKeyException, KeyManagementException {

        // Cargar el keystore del cliente
        KeyStore keyStore = KeyStore.getInstance(keyStoreType);
        keyStore.load(new FileInputStream(keyStorePath), keyStorePassword.toCharArray());

        // Crear KeyManager para el keystore
        KeyManagerFactory keyManagerFactory = KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm());
        keyManagerFactory.init(keyStore, keyStorePassword.toCharArray());

        // Crear SSLContext
        SSLContext sslContext = SSLContext.getInstance("TLS");
        sslContext.init(keyManagerFactory.getKeyManagers(), builtTrustManager(false), null);

        // Configurar CXF para usar SSL
        Client client = ClientProxy.getClient(soapClientProxy);
        HTTPConduit conduit = (HTTPConduit) client.getConduit();

        TLSClientParameters tlsParams = new TLSClientParameters();
        tlsParams.setSSLSocketFactory(sslContext.getSocketFactory());
        tlsParams.setDisableCNCheck(false); // Deshabilita la validación del CN (Common Name)

        conduit.setTlsClientParameters(tlsParams);
    }

    /**
     * Crea un conjunto de TrustManagers para validar certificados.
     *
     * @param trustEveryone
     *            Indica si se deben confiar en todos los certificados.
     * @return Un array de TrustManager configurado.
     */
    private static TrustManager[] builtTrustManager(boolean trustEveryone) {
        if (trustEveryone) {
            // Crear TrustManager que confía en todos los certificados del servidor.
            return new TrustManager[] { new X509TrustManager() {
                public void checkClientTrusted(X509Certificate[] chain, String authType) {
                    // Sin validación del cliente
                }

                public void checkServerTrusted(X509Certificate[] chain, String authType) {
                    // Sin validación del servidor
                }

                public X509Certificate[] getAcceptedIssuers() {
                    return new X509Certificate[0];
                }
            } };
        } else {
            // El contexto SSL utilizará los TrustManager predeterminados configurados en el sistema.
            return null;
        }
    }

    /**
     * Configura la propiedad del sistema para permitir el acceso a DTD externos.
     */
    private void configAllAccessExternalDTD() {
        System.setProperty(JAVAX_XML_ACCESS_EXTERNAL_DTD, "all"); // Evita el error: Failed to read external DTD 'XMLSchema.dtd', because 'http'
                                                                  // access is not allowed due to restriction set by the accessExternalDTD property
    }

    /**
     * Configura la propiedad del sistema para deshabilitar el acceso a DTD externos.
     */
    private void configNoneAccessExternalDTD() {
        System.setProperty(JAVAX_XML_ACCESS_EXTERNAL_DTD, "");
    }
}

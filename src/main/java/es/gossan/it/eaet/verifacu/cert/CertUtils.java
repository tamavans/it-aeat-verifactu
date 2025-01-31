package es.gossan.it.eaet.verifacu.cert;

import java.io.FileInputStream;
import java.io.IOException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.Date;
import java.util.Enumeration;

public class CertUtils {

    private CertUtils() {
        // Constructor privado para evitar instanciación
    }

    /**
     * Valida un archivo PKCS12 verificando la validez de sus certificados.
     *
     * @param pkcs12Path
     *            Ruta al archivo PKCS12 (.p12 o .pfx).
     * @param password
     *            Contraseña del archivo PKCS12.
     * @return true si todos los certificados son válidos, false si alguno está caducado o no es válido.
     */
    public static boolean validatePKCS12(String pkcs12Path, String password)
            throws KeyStoreException, IOException, NoSuchAlgorithmException, CertificateException {
        // Cargar el KeyStore de tipo PKCS12
        KeyStore keyStore = KeyStore.getInstance("PKCS12");
        try (FileInputStream fis = new FileInputStream(pkcs12Path)) {
            keyStore.load(fis, password.toCharArray());
        }

        // Iterar sobre las entradas del KeyStore
        Enumeration<String> aliases = keyStore.aliases();
        while (aliases.hasMoreElements()) {
            String alias = aliases.nextElement();

            // Comprobar si el alias es un certificado
            if (keyStore.isKeyEntry(alias) || keyStore.isCertificateEntry(alias)) {
                X509Certificate certificate = (X509Certificate) keyStore.getCertificate(alias);

                if (certificate != null) {
                    // Verificar la validez del certificado
                    try {
                        certificate.checkValidity();
                    } catch (Exception e) {
                        return false; // Certificado no válido o caducado
                    }
                }
            }
        }

        return true; // Todos los certificados son válidos
    }

    /**
     * Obtiene la fecha de caducidad de un archivo PKCS12.
     *
     * @param pkcs12Path
     *            Ruta al archivo PKCS12 (.p12 o .pfx).
     * @param password
     *            Contraseña del archivo PKCS12.
     * @return Fecha de caducidad del primer certificado encontrado, o null si no se encuentran certificados.
     */
    public static Date getExpiryDatePKCS12(String pkcs12Path, String password)
            throws KeyStoreException, IOException, NoSuchAlgorithmException, CertificateException {
        // Cargar el KeyStore de tipo PKCS12
        KeyStore keyStore = KeyStore.getInstance("PKCS12");
        try (FileInputStream fis = new FileInputStream(pkcs12Path)) {
            keyStore.load(fis, password.toCharArray());
        }

        // Iterar sobre las entradas del KeyStore
        Enumeration<String> aliases = keyStore.aliases();
        while (aliases.hasMoreElements()) {
            String alias = aliases.nextElement();

            // Comprobar si el alias es un certificado
            if (keyStore.isKeyEntry(alias) || keyStore.isCertificateEntry(alias)) {
                X509Certificate certificate = (X509Certificate) keyStore.getCertificate(alias);

                if (certificate != null) {
                    // Devolver la fecha de caducidad del primer certificado válido encontrado
                    return certificate.getNotAfter();
                }
            }
        }

        return null; // No se encontraron certificados
    }
}

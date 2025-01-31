package es.gossan.it.eaet.verifacu;

import java.io.IOException;
import java.lang.reflect.InvocationTargetException;

import javax.xml.parsers.ParserConfigurationException;

import org.apache.commons.beanutils.BeanUtils;
import org.w3c.dom.Document;
import org.xml.sax.SAXException;

import es.aeat.eventossif.RegistroEvento;
import es.aeat.suministroinformacion.RegistroFacturacionAltaType;
import es.aeat.suministroinformacion.RegistroFacturacionAnulacionType;
import es.gossan.it.eaet.verifacu.wrapper.RegistroFacturacionAltaTypeWrapper;
import es.gossan.it.eaet.verifacu.wrapper.RegistroFacturacionAnulacionTypeWrapper;
import es.gossan.it.eaet.verifacu.xml.XMLUtils;
import es.gossan.it.eaet.verifacu.xml.signature.SignatureXadesEnveloped;
import jakarta.xml.bind.JAXBException;
import xades4j.XAdES4jException;

public class Signature {

    private SignatureXadesEnveloped generadorFirma;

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
    public Signature(String keyStoreType, String keyStorePath, String keyStorePassword) {
        generadorFirma = new SignatureXadesEnveloped(keyStoreType, keyStorePath, keyStorePassword);
    }

    /**
     * Firma un registro de facturación de alta.
     *
     * @param registroFacturacionAltaType
     *            Registro de alta a firmar.
     * @return Documento XML asociado al registro de alta firmado.
     */
    public Document signRegistroFacturacionAlta(RegistroFacturacionAltaType registroFacturacionAltaType) throws IllegalAccessException,
            InvocationTargetException, XAdES4jException, JAXBException, ParserConfigurationException, SAXException, IOException {

        RegistroFacturacionAltaTypeWrapper registroFacturacionAltaTypeWrapper = new RegistroFacturacionAltaTypeWrapper();

        BeanUtils.copyProperties(registroFacturacionAltaTypeWrapper, registroFacturacionAltaType);

        return generadorFirma.sign(XMLUtils.convertObjecToDocument(registroFacturacionAltaTypeWrapper));
    }

    /**
     * Firma un registro de facturación de anulación.
     *
     * @param registroFacturacionAnulacionType
     *            Registro de anulación a firmar.
     * @return Documento XML asociado al registro de anulación firmado.
     */
    public Document signRegistroFacturacionAnulacion(RegistroFacturacionAnulacionType registroFacturacionAnulacionType) throws IllegalAccessException,
            InvocationTargetException, XAdES4jException, JAXBException, ParserConfigurationException, SAXException, IOException {

        RegistroFacturacionAnulacionTypeWrapper registroFacturacionAnulacionTypeWrapper = new RegistroFacturacionAnulacionTypeWrapper();

        BeanUtils.copyProperties(registroFacturacionAnulacionTypeWrapper, registroFacturacionAnulacionType);

        return generadorFirma.sign(XMLUtils.convertObjecToDocument(registroFacturacionAnulacionTypeWrapper));
    }

    /**
     * Firma un registro de evento.
     *
     * @param registroEvento
     *            Registro de evento a firmar.
     * @return Documento XML asociado al registro de evento firmado.
     */
    public Document signRegistroEvento(RegistroEvento registroEvento)
            throws XAdES4jException, JAXBException, ParserConfigurationException, SAXException, IOException {
        return generadorFirma.sign(XMLUtils.convertObjecToDocument(registroEvento));
    }
}

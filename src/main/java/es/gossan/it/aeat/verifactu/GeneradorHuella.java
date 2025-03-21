package es.gossan.it.aeat.verifactu;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

import org.apache.commons.codec.binary.Base16;

import es.gossan.it.aeat.verifactu.eventossif.RegistroEvento;
import es.gossan.it.aeat.verifactu.suministroinformacion.RegistroFacturacionAltaType;
import es.gossan.it.aeat.verifactu.suministroinformacion.RegistroFacturacionAnulacionType;

public class GeneradorHuella {

    private static final String CAMPO_FECHA_EXPEDICION_FACTURA_ANULADA = "FechaExpedicionFacturaAnulada";
    private static final String CAMPO_NUM_SERIE_FACTURA_ANULADA = "NumSerieFacturaAnulada";
    private static final String CAMPO_ID_EMISOR_FACTURA_ANULADA = "IDEmisorFacturaAnulada";
    private static final String CAMPO_FECHA_HORA_HUSO_GEN_EVENTO = "FechaHoraHusoGenEvento";
    private static final String CAMPO_HUELLA_EVENTO = "HuellaEvento";
    private static final String CAMPO_TIPO_EVENTO = "TipoEvento";
    private static final String CAMPO_NUMERO_INSTALACION = "NumeroInstalacion";
    private static final String CAMPO_VERSION = "Version";
    private static final String CAMPO_ID_SISTEMA_INFORMATICO = "IdSistemaInformatico";
    private static final String CAMPO_ID = "ID";
    private static final String CAMPO_NIF = "NIF";
    private static final String CAMPO_FECHA_HORA_HUSO_GEN_REGISTRO = "FechaHoraHusoGenRegistro";
    private static final String CAMPO_HUELLA = "Huella";
    private static final String CAMPO_IMPORTE_TOTAL = "ImporteTotal";
    private static final String CAMPO_CUOTA_TOTAL = "CuotaTotal";
    private static final String CAMPO_TIPO_FACTURA = "TipoFactura";
    private static final String CAMPO_FECHA_EXPEDICION_FACTURA = "FechaExpedicionFactura";
    private static final String CAMPO_NUM_SERIE_FACTURA = "NumSerieFactura";
    private static final String CAMPO_ID_EMISOR_FACTURA = "IDEmisorFactura";

    private static final String TIPO_HUELLA = "SHA-256";

    private GeneradorHuella() {
        // Constructor privado para evitar instanciación
    }

    private static String getHashVerifactu(String msg) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance(TIPO_HUELLA);
            return new Base16(false).encodeAsString(messageDigest.digest(msg.getBytes(StandardCharsets.UTF_8)));
        } catch (Exception e) {
            throw new IllegalArgumentException("Error al generar la huella SHA", e);
        }
    }

    private static String getReferenciaRegistroAlta(RegistroFacturacionAltaType registroFacturaAlta) {
        StringBuilder sb = new StringBuilder();

        sb.append(getValorCampo(CAMPO_ID_EMISOR_FACTURA, registroFacturaAlta.getIDFactura().getIDEmisorFactura(), true)) //
                .append(getValorCampo(CAMPO_NUM_SERIE_FACTURA, registroFacturaAlta.getIDFactura().getNumSerieFactura(), true)) //
                .append(getValorCampo(CAMPO_FECHA_EXPEDICION_FACTURA, registroFacturaAlta.getIDFactura().getFechaExpedicionFactura(), true)) //
                .append(getValorCampo(CAMPO_TIPO_FACTURA, registroFacturaAlta.getTipoFactura().value(), true)) //
                .append(getValorCampo(CAMPO_CUOTA_TOTAL, registroFacturaAlta.getCuotaTotal(), true)) //
                .append(getValorCampo(CAMPO_IMPORTE_TOTAL, registroFacturaAlta.getImporteTotal(), true));

        if (registroFacturaAlta.getEncadenamiento() != null && registroFacturaAlta.getEncadenamiento().getRegistroAnterior() != null
                && registroFacturaAlta.getEncadenamiento().getRegistroAnterior().getHuella() != null)
            sb.append(getValorCampo(CAMPO_HUELLA, registroFacturaAlta.getEncadenamiento().getRegistroAnterior().getHuella(), true));
        else
            sb.append(getValorCampo(CAMPO_HUELLA, "", true));

        sb.append(getValorCampo(CAMPO_FECHA_HORA_HUSO_GEN_REGISTRO, registroFacturaAlta.getFechaHoraHusoGenRegistro(), false));

        return sb.toString();
    }

    private static String getReferenciaRegistroEvento(RegistroEvento registroEvento) {
        StringBuilder sb = new StringBuilder();

        return sb.append(getValorCampo(CAMPO_NIF, registroEvento.getEvento().getSistemaInformatico().getNIF(), true)) //
                .append(getValorCampo(CAMPO_ID, registroEvento.getEvento().getSistemaInformatico().getIDOtro().getID(), true)) //
                .append(getValorCampo(CAMPO_ID_SISTEMA_INFORMATICO, registroEvento.getEvento().getSistemaInformatico().getIdSistemaInformatico(),
                        true)) //
                .append(getValorCampo(CAMPO_VERSION, registroEvento.getEvento().getSistemaInformatico().getVersion(), true)) //
                .append(getValorCampo(CAMPO_NUMERO_INSTALACION, registroEvento.getEvento().getSistemaInformatico().getNumeroInstalacion(), true)) //
                .append(getValorCampo(CAMPO_NIF, registroEvento.getEvento().getObligadoEmision().getNIF(), true)) //
                .append(getValorCampo(CAMPO_TIPO_EVENTO, registroEvento.getEvento().getTipoEvento(), true)) //
                .append(getValorCampo(CAMPO_HUELLA_EVENTO, registroEvento.getEvento().getEncadenamiento().getEventoAnterior().getHuellaEvento(),
                        false)) //
                .append(getValorCampo(CAMPO_FECHA_HORA_HUSO_GEN_EVENTO, registroEvento.getEvento().getFechaHoraHusoGenEvento(), false)) //
                .toString();
    }

    private static String getReferenciaRegistroAnulacion(RegistroFacturacionAnulacionType registroFacturaAlta) {
        StringBuilder sb = new StringBuilder();

        return sb.append(getValorCampo(CAMPO_ID_EMISOR_FACTURA_ANULADA, registroFacturaAlta.getIDFactura().getIDEmisorFacturaAnulada(), true)) //
                .append(getValorCampo(CAMPO_NUM_SERIE_FACTURA_ANULADA, registroFacturaAlta.getIDFactura().getNumSerieFacturaAnulada(), true)) //
                .append(getValorCampo(CAMPO_FECHA_EXPEDICION_FACTURA_ANULADA, registroFacturaAlta.getIDFactura().getFechaExpedicionFacturaAnulada(),
                        true)) //
                .append(getValorCampo(CAMPO_HUELLA, registroFacturaAlta.getEncadenamiento().getRegistroAnterior().getHuella(), true)) //
                .append(getValorCampo(CAMPO_FECHA_HORA_HUSO_GEN_REGISTRO, registroFacturaAlta.getFechaHoraHusoGenRegistro(), false)) //
                .toString();
    }

    private static String getValorCampo(String nombre, String valor, boolean separador) {
        String campo = nombre + "=" + (valor == null ? "" : valor.trim());

        if (separador)
            return campo + "&";
        else
            return campo;
    }

    // private static String getValorCampoEncoded(String nombre, String valor, boolean separador) {
    // String campo = nombre + "=" + URLEncoder.encode(valor, StandardCharsets.UTF_8);
    //
    // if (separador)
    // return campo + "&";
    // else
    // return campo;
    // }

    public static String calcularHuellaAlta(RegistroFacturacionAltaType registroFacturaAlta) {
        return getHashVerifactu(getReferenciaRegistroAlta(registroFacturaAlta));
    }

    public static String calcularHuellaAnulacion(RegistroFacturacionAnulacionType registroFacturaAnulacion) {
        return getHashVerifactu(getReferenciaRegistroAnulacion(registroFacturaAnulacion));
    }

    public static String calcularHuellaEvento(RegistroEvento registroEvento) {
        return getHashVerifactu(getReferenciaRegistroEvento(registroEvento));
    }
}

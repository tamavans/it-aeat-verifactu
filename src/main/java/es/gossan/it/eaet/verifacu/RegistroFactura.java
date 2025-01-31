package es.gossan.it.eaet.verifacu;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Date;
import java.util.List;

import es.aeat.suministroinformacion.CalificacionOperacionType;
import es.aeat.suministroinformacion.ClaveTipoFacturaType;
import es.aeat.suministroinformacion.DesgloseType;
import es.aeat.suministroinformacion.DetalleType;
import es.aeat.suministroinformacion.IDFacturaExpedidaType;
import es.aeat.suministroinformacion.PersonaFisicaJuridicaType;
import es.aeat.suministroinformacion.PrimerRegistroCadenaType;
import es.aeat.suministroinformacion.RechazoPrevioType;
import es.aeat.suministroinformacion.RegistroFacturacionAltaType;
import es.aeat.suministroinformacion.RegistroFacturacionAltaType.Destinatarios;
import es.aeat.suministroinformacion.RegistroFacturacionAltaType.Encadenamiento;
import es.aeat.suministroinformacion.SubsanacionType;
import es.aeat.suministrolr.RegistroFacturaType;
import es.gossan.it.eaet.verifacu.format.DateTimeFormat;

public class RegistroFactura {

    private RegistroFactura() {

    }

    public static RegistroFacturaType generarRegistroAlta() {
        RegistroFacturaType registroFacturaType = new RegistroFacturaType();

        registroFacturaType.setRegistroAlta(new RegistroFacturacionAltaType());
        registroFacturaType.getRegistroAlta().setIDVersion("1.0");
        registroFacturaType.getRegistroAlta().setIDFactura(new IDFacturaExpedidaType());
        registroFacturaType.getRegistroAlta().getIDFactura().setIDEmisorFactura("48927465W"); // BI_FACTURA/COD_NUM_SERIE-->BI_NUM_SERIE/COD_EMPRESA-->BI_EMPRESA/TXT_CIF
                                                                                              // B83699363
        registroFacturaType.getRegistroAlta().getIDFactura().setNumSerieFactura("2024TT0001"); // BI_FACTURA/NUM_FACTURA
        registroFacturaType.getRegistroAlta().getIDFactura().setFechaExpedicionFactura("14-11-2024"); // BI_FACTURA/FEC_EMISION
        registroFacturaType.getRegistroAlta().setRefExterna("11111111"); // VERIFACTU_REGISTROS/COD_REGISTRO
        registroFacturaType.getRegistroAlta().setNombreRazonEmisor("Manuel Gutiérrez Pérez"); // Gossan Software Sal
        registroFacturaType.getRegistroAlta().setSubsanacion(SubsanacionType.S);
        registroFacturaType.getRegistroAlta().setRechazoPrevio(RechazoPrevioType.N);
        registroFacturaType.getRegistroAlta().setTipoFactura(ClaveTipoFacturaType.F_1); // BI_FACTURA/TIP_DOCUM ({2,5} --> F1; {6} --> R1 | R2 | R3 |
                                                                                        // R4
        registroFacturaType.getRegistroAlta().setDescripcionOperacion("Alta factura " + "2024TT0001"); // BI_FACTURA/NUM_FACTURA
        registroFacturaType.getRegistroAlta().setDesglose(new DesgloseType());

        generarDesglose(registroFacturaType.getRegistroAlta().getDesglose().getDetalleDesglose());

        registroFacturaType.getRegistroAlta()
                .setCuotaTotal(generarCuotaTotal(registroFacturaType.getRegistroAlta().getDesglose().getDetalleDesglose()));
        registroFacturaType.getRegistroAlta()
                .setImporteTotal(generarImporteTotal(registroFacturaType.getRegistroAlta().getDesglose().getDetalleDesglose()));
        registroFacturaType.getRegistroAlta().setEncadenamiento(generarEncadenamiento());
        registroFacturaType.getRegistroAlta().setSistemaInformatico(SistemaInformatico.generar());
        registroFacturaType.getRegistroAlta().setFechaHoraHusoGenRegistro(DateTimeFormat.format(new Date()));
        registroFacturaType.getRegistroAlta().setTipoHuella("01");
        registroFacturaType.getRegistroAlta().setHuella(GeneradorHuella.calcularHuellaAlta(registroFacturaType.getRegistroAlta()));
        registroFacturaType.getRegistroAlta().setDestinatarios(generarDestinatarios());

        return registroFacturaType;
    }

    private static Destinatarios generarDestinatarios() {
        Destinatarios destinatarios = new Destinatarios();

        PersonaFisicaJuridicaType personaFisicaJuridicaType = new PersonaFisicaJuridicaType();

        personaFisicaJuridicaType.setNombreRazon("Gossan Software Sal"); // BI_FACTURA/TXT_NOMBRE
        personaFisicaJuridicaType.setNIF("B83699363"); // BI_FACTURA/TXT_INDFISCAL

        destinatarios.getIDDestinatario().add(personaFisicaJuridicaType);

        return destinatarios;
    }

    /**
     * Recorre los conceptos de tipo impuesto y añade un DetalleType por cada uno.
     * 
     * Añade un DetalleType para los conceptos no asociados a impuesto.
     */
    private static void generarDesglose(List<DetalleType> listDetalleDesglose) {
        DetalleType detalleType = new DetalleType();

        detalleType.setImpuesto("01"); // Impuesto sobre el Valor Añadido (IVA)
        detalleType.setClaveRegimen("01"); // Operación de régimen general.
        detalleType.setCalificacionOperacion(CalificacionOperacionType.S_1); // TODO Será necesario que alguien confirme este valor
        detalleType.setTipoImpositivo("21.00");
        detalleType.setBaseImponibleOimporteNoSujeto("10.00");
        detalleType.setCuotaRepercutida("02.10");

        listDetalleDesglose.add(detalleType);
    }

    /**
     * Ʃ (CuotaRepercutida + CuotaRecargoEquivalencia)
     */
    private static String generarCuotaTotal(List<DetalleType> listDetalleDesglose) {
        BigDecimal sumatorio = new BigDecimal(0);

        for (DetalleType detalleType : listDetalleDesglose)
            sumatorio = sumatorio.add(new BigDecimal(detalleType.getCuotaRepercutida()))
                    .add(new BigDecimal(detalleType.getCuotaRecargoEquivalencia() != null ? detalleType.getCuotaRecargoEquivalencia() : "0"));

        return sumatorio.setScale(2, RoundingMode.HALF_UP).toPlainString();
    }

    /**
     * Ʃ (BaseImponibleOimporteNoSujeto + CuotaRepercutida + CuotaRecargoEquivalencia)
     */
    private static String generarImporteTotal(List<DetalleType> listDetalleDesglose) {
        BigDecimal sumatorio = new BigDecimal(0);

        for (DetalleType detalleType : listDetalleDesglose)
            sumatorio = sumatorio.add(new BigDecimal(detalleType.getBaseImponibleOimporteNoSujeto()))
                    .add(new BigDecimal(detalleType.getCuotaRepercutida()))
                    .add(new BigDecimal(detalleType.getCuotaRecargoEquivalencia() != null ? detalleType.getCuotaRecargoEquivalencia() : "0"));

        return sumatorio.setScale(2, RoundingMode.HALF_UP).toPlainString();
    }

    private static Encadenamiento generarEncadenamiento() {
        Encadenamiento encadenamiento = new Encadenamiento();

        encadenamiento.setPrimerRegistro(PrimerRegistroCadenaType.S);

        return encadenamiento;
    }
}

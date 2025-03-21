
package es.gossan.it.aeat.verifactu.eventossif;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;
import org.w3.xmldsig.SignatureType;


/**
 * <p>Clase Java para EventoType complex type.</p>
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.</p>
 * 
 * <pre>{@code
 * <complexType name="EventoType">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="SistemaInformatico" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}SistemaInformaticoType"/>
 *         <element name="ObligadoEmision" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}PersonaFisicaJuridicaESType"/>
 *         <element name="EmitidaPorTerceroODestinatario" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}TercerosODestinatarioType" minOccurs="0"/>
 *         <element name="TerceroODestinatario" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}PersonaFisicaJuridicaType" minOccurs="0"/>
 *         <element name="FechaHoraHusoGenEvento" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="TipoEvento" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}TipoEventoType"/>
 *         <element name="DatosPropiosEvento" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}DatosPropiosEventoType" minOccurs="0"/>
 *         <element name="OtrosDatosEvento" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}TextMax100Type" minOccurs="0"/>
 *         <element name="Encadenamiento" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}EncadenamientoType"/>
 *         <element name="TipoHuella" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}TipoHuellaType"/>
 *         <element name="HuellaEvento" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}TextMax64Type"/>
 *         <element ref="{http://www.w3.org/2000/09/xmldsig#}Signature"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "EventoType", propOrder = {
    "sistemaInformatico",
    "obligadoEmision",
    "emitidaPorTerceroODestinatario",
    "terceroODestinatario",
    "fechaHoraHusoGenEvento",
    "tipoEvento",
    "datosPropiosEvento",
    "otrosDatosEvento",
    "encadenamiento",
    "tipoHuella",
    "huellaEvento",
    "signature"
})
public class EventoType {

    @XmlElement(name = "SistemaInformatico", required = true)
    protected SistemaInformaticoType sistemaInformatico;
    /**
     * Obligado a expedir la factura.
     * 
     */
    @XmlElement(name = "ObligadoEmision", required = true)
    protected PersonaFisicaJuridicaESType obligadoEmision;
    @XmlElement(name = "EmitidaPorTerceroODestinatario")
    @XmlSchemaType(name = "string")
    protected TercerosODestinatarioType emitidaPorTerceroODestinatario;
    @XmlElement(name = "TerceroODestinatario")
    protected PersonaFisicaJuridicaType terceroODestinatario;
    /**
     * Formato: YYYY-MM-DDThh:mm:ssTZD (ej: 2024-01-01T19:20:30+01:00) (ISO 8601)
     * 
     */
    @XmlElement(name = "FechaHoraHusoGenEvento", required = true)
    protected String fechaHoraHusoGenEvento;
    @XmlElement(name = "TipoEvento", required = true)
    protected String tipoEvento;
    @XmlElement(name = "DatosPropiosEvento")
    protected DatosPropiosEventoType datosPropiosEvento;
    @XmlElement(name = "OtrosDatosEvento")
    protected String otrosDatosEvento;
    @XmlElement(name = "Encadenamiento", required = true)
    protected EncadenamientoType encadenamiento;
    @XmlElement(name = "TipoHuella", required = true)
    protected String tipoHuella;
    @XmlElement(name = "HuellaEvento", required = true)
    protected String huellaEvento;
    @XmlElement(name = "Signature", namespace = "http://www.w3.org/2000/09/xmldsig#", required = true)
    protected SignatureType signature;

    /**
     * Obtiene el valor de la propiedad sistemaInformatico.
     * 
     * @return
     *     possible object is
     *     {@link SistemaInformaticoType }
     *     
     */
    public SistemaInformaticoType getSistemaInformatico() {
        return sistemaInformatico;
    }

    /**
     * Define el valor de la propiedad sistemaInformatico.
     * 
     * @param value
     *     allowed object is
     *     {@link SistemaInformaticoType }
     *     
     */
    public void setSistemaInformatico(SistemaInformaticoType value) {
        this.sistemaInformatico = value;
    }

    /**
     * Obligado a expedir la factura.
     * 
     * @return
     *     possible object is
     *     {@link PersonaFisicaJuridicaESType }
     *     
     */
    public PersonaFisicaJuridicaESType getObligadoEmision() {
        return obligadoEmision;
    }

    /**
     * Define el valor de la propiedad obligadoEmision.
     * 
     * @param value
     *     allowed object is
     *     {@link PersonaFisicaJuridicaESType }
     *     
     * @see #getObligadoEmision()
     */
    public void setObligadoEmision(PersonaFisicaJuridicaESType value) {
        this.obligadoEmision = value;
    }

    /**
     * Obtiene el valor de la propiedad emitidaPorTerceroODestinatario.
     * 
     * @return
     *     possible object is
     *     {@link TercerosODestinatarioType }
     *     
     */
    public TercerosODestinatarioType getEmitidaPorTerceroODestinatario() {
        return emitidaPorTerceroODestinatario;
    }

    /**
     * Define el valor de la propiedad emitidaPorTerceroODestinatario.
     * 
     * @param value
     *     allowed object is
     *     {@link TercerosODestinatarioType }
     *     
     */
    public void setEmitidaPorTerceroODestinatario(TercerosODestinatarioType value) {
        this.emitidaPorTerceroODestinatario = value;
    }

    /**
     * Obtiene el valor de la propiedad terceroODestinatario.
     * 
     * @return
     *     possible object is
     *     {@link PersonaFisicaJuridicaType }
     *     
     */
    public PersonaFisicaJuridicaType getTerceroODestinatario() {
        return terceroODestinatario;
    }

    /**
     * Define el valor de la propiedad terceroODestinatario.
     * 
     * @param value
     *     allowed object is
     *     {@link PersonaFisicaJuridicaType }
     *     
     */
    public void setTerceroODestinatario(PersonaFisicaJuridicaType value) {
        this.terceroODestinatario = value;
    }

    /**
     * Formato: YYYY-MM-DDThh:mm:ssTZD (ej: 2024-01-01T19:20:30+01:00) (ISO 8601)
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFechaHoraHusoGenEvento() {
        return fechaHoraHusoGenEvento;
    }

    /**
     * Define el valor de la propiedad fechaHoraHusoGenEvento.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     * @see #getFechaHoraHusoGenEvento()
     */
    public void setFechaHoraHusoGenEvento(String value) {
        this.fechaHoraHusoGenEvento = value;
    }

    /**
     * Obtiene el valor de la propiedad tipoEvento.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTipoEvento() {
        return tipoEvento;
    }

    /**
     * Define el valor de la propiedad tipoEvento.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTipoEvento(String value) {
        this.tipoEvento = value;
    }

    /**
     * Obtiene el valor de la propiedad datosPropiosEvento.
     * 
     * @return
     *     possible object is
     *     {@link DatosPropiosEventoType }
     *     
     */
    public DatosPropiosEventoType getDatosPropiosEvento() {
        return datosPropiosEvento;
    }

    /**
     * Define el valor de la propiedad datosPropiosEvento.
     * 
     * @param value
     *     allowed object is
     *     {@link DatosPropiosEventoType }
     *     
     */
    public void setDatosPropiosEvento(DatosPropiosEventoType value) {
        this.datosPropiosEvento = value;
    }

    /**
     * Obtiene el valor de la propiedad otrosDatosEvento.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOtrosDatosEvento() {
        return otrosDatosEvento;
    }

    /**
     * Define el valor de la propiedad otrosDatosEvento.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOtrosDatosEvento(String value) {
        this.otrosDatosEvento = value;
    }

    /**
     * Obtiene el valor de la propiedad encadenamiento.
     * 
     * @return
     *     possible object is
     *     {@link EncadenamientoType }
     *     
     */
    public EncadenamientoType getEncadenamiento() {
        return encadenamiento;
    }

    /**
     * Define el valor de la propiedad encadenamiento.
     * 
     * @param value
     *     allowed object is
     *     {@link EncadenamientoType }
     *     
     */
    public void setEncadenamiento(EncadenamientoType value) {
        this.encadenamiento = value;
    }

    /**
     * Obtiene el valor de la propiedad tipoHuella.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTipoHuella() {
        return tipoHuella;
    }

    /**
     * Define el valor de la propiedad tipoHuella.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTipoHuella(String value) {
        this.tipoHuella = value;
    }

    /**
     * Obtiene el valor de la propiedad huellaEvento.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getHuellaEvento() {
        return huellaEvento;
    }

    /**
     * Define el valor de la propiedad huellaEvento.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setHuellaEvento(String value) {
        this.huellaEvento = value;
    }

    /**
     * Obtiene el valor de la propiedad signature.
     * 
     * @return
     *     possible object is
     *     {@link SignatureType }
     *     
     */
    public SignatureType getSignature() {
        return signature;
    }

    /**
     * Define el valor de la propiedad signature.
     * 
     * @param value
     *     allowed object is
     *     {@link SignatureType }
     *     
     */
    public void setSignature(SignatureType value) {
        this.signature = value;
    }

}

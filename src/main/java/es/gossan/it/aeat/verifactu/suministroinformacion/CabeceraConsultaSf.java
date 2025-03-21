
package es.gossan.it.aeat.verifactu.suministroinformacion;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * Cabecera de la Cobnsulta
 * 
 * <p>Clase Java para CabeceraConsultaSf complex type.</p>
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.</p>
 * 
 * <pre>{@code
 * <complexType name="CabeceraConsultaSf">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="IDVersion" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/SuministroInformacion.xsd}VersionType"/>
 *         <choice>
 *           <element name="ObligadoEmision" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/SuministroInformacion.xsd}ObligadoEmisionConsultaType" minOccurs="0"/>
 *           <element name="Destinatario" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/SuministroInformacion.xsd}PersonaFisicaJuridicaESType" minOccurs="0"/>
 *         </choice>
 *         <element name="IndicadorRepresentante" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/SuministroInformacion.xsd}IndicadorRepresentanteType" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "CabeceraConsultaSf", propOrder = {
    "idVersion",
    "obligadoEmision",
    "destinatario",
    "indicadorRepresentante"
})
public class CabeceraConsultaSf {

    @XmlElement(name = "IDVersion", required = true)
    protected String idVersion;
    /**
     * Obligado a la emision de los registros de facturacion
     * 
     */
    @XmlElement(name = "ObligadoEmision")
    protected ObligadoEmisionConsultaType obligadoEmision;
    /**
     * Destinatario (a veces también denominado contraparte, es decir, el cliente) de la operación
     * 
     */
    @XmlElement(name = "Destinatario")
    protected PersonaFisicaJuridicaESType destinatario;
    /**
     * Flag opcional que tendrá valor S si quien realiza la cosulta es el representante/asesor del obligado tributario. Permite, a quien realiza la cosulta, obtener los registros de facturación en los que figura como representante. Este flag solo se puede cumplimentar cuando esté informado el obligado tributario en la consulta
     * 
     */
    @XmlElement(name = "IndicadorRepresentante")
    @XmlSchemaType(name = "string")
    protected IndicadorRepresentanteType indicadorRepresentante;

    /**
     * Obtiene el valor de la propiedad idVersion.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getIDVersion() {
        return idVersion;
    }

    /**
     * Define el valor de la propiedad idVersion.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setIDVersion(String value) {
        this.idVersion = value;
    }

    /**
     * Obligado a la emision de los registros de facturacion
     * 
     * @return
     *     possible object is
     *     {@link ObligadoEmisionConsultaType }
     *     
     */
    public ObligadoEmisionConsultaType getObligadoEmision() {
        return obligadoEmision;
    }

    /**
     * Define el valor de la propiedad obligadoEmision.
     * 
     * @param value
     *     allowed object is
     *     {@link ObligadoEmisionConsultaType }
     *     
     * @see #getObligadoEmision()
     */
    public void setObligadoEmision(ObligadoEmisionConsultaType value) {
        this.obligadoEmision = value;
    }

    /**
     * Destinatario (a veces también denominado contraparte, es decir, el cliente) de la operación
     * 
     * @return
     *     possible object is
     *     {@link PersonaFisicaJuridicaESType }
     *     
     */
    public PersonaFisicaJuridicaESType getDestinatario() {
        return destinatario;
    }

    /**
     * Define el valor de la propiedad destinatario.
     * 
     * @param value
     *     allowed object is
     *     {@link PersonaFisicaJuridicaESType }
     *     
     * @see #getDestinatario()
     */
    public void setDestinatario(PersonaFisicaJuridicaESType value) {
        this.destinatario = value;
    }

    /**
     * Flag opcional que tendrá valor S si quien realiza la cosulta es el representante/asesor del obligado tributario. Permite, a quien realiza la cosulta, obtener los registros de facturación en los que figura como representante. Este flag solo se puede cumplimentar cuando esté informado el obligado tributario en la consulta
     * 
     * @return
     *     possible object is
     *     {@link IndicadorRepresentanteType }
     *     
     */
    public IndicadorRepresentanteType getIndicadorRepresentante() {
        return indicadorRepresentante;
    }

    /**
     * Define el valor de la propiedad indicadorRepresentante.
     * 
     * @param value
     *     allowed object is
     *     {@link IndicadorRepresentanteType }
     *     
     * @see #getIndicadorRepresentante()
     */
    public void setIndicadorRepresentante(IndicadorRepresentanteType value) {
        this.indicadorRepresentante = value;
    }

}

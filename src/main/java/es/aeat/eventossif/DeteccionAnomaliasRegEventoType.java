
package es.aeat.eventossif;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para DeteccionAnomaliasRegEventoType complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="DeteccionAnomaliasRegEventoType"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="TipoAnomalia" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}TipoAnomaliaType"/&gt;
 *         &lt;element name="OtrosDatosAnomalia" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}TextMax100Type" minOccurs="0"/&gt;
 *         &lt;element name="RegEventoAnomalo" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}RegEventoType" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DeteccionAnomaliasRegEventoType", propOrder = {
    "tipoAnomalia",
    "otrosDatosAnomalia",
    "regEventoAnomalo"
})
public class DeteccionAnomaliasRegEventoType {

    @XmlElement(name = "TipoAnomalia", required = true)
    protected String tipoAnomalia;
    @XmlElement(name = "OtrosDatosAnomalia")
    protected String otrosDatosAnomalia;
    @XmlElement(name = "RegEventoAnomalo")
    protected RegEventoType regEventoAnomalo;

    /**
     * Obtiene el valor de la propiedad tipoAnomalia.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getTipoAnomalia() {
        return tipoAnomalia;
    }

    /**
     * Define el valor de la propiedad tipoAnomalia.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setTipoAnomalia(String value) {
        this.tipoAnomalia = value;
    }

    /**
     * Obtiene el valor de la propiedad otrosDatosAnomalia.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getOtrosDatosAnomalia() {
        return otrosDatosAnomalia;
    }

    /**
     * Define el valor de la propiedad otrosDatosAnomalia.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setOtrosDatosAnomalia(String value) {
        this.otrosDatosAnomalia = value;
    }

    /**
     * Obtiene el valor de la propiedad regEventoAnomalo.
     * 
     * @return
     *     possible object is
     *     {@link RegEventoType }
     *     
     */
    public RegEventoType getRegEventoAnomalo() {
        return regEventoAnomalo;
    }

    /**
     * Define el valor de la propiedad regEventoAnomalo.
     * 
     * @param value
     *     allowed object is
     *     {@link RegEventoType }
     *     
     */
    public void setRegEventoAnomalo(RegEventoType value) {
        this.regEventoAnomalo = value;
    }

}

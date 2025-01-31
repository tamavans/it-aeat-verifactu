
package es.aeat.eventossif;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para DeteccionAnomaliasRegFacturacionType complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="DeteccionAnomaliasRegFacturacionType"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="TipoAnomalia" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}TipoAnomaliaType"/&gt;
 *         &lt;element name="OtrosDatosAnomalia" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}TextMax100Type" minOccurs="0"/&gt;
 *         &lt;element name="RegistroFacturacionAnomalo" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}IDFacturaExpedidaType" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DeteccionAnomaliasRegFacturacionType", propOrder = {
    "tipoAnomalia",
    "otrosDatosAnomalia",
    "registroFacturacionAnomalo"
})
public class DeteccionAnomaliasRegFacturacionType {

    @XmlElement(name = "TipoAnomalia", required = true)
    protected String tipoAnomalia;
    @XmlElement(name = "OtrosDatosAnomalia")
    protected String otrosDatosAnomalia;
    @XmlElement(name = "RegistroFacturacionAnomalo")
    protected IDFacturaExpedidaType registroFacturacionAnomalo;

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
     * Obtiene el valor de la propiedad registroFacturacionAnomalo.
     * 
     * @return
     *     possible object is
     *     {@link IDFacturaExpedidaType }
     *     
     */
    public IDFacturaExpedidaType getRegistroFacturacionAnomalo() {
        return registroFacturacionAnomalo;
    }

    /**
     * Define el valor de la propiedad registroFacturacionAnomalo.
     * 
     * @param value
     *     allowed object is
     *     {@link IDFacturaExpedidaType }
     *     
     */
    public void setRegistroFacturacionAnomalo(IDFacturaExpedidaType value) {
        this.registroFacturacionAnomalo = value;
    }

}

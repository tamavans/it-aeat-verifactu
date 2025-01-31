
package es.aeat.eventossif;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para EncadenamientoType complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="EncadenamientoType"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;choice&gt;
 *         &lt;element name="PrimerEvento" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}TextMax1Type"/&gt;
 *         &lt;element name="EventoAnterior" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}RegEventoAntType"/&gt;
 *       &lt;/choice&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "EncadenamientoType", propOrder = {
    "primerEvento",
    "eventoAnterior"
})
public class EncadenamientoType {

    @XmlElement(name = "PrimerEvento")
    protected String primerEvento;
    @XmlElement(name = "EventoAnterior")
    protected RegEventoAntType eventoAnterior;

    /**
     * Obtiene el valor de la propiedad primerEvento.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getPrimerEvento() {
        return primerEvento;
    }

    /**
     * Define el valor de la propiedad primerEvento.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setPrimerEvento(String value) {
        this.primerEvento = value;
    }

    /**
     * Obtiene el valor de la propiedad eventoAnterior.
     * 
     * @return
     *     possible object is
     *     {@link RegEventoAntType }
     *     
     */
    public RegEventoAntType getEventoAnterior() {
        return eventoAnterior;
    }

    /**
     * Define el valor de la propiedad eventoAnterior.
     * 
     * @param value
     *     allowed object is
     *     {@link RegEventoAntType }
     *     
     */
    public void setEventoAnterior(RegEventoAntType value) {
        this.eventoAnterior = value;
    }

}

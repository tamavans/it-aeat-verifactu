
package es.gossan.it.aeat.verifactu.eventossif;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para RegEventoAntType complex type.</p>
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.</p>
 * 
 * <pre>{@code
 * <complexType name="RegEventoAntType">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="TipoEvento" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}TipoEventoType"/>
 *         <element name="FechaHoraHusoGenEvento" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="HuellaEvento" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}TextMax64Type"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RegEventoAntType", propOrder = {
    "tipoEvento",
    "fechaHoraHusoGenEvento",
    "huellaEvento"
})
public class RegEventoAntType {

    @XmlElement(name = "TipoEvento", required = true)
    protected String tipoEvento;
    /**
     * Formato: YYYY-MM-DDThh:mm:ssTZD (ej: 2024-01-01T19:20:30+01:00) (ISO 8601)
     * 
     */
    @XmlElement(name = "FechaHoraHusoGenEvento", required = true)
    protected String fechaHoraHusoGenEvento;
    @XmlElement(name = "HuellaEvento", required = true)
    protected String huellaEvento;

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

}

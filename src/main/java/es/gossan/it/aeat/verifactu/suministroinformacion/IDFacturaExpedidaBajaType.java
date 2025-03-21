
package es.gossan.it.aeat.verifactu.suministroinformacion;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * Datos de identificación de factura que se anula para operaciones de baja
 * 
 * <p>Clase Java para IDFacturaExpedidaBajaType complex type.</p>
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.</p>
 * 
 * <pre>{@code
 * <complexType name="IDFacturaExpedidaBajaType">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="IDEmisorFacturaAnulada" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/SuministroInformacion.xsd}NIFType"/>
 *         <element name="NumSerieFacturaAnulada" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/SuministroInformacion.xsd}TextoIDFacturaType"/>
 *         <element name="FechaExpedicionFacturaAnulada" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/SuministroInformacion.xsd}fecha"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "IDFacturaExpedidaBajaType", propOrder = {
    "idEmisorFacturaAnulada",
    "numSerieFacturaAnulada",
    "fechaExpedicionFacturaAnulada"
})
public class IDFacturaExpedidaBajaType {

    /**
     * NIF del obligado
     * 
     */
    @XmlElement(name = "IDEmisorFacturaAnulada", required = true)
    protected String idEmisorFacturaAnulada;
    /**
     * Nº Serie+Nº Factura de la Factura que se anula.
     * 
     */
    @XmlElement(name = "NumSerieFacturaAnulada", required = true)
    protected String numSerieFacturaAnulada;
    /**
     * Fecha de emisión de la factura que se anula
     * 
     */
    @XmlElement(name = "FechaExpedicionFacturaAnulada", required = true)
    protected String fechaExpedicionFacturaAnulada;

    /**
     * NIF del obligado
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getIDEmisorFacturaAnulada() {
        return idEmisorFacturaAnulada;
    }

    /**
     * Define el valor de la propiedad idEmisorFacturaAnulada.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     * @see #getIDEmisorFacturaAnulada()
     */
    public void setIDEmisorFacturaAnulada(String value) {
        this.idEmisorFacturaAnulada = value;
    }

    /**
     * Nº Serie+Nº Factura de la Factura que se anula.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNumSerieFacturaAnulada() {
        return numSerieFacturaAnulada;
    }

    /**
     * Define el valor de la propiedad numSerieFacturaAnulada.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     * @see #getNumSerieFacturaAnulada()
     */
    public void setNumSerieFacturaAnulada(String value) {
        this.numSerieFacturaAnulada = value;
    }

    /**
     * Fecha de emisión de la factura que se anula
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFechaExpedicionFacturaAnulada() {
        return fechaExpedicionFacturaAnulada;
    }

    /**
     * Define el valor de la propiedad fechaExpedicionFacturaAnulada.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     * @see #getFechaExpedicionFacturaAnulada()
     */
    public void setFechaExpedicionFacturaAnulada(String value) {
        this.fechaExpedicionFacturaAnulada = value;
    }

}

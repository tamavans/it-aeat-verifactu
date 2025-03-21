
package es.gossan.it.aeat.verifactu.respuestaconsultalr;

import es.gossan.it.aeat.verifactu.suministroinformacion.DatosPresentacion2Type;
import es.gossan.it.aeat.verifactu.suministroinformacion.IDFacturaExpedidaType;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para RegistroRespuestaConsultaRegFacturacionType complex type.</p>
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.</p>
 * 
 * <pre>{@code
 * <complexType name="RegistroRespuestaConsultaRegFacturacionType">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="IDFactura" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/SuministroInformacion.xsd}IDFacturaExpedidaType"/>
 *         <element name="DatosRegistroFacturacion" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/RespuestaConsultaLR.xsd}RespuestaDatosRegistroFacturacionType"/>
 *         <element name="DatosPresentacion" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/SuministroInformacion.xsd}DatosPresentacion2Type" minOccurs="0"/>
 *         <element name="EstadoRegistro" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/RespuestaConsultaLR.xsd}EstadoRegFactuType"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RegistroRespuestaConsultaRegFacturacionType", propOrder = {
    "idFactura",
    "datosRegistroFacturacion",
    "datosPresentacion",
    "estadoRegistro"
})
public class RegistroRespuestaConsultaRegFacturacionType {

    @XmlElement(name = "IDFactura", required = true)
    protected IDFacturaExpedidaType idFactura;
    @XmlElement(name = "DatosRegistroFacturacion", required = true)
    protected RespuestaDatosRegistroFacturacionType datosRegistroFacturacion;
    @XmlElement(name = "DatosPresentacion")
    protected DatosPresentacion2Type datosPresentacion;
    @XmlElement(name = "EstadoRegistro", required = true)
    protected EstadoRegFactuType estadoRegistro;

    /**
     * Obtiene el valor de la propiedad idFactura.
     * 
     * @return
     *     possible object is
     *     {@link IDFacturaExpedidaType }
     *     
     */
    public IDFacturaExpedidaType getIDFactura() {
        return idFactura;
    }

    /**
     * Define el valor de la propiedad idFactura.
     * 
     * @param value
     *     allowed object is
     *     {@link IDFacturaExpedidaType }
     *     
     */
    public void setIDFactura(IDFacturaExpedidaType value) {
        this.idFactura = value;
    }

    /**
     * Obtiene el valor de la propiedad datosRegistroFacturacion.
     * 
     * @return
     *     possible object is
     *     {@link RespuestaDatosRegistroFacturacionType }
     *     
     */
    public RespuestaDatosRegistroFacturacionType getDatosRegistroFacturacion() {
        return datosRegistroFacturacion;
    }

    /**
     * Define el valor de la propiedad datosRegistroFacturacion.
     * 
     * @param value
     *     allowed object is
     *     {@link RespuestaDatosRegistroFacturacionType }
     *     
     */
    public void setDatosRegistroFacturacion(RespuestaDatosRegistroFacturacionType value) {
        this.datosRegistroFacturacion = value;
    }

    /**
     * Obtiene el valor de la propiedad datosPresentacion.
     * 
     * @return
     *     possible object is
     *     {@link DatosPresentacion2Type }
     *     
     */
    public DatosPresentacion2Type getDatosPresentacion() {
        return datosPresentacion;
    }

    /**
     * Define el valor de la propiedad datosPresentacion.
     * 
     * @param value
     *     allowed object is
     *     {@link DatosPresentacion2Type }
     *     
     */
    public void setDatosPresentacion(DatosPresentacion2Type value) {
        this.datosPresentacion = value;
    }

    /**
     * Obtiene el valor de la propiedad estadoRegistro.
     * 
     * @return
     *     possible object is
     *     {@link EstadoRegFactuType }
     *     
     */
    public EstadoRegFactuType getEstadoRegistro() {
        return estadoRegistro;
    }

    /**
     * Define el valor de la propiedad estadoRegistro.
     * 
     * @param value
     *     allowed object is
     *     {@link EstadoRegFactuType }
     *     
     */
    public void setEstadoRegistro(EstadoRegFactuType value) {
        this.estadoRegistro = value;
    }

}

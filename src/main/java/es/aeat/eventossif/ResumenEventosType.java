
package es.aeat.eventossif;

import java.util.ArrayList;
import java.util.List;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para ResumenEventosType complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="ResumenEventosType"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="TipoEvento" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}TipoEventoAgrType" maxOccurs="20"/&gt;
 *         &lt;element name="RegistroFacturacionInicialPeriodo" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}IDFacturaExpedidaHuellaType" minOccurs="0"/&gt;
 *         &lt;element name="RegistroFacturacionFinalPeriodo" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}IDFacturaExpedidaHuellaType" minOccurs="0"/&gt;
 *         &lt;element name="NumeroDeRegistrosFacturacionAltaGenerados" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}DigitosMax6Type"/&gt;
 *         &lt;element name="SumaCuotaTotalAlta" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}ImporteSgn12.2Type"/&gt;
 *         &lt;element name="SumaImporteTotalAlta" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}ImporteSgn12.2Type"/&gt;
 *         &lt;element name="NumeroDeRegistrosFacturacionAnulacionGenerados" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}DigitosMax6Type"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ResumenEventosType", propOrder = {
    "tipoEvento",
    "registroFacturacionInicialPeriodo",
    "registroFacturacionFinalPeriodo",
    "numeroDeRegistrosFacturacionAltaGenerados",
    "sumaCuotaTotalAlta",
    "sumaImporteTotalAlta",
    "numeroDeRegistrosFacturacionAnulacionGenerados"
})
public class ResumenEventosType {

    @XmlElement(name = "TipoEvento", required = true)
    protected List<TipoEventoAgrType> tipoEvento;
    @XmlElement(name = "RegistroFacturacionInicialPeriodo")
    protected IDFacturaExpedidaHuellaType registroFacturacionInicialPeriodo;
    @XmlElement(name = "RegistroFacturacionFinalPeriodo")
    protected IDFacturaExpedidaHuellaType registroFacturacionFinalPeriodo;
    @XmlElement(name = "NumeroDeRegistrosFacturacionAltaGenerados", required = true)
    protected String numeroDeRegistrosFacturacionAltaGenerados;
    @XmlElement(name = "SumaCuotaTotalAlta", required = true)
    protected String sumaCuotaTotalAlta;
    @XmlElement(name = "SumaImporteTotalAlta", required = true)
    protected String sumaImporteTotalAlta;
    @XmlElement(name = "NumeroDeRegistrosFacturacionAnulacionGenerados", required = true)
    protected String numeroDeRegistrosFacturacionAnulacionGenerados;

    /**
     * Gets the value of the tipoEvento property.
     * 
     * <p>
     * This accessor method returns a reference to the live list,
     * not a snapshot. Therefore any modification you make to the
     * returned list will be present inside the Jakarta XML Binding object.
     * This is why there is not a <CODE>set</CODE> method for the tipoEvento property.
     * 
     * <p>
     * For example, to add a new item, do as follows:
     * <pre>
     *    getTipoEvento().add(newItem);
     * </pre>
     * 
     * 
     * <p>
     * Objects of the following type(s) are allowed in the list
     * {@link TipoEventoAgrType }
     * 
     * 
     */
    public List<TipoEventoAgrType> getTipoEvento() {
        if (tipoEvento == null) {
            tipoEvento = new ArrayList<TipoEventoAgrType>();
        }
        return this.tipoEvento;
    }

    /**
     * Obtiene el valor de la propiedad registroFacturacionInicialPeriodo.
     * 
     * @return
     *     possible object is
     *     {@link IDFacturaExpedidaHuellaType }
     *     
     */
    public IDFacturaExpedidaHuellaType getRegistroFacturacionInicialPeriodo() {
        return registroFacturacionInicialPeriodo;
    }

    /**
     * Define el valor de la propiedad registroFacturacionInicialPeriodo.
     * 
     * @param value
     *     allowed object is
     *     {@link IDFacturaExpedidaHuellaType }
     *     
     */
    public void setRegistroFacturacionInicialPeriodo(IDFacturaExpedidaHuellaType value) {
        this.registroFacturacionInicialPeriodo = value;
    }

    /**
     * Obtiene el valor de la propiedad registroFacturacionFinalPeriodo.
     * 
     * @return
     *     possible object is
     *     {@link IDFacturaExpedidaHuellaType }
     *     
     */
    public IDFacturaExpedidaHuellaType getRegistroFacturacionFinalPeriodo() {
        return registroFacturacionFinalPeriodo;
    }

    /**
     * Define el valor de la propiedad registroFacturacionFinalPeriodo.
     * 
     * @param value
     *     allowed object is
     *     {@link IDFacturaExpedidaHuellaType }
     *     
     */
    public void setRegistroFacturacionFinalPeriodo(IDFacturaExpedidaHuellaType value) {
        this.registroFacturacionFinalPeriodo = value;
    }

    /**
     * Obtiene el valor de la propiedad numeroDeRegistrosFacturacionAltaGenerados.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNumeroDeRegistrosFacturacionAltaGenerados() {
        return numeroDeRegistrosFacturacionAltaGenerados;
    }

    /**
     * Define el valor de la propiedad numeroDeRegistrosFacturacionAltaGenerados.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNumeroDeRegistrosFacturacionAltaGenerados(String value) {
        this.numeroDeRegistrosFacturacionAltaGenerados = value;
    }

    /**
     * Obtiene el valor de la propiedad sumaCuotaTotalAlta.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSumaCuotaTotalAlta() {
        return sumaCuotaTotalAlta;
    }

    /**
     * Define el valor de la propiedad sumaCuotaTotalAlta.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSumaCuotaTotalAlta(String value) {
        this.sumaCuotaTotalAlta = value;
    }

    /**
     * Obtiene el valor de la propiedad sumaImporteTotalAlta.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getSumaImporteTotalAlta() {
        return sumaImporteTotalAlta;
    }

    /**
     * Define el valor de la propiedad sumaImporteTotalAlta.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setSumaImporteTotalAlta(String value) {
        this.sumaImporteTotalAlta = value;
    }

    /**
     * Obtiene el valor de la propiedad numeroDeRegistrosFacturacionAnulacionGenerados.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNumeroDeRegistrosFacturacionAnulacionGenerados() {
        return numeroDeRegistrosFacturacionAnulacionGenerados;
    }

    /**
     * Define el valor de la propiedad numeroDeRegistrosFacturacionAnulacionGenerados.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNumeroDeRegistrosFacturacionAnulacionGenerados(String value) {
        this.numeroDeRegistrosFacturacionAnulacionGenerados = value;
    }

}

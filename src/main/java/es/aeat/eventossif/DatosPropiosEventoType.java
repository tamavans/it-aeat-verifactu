
package es.aeat.eventossif;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para DatosPropiosEventoType complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="DatosPropiosEventoType"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;choice&gt;
 *         &lt;element name="LanzamientoProcesoDeteccionAnomaliasRegFacturacion" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}LanzamientoProcesoDeteccionAnomaliasRegFacturacionType"/&gt;
 *         &lt;element name="DeteccionAnomaliasRegFacturacion" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}DeteccionAnomaliasRegFacturacionType"/&gt;
 *         &lt;element name="LanzamientoProcesoDeteccionAnomaliasRegEvento" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}LanzamientoProcesoDeteccionAnomaliasRegEventoType"/&gt;
 *         &lt;element name="DeteccionAnomaliasRegEvento" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}DeteccionAnomaliasRegEventoType"/&gt;
 *         &lt;element name="ExportacionRegFacturacionPeriodo" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}ExportacionRegFacturacionPeriodoType"/&gt;
 *         &lt;element name="ExportacionRegEventoPeriodo" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}ExportacionRegEventoPeriodoType"/&gt;
 *         &lt;element name="ResumenEventos" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}ResumenEventosType"/&gt;
 *       &lt;/choice&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DatosPropiosEventoType", propOrder = {
    "lanzamientoProcesoDeteccionAnomaliasRegFacturacion",
    "deteccionAnomaliasRegFacturacion",
    "lanzamientoProcesoDeteccionAnomaliasRegEvento",
    "deteccionAnomaliasRegEvento",
    "exportacionRegFacturacionPeriodo",
    "exportacionRegEventoPeriodo",
    "resumenEventos"
})
public class DatosPropiosEventoType {

    @XmlElement(name = "LanzamientoProcesoDeteccionAnomaliasRegFacturacion")
    protected LanzamientoProcesoDeteccionAnomaliasRegFacturacionType lanzamientoProcesoDeteccionAnomaliasRegFacturacion;
    @XmlElement(name = "DeteccionAnomaliasRegFacturacion")
    protected DeteccionAnomaliasRegFacturacionType deteccionAnomaliasRegFacturacion;
    @XmlElement(name = "LanzamientoProcesoDeteccionAnomaliasRegEvento")
    protected LanzamientoProcesoDeteccionAnomaliasRegEventoType lanzamientoProcesoDeteccionAnomaliasRegEvento;
    @XmlElement(name = "DeteccionAnomaliasRegEvento")
    protected DeteccionAnomaliasRegEventoType deteccionAnomaliasRegEvento;
    @XmlElement(name = "ExportacionRegFacturacionPeriodo")
    protected ExportacionRegFacturacionPeriodoType exportacionRegFacturacionPeriodo;
    @XmlElement(name = "ExportacionRegEventoPeriodo")
    protected ExportacionRegEventoPeriodoType exportacionRegEventoPeriodo;
    @XmlElement(name = "ResumenEventos")
    protected ResumenEventosType resumenEventos;

    /**
     * Obtiene el valor de la propiedad lanzamientoProcesoDeteccionAnomaliasRegFacturacion.
     * 
     * @return
     *     possible object is
     *     {@link LanzamientoProcesoDeteccionAnomaliasRegFacturacionType }
     *     
     */
    public LanzamientoProcesoDeteccionAnomaliasRegFacturacionType getLanzamientoProcesoDeteccionAnomaliasRegFacturacion() {
        return lanzamientoProcesoDeteccionAnomaliasRegFacturacion;
    }

    /**
     * Define el valor de la propiedad lanzamientoProcesoDeteccionAnomaliasRegFacturacion.
     * 
     * @param value
     *     allowed object is
     *     {@link LanzamientoProcesoDeteccionAnomaliasRegFacturacionType }
     *     
     */
    public void setLanzamientoProcesoDeteccionAnomaliasRegFacturacion(LanzamientoProcesoDeteccionAnomaliasRegFacturacionType value) {
        this.lanzamientoProcesoDeteccionAnomaliasRegFacturacion = value;
    }

    /**
     * Obtiene el valor de la propiedad deteccionAnomaliasRegFacturacion.
     * 
     * @return
     *     possible object is
     *     {@link DeteccionAnomaliasRegFacturacionType }
     *     
     */
    public DeteccionAnomaliasRegFacturacionType getDeteccionAnomaliasRegFacturacion() {
        return deteccionAnomaliasRegFacturacion;
    }

    /**
     * Define el valor de la propiedad deteccionAnomaliasRegFacturacion.
     * 
     * @param value
     *     allowed object is
     *     {@link DeteccionAnomaliasRegFacturacionType }
     *     
     */
    public void setDeteccionAnomaliasRegFacturacion(DeteccionAnomaliasRegFacturacionType value) {
        this.deteccionAnomaliasRegFacturacion = value;
    }

    /**
     * Obtiene el valor de la propiedad lanzamientoProcesoDeteccionAnomaliasRegEvento.
     * 
     * @return
     *     possible object is
     *     {@link LanzamientoProcesoDeteccionAnomaliasRegEventoType }
     *     
     */
    public LanzamientoProcesoDeteccionAnomaliasRegEventoType getLanzamientoProcesoDeteccionAnomaliasRegEvento() {
        return lanzamientoProcesoDeteccionAnomaliasRegEvento;
    }

    /**
     * Define el valor de la propiedad lanzamientoProcesoDeteccionAnomaliasRegEvento.
     * 
     * @param value
     *     allowed object is
     *     {@link LanzamientoProcesoDeteccionAnomaliasRegEventoType }
     *     
     */
    public void setLanzamientoProcesoDeteccionAnomaliasRegEvento(LanzamientoProcesoDeteccionAnomaliasRegEventoType value) {
        this.lanzamientoProcesoDeteccionAnomaliasRegEvento = value;
    }

    /**
     * Obtiene el valor de la propiedad deteccionAnomaliasRegEvento.
     * 
     * @return
     *     possible object is
     *     {@link DeteccionAnomaliasRegEventoType }
     *     
     */
    public DeteccionAnomaliasRegEventoType getDeteccionAnomaliasRegEvento() {
        return deteccionAnomaliasRegEvento;
    }

    /**
     * Define el valor de la propiedad deteccionAnomaliasRegEvento.
     * 
     * @param value
     *     allowed object is
     *     {@link DeteccionAnomaliasRegEventoType }
     *     
     */
    public void setDeteccionAnomaliasRegEvento(DeteccionAnomaliasRegEventoType value) {
        this.deteccionAnomaliasRegEvento = value;
    }

    /**
     * Obtiene el valor de la propiedad exportacionRegFacturacionPeriodo.
     * 
     * @return
     *     possible object is
     *     {@link ExportacionRegFacturacionPeriodoType }
     *     
     */
    public ExportacionRegFacturacionPeriodoType getExportacionRegFacturacionPeriodo() {
        return exportacionRegFacturacionPeriodo;
    }

    /**
     * Define el valor de la propiedad exportacionRegFacturacionPeriodo.
     * 
     * @param value
     *     allowed object is
     *     {@link ExportacionRegFacturacionPeriodoType }
     *     
     */
    public void setExportacionRegFacturacionPeriodo(ExportacionRegFacturacionPeriodoType value) {
        this.exportacionRegFacturacionPeriodo = value;
    }

    /**
     * Obtiene el valor de la propiedad exportacionRegEventoPeriodo.
     * 
     * @return
     *     possible object is
     *     {@link ExportacionRegEventoPeriodoType }
     *     
     */
    public ExportacionRegEventoPeriodoType getExportacionRegEventoPeriodo() {
        return exportacionRegEventoPeriodo;
    }

    /**
     * Define el valor de la propiedad exportacionRegEventoPeriodo.
     * 
     * @param value
     *     allowed object is
     *     {@link ExportacionRegEventoPeriodoType }
     *     
     */
    public void setExportacionRegEventoPeriodo(ExportacionRegEventoPeriodoType value) {
        this.exportacionRegEventoPeriodo = value;
    }

    /**
     * Obtiene el valor de la propiedad resumenEventos.
     * 
     * @return
     *     possible object is
     *     {@link ResumenEventosType }
     *     
     */
    public ResumenEventosType getResumenEventos() {
        return resumenEventos;
    }

    /**
     * Define el valor de la propiedad resumenEventos.
     * 
     * @param value
     *     allowed object is
     *     {@link ResumenEventosType }
     *     
     */
    public void setResumenEventos(ResumenEventosType value) {
        this.resumenEventos = value;
    }

}

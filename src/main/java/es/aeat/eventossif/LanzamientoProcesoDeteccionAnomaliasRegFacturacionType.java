
package es.aeat.eventossif;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para LanzamientoProcesoDeteccionAnomaliasRegFacturacionType complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="LanzamientoProcesoDeteccionAnomaliasRegFacturacionType"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="RealizadoProcesoSobreIntegridadHuellasRegFacturacion" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}SiNoType"/&gt;
 *         &lt;element name="NumeroDeRegistrosFacturacionProcesadosSobreIntegridadHuellas" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}DigitosMax7Type" minOccurs="0"/&gt;
 *         &lt;element name="RealizadoProcesoSobreIntegridadFirmasRegFacturacion" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}SiNoType"/&gt;
 *         &lt;element name="NumeroDeRegistrosFacturacionProcesadosSobreIntegridadFirmas" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}DigitosMax7Type" minOccurs="0"/&gt;
 *         &lt;element name="RealizadoProcesoSobreTrazabilidadCadenaRegFacturacion" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}SiNoType"/&gt;
 *         &lt;element name="NumeroDeRegistrosFacturacionProcesadosSobreTrazabilidadCadena" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}DigitosMax7Type" minOccurs="0"/&gt;
 *         &lt;element name="RealizadoProcesoSobreTrazabilidadFechasRegFacturacion" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}SiNoType"/&gt;
 *         &lt;element name="NumeroDeRegistrosFacturacionProcesadosSobreTrazabilidadFechas" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}DigitosMax7Type" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "LanzamientoProcesoDeteccionAnomaliasRegFacturacionType", propOrder = {
    "realizadoProcesoSobreIntegridadHuellasRegFacturacion",
    "numeroDeRegistrosFacturacionProcesadosSobreIntegridadHuellas",
    "realizadoProcesoSobreIntegridadFirmasRegFacturacion",
    "numeroDeRegistrosFacturacionProcesadosSobreIntegridadFirmas",
    "realizadoProcesoSobreTrazabilidadCadenaRegFacturacion",
    "numeroDeRegistrosFacturacionProcesadosSobreTrazabilidadCadena",
    "realizadoProcesoSobreTrazabilidadFechasRegFacturacion",
    "numeroDeRegistrosFacturacionProcesadosSobreTrazabilidadFechas"
})
public class LanzamientoProcesoDeteccionAnomaliasRegFacturacionType {

    @XmlElement(name = "RealizadoProcesoSobreIntegridadHuellasRegFacturacion", required = true)
    @XmlSchemaType(name = "string")
    protected SiNoType realizadoProcesoSobreIntegridadHuellasRegFacturacion;
    @XmlElement(name = "NumeroDeRegistrosFacturacionProcesadosSobreIntegridadHuellas")
    protected String numeroDeRegistrosFacturacionProcesadosSobreIntegridadHuellas;
    @XmlElement(name = "RealizadoProcesoSobreIntegridadFirmasRegFacturacion", required = true)
    @XmlSchemaType(name = "string")
    protected SiNoType realizadoProcesoSobreIntegridadFirmasRegFacturacion;
    @XmlElement(name = "NumeroDeRegistrosFacturacionProcesadosSobreIntegridadFirmas")
    protected String numeroDeRegistrosFacturacionProcesadosSobreIntegridadFirmas;
    @XmlElement(name = "RealizadoProcesoSobreTrazabilidadCadenaRegFacturacion", required = true)
    @XmlSchemaType(name = "string")
    protected SiNoType realizadoProcesoSobreTrazabilidadCadenaRegFacturacion;
    @XmlElement(name = "NumeroDeRegistrosFacturacionProcesadosSobreTrazabilidadCadena")
    protected String numeroDeRegistrosFacturacionProcesadosSobreTrazabilidadCadena;
    @XmlElement(name = "RealizadoProcesoSobreTrazabilidadFechasRegFacturacion", required = true)
    @XmlSchemaType(name = "string")
    protected SiNoType realizadoProcesoSobreTrazabilidadFechasRegFacturacion;
    @XmlElement(name = "NumeroDeRegistrosFacturacionProcesadosSobreTrazabilidadFechas")
    protected String numeroDeRegistrosFacturacionProcesadosSobreTrazabilidadFechas;

    /**
     * Obtiene el valor de la propiedad realizadoProcesoSobreIntegridadHuellasRegFacturacion.
     * 
     * @return
     *     possible object is
     *     {@link SiNoType }
     *     
     */
    public SiNoType getRealizadoProcesoSobreIntegridadHuellasRegFacturacion() {
        return realizadoProcesoSobreIntegridadHuellasRegFacturacion;
    }

    /**
     * Define el valor de la propiedad realizadoProcesoSobreIntegridadHuellasRegFacturacion.
     * 
     * @param value
     *     allowed object is
     *     {@link SiNoType }
     *     
     */
    public void setRealizadoProcesoSobreIntegridadHuellasRegFacturacion(SiNoType value) {
        this.realizadoProcesoSobreIntegridadHuellasRegFacturacion = value;
    }

    /**
     * Obtiene el valor de la propiedad numeroDeRegistrosFacturacionProcesadosSobreIntegridadHuellas.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNumeroDeRegistrosFacturacionProcesadosSobreIntegridadHuellas() {
        return numeroDeRegistrosFacturacionProcesadosSobreIntegridadHuellas;
    }

    /**
     * Define el valor de la propiedad numeroDeRegistrosFacturacionProcesadosSobreIntegridadHuellas.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNumeroDeRegistrosFacturacionProcesadosSobreIntegridadHuellas(String value) {
        this.numeroDeRegistrosFacturacionProcesadosSobreIntegridadHuellas = value;
    }

    /**
     * Obtiene el valor de la propiedad realizadoProcesoSobreIntegridadFirmasRegFacturacion.
     * 
     * @return
     *     possible object is
     *     {@link SiNoType }
     *     
     */
    public SiNoType getRealizadoProcesoSobreIntegridadFirmasRegFacturacion() {
        return realizadoProcesoSobreIntegridadFirmasRegFacturacion;
    }

    /**
     * Define el valor de la propiedad realizadoProcesoSobreIntegridadFirmasRegFacturacion.
     * 
     * @param value
     *     allowed object is
     *     {@link SiNoType }
     *     
     */
    public void setRealizadoProcesoSobreIntegridadFirmasRegFacturacion(SiNoType value) {
        this.realizadoProcesoSobreIntegridadFirmasRegFacturacion = value;
    }

    /**
     * Obtiene el valor de la propiedad numeroDeRegistrosFacturacionProcesadosSobreIntegridadFirmas.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNumeroDeRegistrosFacturacionProcesadosSobreIntegridadFirmas() {
        return numeroDeRegistrosFacturacionProcesadosSobreIntegridadFirmas;
    }

    /**
     * Define el valor de la propiedad numeroDeRegistrosFacturacionProcesadosSobreIntegridadFirmas.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNumeroDeRegistrosFacturacionProcesadosSobreIntegridadFirmas(String value) {
        this.numeroDeRegistrosFacturacionProcesadosSobreIntegridadFirmas = value;
    }

    /**
     * Obtiene el valor de la propiedad realizadoProcesoSobreTrazabilidadCadenaRegFacturacion.
     * 
     * @return
     *     possible object is
     *     {@link SiNoType }
     *     
     */
    public SiNoType getRealizadoProcesoSobreTrazabilidadCadenaRegFacturacion() {
        return realizadoProcesoSobreTrazabilidadCadenaRegFacturacion;
    }

    /**
     * Define el valor de la propiedad realizadoProcesoSobreTrazabilidadCadenaRegFacturacion.
     * 
     * @param value
     *     allowed object is
     *     {@link SiNoType }
     *     
     */
    public void setRealizadoProcesoSobreTrazabilidadCadenaRegFacturacion(SiNoType value) {
        this.realizadoProcesoSobreTrazabilidadCadenaRegFacturacion = value;
    }

    /**
     * Obtiene el valor de la propiedad numeroDeRegistrosFacturacionProcesadosSobreTrazabilidadCadena.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNumeroDeRegistrosFacturacionProcesadosSobreTrazabilidadCadena() {
        return numeroDeRegistrosFacturacionProcesadosSobreTrazabilidadCadena;
    }

    /**
     * Define el valor de la propiedad numeroDeRegistrosFacturacionProcesadosSobreTrazabilidadCadena.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNumeroDeRegistrosFacturacionProcesadosSobreTrazabilidadCadena(String value) {
        this.numeroDeRegistrosFacturacionProcesadosSobreTrazabilidadCadena = value;
    }

    /**
     * Obtiene el valor de la propiedad realizadoProcesoSobreTrazabilidadFechasRegFacturacion.
     * 
     * @return
     *     possible object is
     *     {@link SiNoType }
     *     
     */
    public SiNoType getRealizadoProcesoSobreTrazabilidadFechasRegFacturacion() {
        return realizadoProcesoSobreTrazabilidadFechasRegFacturacion;
    }

    /**
     * Define el valor de la propiedad realizadoProcesoSobreTrazabilidadFechasRegFacturacion.
     * 
     * @param value
     *     allowed object is
     *     {@link SiNoType }
     *     
     */
    public void setRealizadoProcesoSobreTrazabilidadFechasRegFacturacion(SiNoType value) {
        this.realizadoProcesoSobreTrazabilidadFechasRegFacturacion = value;
    }

    /**
     * Obtiene el valor de la propiedad numeroDeRegistrosFacturacionProcesadosSobreTrazabilidadFechas.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNumeroDeRegistrosFacturacionProcesadosSobreTrazabilidadFechas() {
        return numeroDeRegistrosFacturacionProcesadosSobreTrazabilidadFechas;
    }

    /**
     * Define el valor de la propiedad numeroDeRegistrosFacturacionProcesadosSobreTrazabilidadFechas.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNumeroDeRegistrosFacturacionProcesadosSobreTrazabilidadFechas(String value) {
        this.numeroDeRegistrosFacturacionProcesadosSobreTrazabilidadFechas = value;
    }

}

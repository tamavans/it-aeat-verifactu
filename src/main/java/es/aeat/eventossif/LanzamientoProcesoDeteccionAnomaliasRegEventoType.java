
package es.aeat.eventossif;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para LanzamientoProcesoDeteccionAnomaliasRegEventoType complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="LanzamientoProcesoDeteccionAnomaliasRegEventoType"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="RealizadoProcesoSobreIntegridadHuellasRegEvento" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}SiNoType"/&gt;
 *         &lt;element name="NumeroDeRegistrosEventoProcesadosSobreIntegridadHuellas" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}DigitosMax5Type" minOccurs="0"/&gt;
 *         &lt;element name="RealizadoProcesoSobreIntegridadFirmasRegEvento" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}SiNoType"/&gt;
 *         &lt;element name="NumeroDeRegistrosEventoProcesadosSobreIntegridadFirmas" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}DigitosMax5Type" minOccurs="0"/&gt;
 *         &lt;element name="RealizadoProcesoSobreTrazabilidadCadenaRegEvento" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}SiNoType"/&gt;
 *         &lt;element name="NumeroDeRegistrosEventoProcesadosSobreTrazabilidadCadena" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}DigitosMax5Type" minOccurs="0"/&gt;
 *         &lt;element name="RealizadoProcesoSobreTrazabilidadFechasRegEvento" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}SiNoType"/&gt;
 *         &lt;element name="NumeroDeRegistrosEventoProcesadosSobreTrazabilidadFechas" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}DigitosMax5Type" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "LanzamientoProcesoDeteccionAnomaliasRegEventoType", propOrder = {
    "realizadoProcesoSobreIntegridadHuellasRegEvento",
    "numeroDeRegistrosEventoProcesadosSobreIntegridadHuellas",
    "realizadoProcesoSobreIntegridadFirmasRegEvento",
    "numeroDeRegistrosEventoProcesadosSobreIntegridadFirmas",
    "realizadoProcesoSobreTrazabilidadCadenaRegEvento",
    "numeroDeRegistrosEventoProcesadosSobreTrazabilidadCadena",
    "realizadoProcesoSobreTrazabilidadFechasRegEvento",
    "numeroDeRegistrosEventoProcesadosSobreTrazabilidadFechas"
})
public class LanzamientoProcesoDeteccionAnomaliasRegEventoType {

    @XmlElement(name = "RealizadoProcesoSobreIntegridadHuellasRegEvento", required = true)
    @XmlSchemaType(name = "string")
    protected SiNoType realizadoProcesoSobreIntegridadHuellasRegEvento;
    @XmlElement(name = "NumeroDeRegistrosEventoProcesadosSobreIntegridadHuellas")
    protected String numeroDeRegistrosEventoProcesadosSobreIntegridadHuellas;
    @XmlElement(name = "RealizadoProcesoSobreIntegridadFirmasRegEvento", required = true)
    @XmlSchemaType(name = "string")
    protected SiNoType realizadoProcesoSobreIntegridadFirmasRegEvento;
    @XmlElement(name = "NumeroDeRegistrosEventoProcesadosSobreIntegridadFirmas")
    protected String numeroDeRegistrosEventoProcesadosSobreIntegridadFirmas;
    @XmlElement(name = "RealizadoProcesoSobreTrazabilidadCadenaRegEvento", required = true)
    @XmlSchemaType(name = "string")
    protected SiNoType realizadoProcesoSobreTrazabilidadCadenaRegEvento;
    @XmlElement(name = "NumeroDeRegistrosEventoProcesadosSobreTrazabilidadCadena")
    protected String numeroDeRegistrosEventoProcesadosSobreTrazabilidadCadena;
    @XmlElement(name = "RealizadoProcesoSobreTrazabilidadFechasRegEvento", required = true)
    @XmlSchemaType(name = "string")
    protected SiNoType realizadoProcesoSobreTrazabilidadFechasRegEvento;
    @XmlElement(name = "NumeroDeRegistrosEventoProcesadosSobreTrazabilidadFechas")
    protected String numeroDeRegistrosEventoProcesadosSobreTrazabilidadFechas;

    /**
     * Obtiene el valor de la propiedad realizadoProcesoSobreIntegridadHuellasRegEvento.
     * 
     * @return
     *     possible object is
     *     {@link SiNoType }
     *     
     */
    public SiNoType getRealizadoProcesoSobreIntegridadHuellasRegEvento() {
        return realizadoProcesoSobreIntegridadHuellasRegEvento;
    }

    /**
     * Define el valor de la propiedad realizadoProcesoSobreIntegridadHuellasRegEvento.
     * 
     * @param value
     *     allowed object is
     *     {@link SiNoType }
     *     
     */
    public void setRealizadoProcesoSobreIntegridadHuellasRegEvento(SiNoType value) {
        this.realizadoProcesoSobreIntegridadHuellasRegEvento = value;
    }

    /**
     * Obtiene el valor de la propiedad numeroDeRegistrosEventoProcesadosSobreIntegridadHuellas.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNumeroDeRegistrosEventoProcesadosSobreIntegridadHuellas() {
        return numeroDeRegistrosEventoProcesadosSobreIntegridadHuellas;
    }

    /**
     * Define el valor de la propiedad numeroDeRegistrosEventoProcesadosSobreIntegridadHuellas.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNumeroDeRegistrosEventoProcesadosSobreIntegridadHuellas(String value) {
        this.numeroDeRegistrosEventoProcesadosSobreIntegridadHuellas = value;
    }

    /**
     * Obtiene el valor de la propiedad realizadoProcesoSobreIntegridadFirmasRegEvento.
     * 
     * @return
     *     possible object is
     *     {@link SiNoType }
     *     
     */
    public SiNoType getRealizadoProcesoSobreIntegridadFirmasRegEvento() {
        return realizadoProcesoSobreIntegridadFirmasRegEvento;
    }

    /**
     * Define el valor de la propiedad realizadoProcesoSobreIntegridadFirmasRegEvento.
     * 
     * @param value
     *     allowed object is
     *     {@link SiNoType }
     *     
     */
    public void setRealizadoProcesoSobreIntegridadFirmasRegEvento(SiNoType value) {
        this.realizadoProcesoSobreIntegridadFirmasRegEvento = value;
    }

    /**
     * Obtiene el valor de la propiedad numeroDeRegistrosEventoProcesadosSobreIntegridadFirmas.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNumeroDeRegistrosEventoProcesadosSobreIntegridadFirmas() {
        return numeroDeRegistrosEventoProcesadosSobreIntegridadFirmas;
    }

    /**
     * Define el valor de la propiedad numeroDeRegistrosEventoProcesadosSobreIntegridadFirmas.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNumeroDeRegistrosEventoProcesadosSobreIntegridadFirmas(String value) {
        this.numeroDeRegistrosEventoProcesadosSobreIntegridadFirmas = value;
    }

    /**
     * Obtiene el valor de la propiedad realizadoProcesoSobreTrazabilidadCadenaRegEvento.
     * 
     * @return
     *     possible object is
     *     {@link SiNoType }
     *     
     */
    public SiNoType getRealizadoProcesoSobreTrazabilidadCadenaRegEvento() {
        return realizadoProcesoSobreTrazabilidadCadenaRegEvento;
    }

    /**
     * Define el valor de la propiedad realizadoProcesoSobreTrazabilidadCadenaRegEvento.
     * 
     * @param value
     *     allowed object is
     *     {@link SiNoType }
     *     
     */
    public void setRealizadoProcesoSobreTrazabilidadCadenaRegEvento(SiNoType value) {
        this.realizadoProcesoSobreTrazabilidadCadenaRegEvento = value;
    }

    /**
     * Obtiene el valor de la propiedad numeroDeRegistrosEventoProcesadosSobreTrazabilidadCadena.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNumeroDeRegistrosEventoProcesadosSobreTrazabilidadCadena() {
        return numeroDeRegistrosEventoProcesadosSobreTrazabilidadCadena;
    }

    /**
     * Define el valor de la propiedad numeroDeRegistrosEventoProcesadosSobreTrazabilidadCadena.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNumeroDeRegistrosEventoProcesadosSobreTrazabilidadCadena(String value) {
        this.numeroDeRegistrosEventoProcesadosSobreTrazabilidadCadena = value;
    }

    /**
     * Obtiene el valor de la propiedad realizadoProcesoSobreTrazabilidadFechasRegEvento.
     * 
     * @return
     *     possible object is
     *     {@link SiNoType }
     *     
     */
    public SiNoType getRealizadoProcesoSobreTrazabilidadFechasRegEvento() {
        return realizadoProcesoSobreTrazabilidadFechasRegEvento;
    }

    /**
     * Define el valor de la propiedad realizadoProcesoSobreTrazabilidadFechasRegEvento.
     * 
     * @param value
     *     allowed object is
     *     {@link SiNoType }
     *     
     */
    public void setRealizadoProcesoSobreTrazabilidadFechasRegEvento(SiNoType value) {
        this.realizadoProcesoSobreTrazabilidadFechasRegEvento = value;
    }

    /**
     * Obtiene el valor de la propiedad numeroDeRegistrosEventoProcesadosSobreTrazabilidadFechas.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNumeroDeRegistrosEventoProcesadosSobreTrazabilidadFechas() {
        return numeroDeRegistrosEventoProcesadosSobreTrazabilidadFechas;
    }

    /**
     * Define el valor de la propiedad numeroDeRegistrosEventoProcesadosSobreTrazabilidadFechas.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNumeroDeRegistrosEventoProcesadosSobreTrazabilidadFechas(String value) {
        this.numeroDeRegistrosEventoProcesadosSobreTrazabilidadFechas = value;
    }

}

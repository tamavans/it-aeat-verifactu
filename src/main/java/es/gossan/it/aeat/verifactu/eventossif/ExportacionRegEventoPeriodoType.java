
package es.gossan.it.aeat.verifactu.eventossif;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para ExportacionRegEventoPeriodoType complex type.</p>
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.</p>
 * 
 * <pre>{@code
 * <complexType name="ExportacionRegEventoPeriodoType">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="FechaHoraHusoInicioPeriodoExport" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="FechaHoraHusoFinPeriodoExport" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="RegistroEventoInicialPeriodo" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}RegEventoType"/>
 *         <element name="RegistroEventoFinalPeriodo" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}RegEventoType"/>
 *         <element name="NumeroDeRegEventoExportados" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}DigitosMax7Type"/>
 *         <element name="RegEventoExportadosDejanDeConservarse" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}SiNoType"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ExportacionRegEventoPeriodoType", propOrder = {
    "fechaHoraHusoInicioPeriodoExport",
    "fechaHoraHusoFinPeriodoExport",
    "registroEventoInicialPeriodo",
    "registroEventoFinalPeriodo",
    "numeroDeRegEventoExportados",
    "regEventoExportadosDejanDeConservarse"
})
public class ExportacionRegEventoPeriodoType {

    /**
     * Formato: YYYY-MM-DDThh:mm:ssTZD (ej: 2024-01-01T19:20:30+01:00) (ISO 8601)
     * 
     */
    @XmlElement(name = "FechaHoraHusoInicioPeriodoExport", required = true)
    protected String fechaHoraHusoInicioPeriodoExport;
    /**
     * Formato: YYYY-MM-DDThh:mm:ssTZD (ej: 2024-01-01T19:20:30+01:00) (ISO 8601)
     * 
     */
    @XmlElement(name = "FechaHoraHusoFinPeriodoExport", required = true)
    protected String fechaHoraHusoFinPeriodoExport;
    @XmlElement(name = "RegistroEventoInicialPeriodo", required = true)
    protected RegEventoType registroEventoInicialPeriodo;
    @XmlElement(name = "RegistroEventoFinalPeriodo", required = true)
    protected RegEventoType registroEventoFinalPeriodo;
    @XmlElement(name = "NumeroDeRegEventoExportados", required = true)
    protected String numeroDeRegEventoExportados;
    @XmlElement(name = "RegEventoExportadosDejanDeConservarse", required = true)
    @XmlSchemaType(name = "string")
    protected SiNoType regEventoExportadosDejanDeConservarse;

    /**
     * Formato: YYYY-MM-DDThh:mm:ssTZD (ej: 2024-01-01T19:20:30+01:00) (ISO 8601)
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFechaHoraHusoInicioPeriodoExport() {
        return fechaHoraHusoInicioPeriodoExport;
    }

    /**
     * Define el valor de la propiedad fechaHoraHusoInicioPeriodoExport.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     * @see #getFechaHoraHusoInicioPeriodoExport()
     */
    public void setFechaHoraHusoInicioPeriodoExport(String value) {
        this.fechaHoraHusoInicioPeriodoExport = value;
    }

    /**
     * Formato: YYYY-MM-DDThh:mm:ssTZD (ej: 2024-01-01T19:20:30+01:00) (ISO 8601)
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getFechaHoraHusoFinPeriodoExport() {
        return fechaHoraHusoFinPeriodoExport;
    }

    /**
     * Define el valor de la propiedad fechaHoraHusoFinPeriodoExport.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     * @see #getFechaHoraHusoFinPeriodoExport()
     */
    public void setFechaHoraHusoFinPeriodoExport(String value) {
        this.fechaHoraHusoFinPeriodoExport = value;
    }

    /**
     * Obtiene el valor de la propiedad registroEventoInicialPeriodo.
     * 
     * @return
     *     possible object is
     *     {@link RegEventoType }
     *     
     */
    public RegEventoType getRegistroEventoInicialPeriodo() {
        return registroEventoInicialPeriodo;
    }

    /**
     * Define el valor de la propiedad registroEventoInicialPeriodo.
     * 
     * @param value
     *     allowed object is
     *     {@link RegEventoType }
     *     
     */
    public void setRegistroEventoInicialPeriodo(RegEventoType value) {
        this.registroEventoInicialPeriodo = value;
    }

    /**
     * Obtiene el valor de la propiedad registroEventoFinalPeriodo.
     * 
     * @return
     *     possible object is
     *     {@link RegEventoType }
     *     
     */
    public RegEventoType getRegistroEventoFinalPeriodo() {
        return registroEventoFinalPeriodo;
    }

    /**
     * Define el valor de la propiedad registroEventoFinalPeriodo.
     * 
     * @param value
     *     allowed object is
     *     {@link RegEventoType }
     *     
     */
    public void setRegistroEventoFinalPeriodo(RegEventoType value) {
        this.registroEventoFinalPeriodo = value;
    }

    /**
     * Obtiene el valor de la propiedad numeroDeRegEventoExportados.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNumeroDeRegEventoExportados() {
        return numeroDeRegEventoExportados;
    }

    /**
     * Define el valor de la propiedad numeroDeRegEventoExportados.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNumeroDeRegEventoExportados(String value) {
        this.numeroDeRegEventoExportados = value;
    }

    /**
     * Obtiene el valor de la propiedad regEventoExportadosDejanDeConservarse.
     * 
     * @return
     *     possible object is
     *     {@link SiNoType }
     *     
     */
    public SiNoType getRegEventoExportadosDejanDeConservarse() {
        return regEventoExportadosDejanDeConservarse;
    }

    /**
     * Define el valor de la propiedad regEventoExportadosDejanDeConservarse.
     * 
     * @param value
     *     allowed object is
     *     {@link SiNoType }
     *     
     */
    public void setRegEventoExportadosDejanDeConservarse(SiNoType value) {
        this.regEventoExportadosDejanDeConservarse = value;
    }

}

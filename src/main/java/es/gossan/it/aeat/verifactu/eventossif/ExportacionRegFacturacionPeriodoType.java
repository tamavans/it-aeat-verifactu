
package es.gossan.it.aeat.verifactu.eventossif;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para ExportacionRegFacturacionPeriodoType complex type.</p>
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.</p>
 * 
 * <pre>{@code
 * <complexType name="ExportacionRegFacturacionPeriodoType">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="FechaHoraHusoInicioPeriodoExport" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="FechaHoraHusoFinPeriodoExport" type="{http://www.w3.org/2001/XMLSchema}string"/>
 *         <element name="RegistroFacturacionInicialPeriodo" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}IDFacturaExpedidaHuellaType"/>
 *         <element name="RegistroFacturacionFinalPeriodo" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}IDFacturaExpedidaHuellaType"/>
 *         <element name="NumeroDeRegistrosFacturacionAltaExportados" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}DigitosMax9Type"/>
 *         <element name="SumaCuotaTotalAlta" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}ImporteSgn12.2Type"/>
 *         <element name="SumaImporteTotalAlta" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}ImporteSgn12.2Type"/>
 *         <element name="NumeroDeRegistrosFacturacionAnulacionExportados" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}DigitosMax9Type"/>
 *         <element name="RegistrosFacturacionExportadosDejanDeConservarse" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/EventosSIF.xsd}SiNoType"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "ExportacionRegFacturacionPeriodoType", propOrder = {
    "fechaHoraHusoInicioPeriodoExport",
    "fechaHoraHusoFinPeriodoExport",
    "registroFacturacionInicialPeriodo",
    "registroFacturacionFinalPeriodo",
    "numeroDeRegistrosFacturacionAltaExportados",
    "sumaCuotaTotalAlta",
    "sumaImporteTotalAlta",
    "numeroDeRegistrosFacturacionAnulacionExportados",
    "registrosFacturacionExportadosDejanDeConservarse"
})
public class ExportacionRegFacturacionPeriodoType {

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
    @XmlElement(name = "RegistroFacturacionInicialPeriodo", required = true)
    protected IDFacturaExpedidaHuellaType registroFacturacionInicialPeriodo;
    @XmlElement(name = "RegistroFacturacionFinalPeriodo", required = true)
    protected IDFacturaExpedidaHuellaType registroFacturacionFinalPeriodo;
    @XmlElement(name = "NumeroDeRegistrosFacturacionAltaExportados", required = true)
    protected String numeroDeRegistrosFacturacionAltaExportados;
    @XmlElement(name = "SumaCuotaTotalAlta", required = true)
    protected String sumaCuotaTotalAlta;
    @XmlElement(name = "SumaImporteTotalAlta", required = true)
    protected String sumaImporteTotalAlta;
    @XmlElement(name = "NumeroDeRegistrosFacturacionAnulacionExportados", required = true)
    protected String numeroDeRegistrosFacturacionAnulacionExportados;
    @XmlElement(name = "RegistrosFacturacionExportadosDejanDeConservarse", required = true)
    @XmlSchemaType(name = "string")
    protected SiNoType registrosFacturacionExportadosDejanDeConservarse;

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
     * Obtiene el valor de la propiedad numeroDeRegistrosFacturacionAltaExportados.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNumeroDeRegistrosFacturacionAltaExportados() {
        return numeroDeRegistrosFacturacionAltaExportados;
    }

    /**
     * Define el valor de la propiedad numeroDeRegistrosFacturacionAltaExportados.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNumeroDeRegistrosFacturacionAltaExportados(String value) {
        this.numeroDeRegistrosFacturacionAltaExportados = value;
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
     * Obtiene el valor de la propiedad numeroDeRegistrosFacturacionAnulacionExportados.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getNumeroDeRegistrosFacturacionAnulacionExportados() {
        return numeroDeRegistrosFacturacionAnulacionExportados;
    }

    /**
     * Define el valor de la propiedad numeroDeRegistrosFacturacionAnulacionExportados.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     */
    public void setNumeroDeRegistrosFacturacionAnulacionExportados(String value) {
        this.numeroDeRegistrosFacturacionAnulacionExportados = value;
    }

    /**
     * Obtiene el valor de la propiedad registrosFacturacionExportadosDejanDeConservarse.
     * 
     * @return
     *     possible object is
     *     {@link SiNoType }
     *     
     */
    public SiNoType getRegistrosFacturacionExportadosDejanDeConservarse() {
        return registrosFacturacionExportadosDejanDeConservarse;
    }

    /**
     * Define el valor de la propiedad registrosFacturacionExportadosDejanDeConservarse.
     * 
     * @param value
     *     allowed object is
     *     {@link SiNoType }
     *     
     */
    public void setRegistrosFacturacionExportadosDejanDeConservarse(SiNoType value) {
        this.registrosFacturacionExportadosDejanDeConservarse = value;
    }

}


package es.gossan.it.aeat.verifactu.consultalr;

import es.gossan.it.aeat.verifactu.suministroinformacion.MostrarNombreRazonEmisorType;
import es.gossan.it.aeat.verifactu.suministroinformacion.MostrarSistemaInformaticoType;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para DatosAdicionalesRespuestaType complex type.</p>
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.</p>
 * 
 * <pre>{@code
 * <complexType name="DatosAdicionalesRespuestaType">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="MostrarNombreRazonEmisor" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/SuministroInformacion.xsd}MostrarNombreRazonEmisorType" minOccurs="0"/>
 *         <element name="MostrarSistemaInformatico" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/SuministroInformacion.xsd}MostrarSistemaInformaticoType" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DatosAdicionalesRespuestaType", propOrder = {
    "mostrarNombreRazonEmisor",
    "mostrarSistemaInformatico"
})
public class DatosAdicionalesRespuestaType {

    /**
     * Indicador que especifica si se quiere obtener en la respuesta el campo NombreRazonEmisor en la información del registro se facturacion. Si el Valor es S aumenta el tiempo de respuesta en la cosulta por detinatario
     * 
     */
    @XmlElement(name = "MostrarNombreRazonEmisor")
    @XmlSchemaType(name = "string")
    protected MostrarNombreRazonEmisorType mostrarNombreRazonEmisor;
    /**
     * Indicador que especifica si se quiere obtener en la respuesta el bloque SistemaInformatico en la información del registro se facturacion. Si el Valor es S aumenta el tiempo de respuesta en la cosulta. Si se consulta por Destinatario el valor del campo MostrarSistemaInformatico debe ser 'N' o no estar cumplimentado
     * 
     */
    @XmlElement(name = "MostrarSistemaInformatico")
    @XmlSchemaType(name = "string")
    protected MostrarSistemaInformaticoType mostrarSistemaInformatico;

    /**
     * Indicador que especifica si se quiere obtener en la respuesta el campo NombreRazonEmisor en la información del registro se facturacion. Si el Valor es S aumenta el tiempo de respuesta en la cosulta por detinatario
     * 
     * @return
     *     possible object is
     *     {@link MostrarNombreRazonEmisorType }
     *     
     */
    public MostrarNombreRazonEmisorType getMostrarNombreRazonEmisor() {
        return mostrarNombreRazonEmisor;
    }

    /**
     * Define el valor de la propiedad mostrarNombreRazonEmisor.
     * 
     * @param value
     *     allowed object is
     *     {@link MostrarNombreRazonEmisorType }
     *     
     * @see #getMostrarNombreRazonEmisor()
     */
    public void setMostrarNombreRazonEmisor(MostrarNombreRazonEmisorType value) {
        this.mostrarNombreRazonEmisor = value;
    }

    /**
     * Indicador que especifica si se quiere obtener en la respuesta el bloque SistemaInformatico en la información del registro se facturacion. Si el Valor es S aumenta el tiempo de respuesta en la cosulta. Si se consulta por Destinatario el valor del campo MostrarSistemaInformatico debe ser 'N' o no estar cumplimentado
     * 
     * @return
     *     possible object is
     *     {@link MostrarSistemaInformaticoType }
     *     
     */
    public MostrarSistemaInformaticoType getMostrarSistemaInformatico() {
        return mostrarSistemaInformatico;
    }

    /**
     * Define el valor de la propiedad mostrarSistemaInformatico.
     * 
     * @param value
     *     allowed object is
     *     {@link MostrarSistemaInformaticoType }
     *     
     * @see #getMostrarSistemaInformatico()
     */
    public void setMostrarSistemaInformatico(MostrarSistemaInformaticoType value) {
        this.mostrarSistemaInformatico = value;
    }

}


package es.aeat.consultalr;

import es.aeat.suministroinformacion.MostrarNombreRazonEmisorType;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para DatosAdicionalesRespuestaType complex type.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * 
 * <pre>
 * &lt;complexType name="DatosAdicionalesRespuestaType"&gt;
 *   &lt;complexContent&gt;
 *     &lt;restriction base="{http://www.w3.org/2001/XMLSchema}anyType"&gt;
 *       &lt;sequence&gt;
 *         &lt;element name="MostrarNombreRazonEmisor" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/SuministroInformacion.xsd}MostrarNombreRazonEmisorType" minOccurs="0"/&gt;
 *       &lt;/sequence&gt;
 *     &lt;/restriction&gt;
 *   &lt;/complexContent&gt;
 * &lt;/complexType&gt;
 * </pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "DatosAdicionalesRespuestaType", propOrder = {
    "mostrarNombreRazonEmisor"
})
public class DatosAdicionalesRespuestaType {

    @XmlElement(name = "MostrarNombreRazonEmisor")
    @XmlSchemaType(name = "string")
    protected MostrarNombreRazonEmisorType mostrarNombreRazonEmisor;

    /**
     * Obtiene el valor de la propiedad mostrarNombreRazonEmisor.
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
     */
    public void setMostrarNombreRazonEmisor(MostrarNombreRazonEmisorType value) {
        this.mostrarNombreRazonEmisor = value;
    }

}

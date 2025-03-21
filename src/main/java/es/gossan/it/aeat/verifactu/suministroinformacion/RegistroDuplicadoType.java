
package es.gossan.it.aeat.verifactu.suministroinformacion;

import java.math.BigInteger;
import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlSchemaType;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para RegistroDuplicadoType complex type.</p>
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.</p>
 * 
 * <pre>{@code
 * <complexType name="RegistroDuplicadoType">
 *   <complexContent>
 *     <restriction base="{http://www.w3.org/2001/XMLSchema}anyType">
 *       <sequence>
 *         <element name="IdPeticionRegistroDuplicado" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/SuministroInformacion.xsd}TextMax20Type"/>
 *         <element name="EstadoRegistroDuplicado" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/SuministroInformacion.xsd}EstadoRegistroSFType"/>
 *         <element name="CodigoErrorRegistro" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/SuministroInformacion.xsd}ErrorDetalleType" minOccurs="0"/>
 *         <element name="DescripcionErrorRegistro" type="{https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/SuministroInformacion.xsd}TextMax500Type" minOccurs="0"/>
 *       </sequence>
 *     </restriction>
 *   </complexContent>
 * </complexType>
 * }</pre>
 * 
 * 
 */
@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "RegistroDuplicadoType", propOrder = {
    "idPeticionRegistroDuplicado",
    "estadoRegistroDuplicado",
    "codigoErrorRegistro",
    "descripcionErrorRegistro"
})
public class RegistroDuplicadoType {

    /**
     * IdPeticion asociado a la factura registrada previamente en el sistema. Solo se suministra si la factura enviada es rechazada por estar duplicada
     * 
     */
    @XmlElement(name = "IdPeticionRegistroDuplicado", required = true)
    protected String idPeticionRegistroDuplicado;
    /**
     * Estado del registro duplicado almacenado en el sistema. Los estados posibles son: Correcta, AceptadaConErrores y Anulada. Solo se suministra si la factura enviada es rechazada por estar duplicada
     * 
     */
    @XmlElement(name = "EstadoRegistroDuplicado", required = true)
    @XmlSchemaType(name = "string")
    protected EstadoRegistroSFType estadoRegistroDuplicado;
    /**
     * Código del error de registro duplicado almacenado en el sistema, en su caso.
     * 
     */
    @XmlElement(name = "CodigoErrorRegistro")
    protected BigInteger codigoErrorRegistro;
    /**
     * Descripción detallada del error de registro duplicado almacenado en el sistema, en su caso.
     * 
     */
    @XmlElement(name = "DescripcionErrorRegistro")
    protected String descripcionErrorRegistro;

    /**
     * IdPeticion asociado a la factura registrada previamente en el sistema. Solo se suministra si la factura enviada es rechazada por estar duplicada
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getIdPeticionRegistroDuplicado() {
        return idPeticionRegistroDuplicado;
    }

    /**
     * Define el valor de la propiedad idPeticionRegistroDuplicado.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     * @see #getIdPeticionRegistroDuplicado()
     */
    public void setIdPeticionRegistroDuplicado(String value) {
        this.idPeticionRegistroDuplicado = value;
    }

    /**
     * Estado del registro duplicado almacenado en el sistema. Los estados posibles son: Correcta, AceptadaConErrores y Anulada. Solo se suministra si la factura enviada es rechazada por estar duplicada
     * 
     * @return
     *     possible object is
     *     {@link EstadoRegistroSFType }
     *     
     */
    public EstadoRegistroSFType getEstadoRegistroDuplicado() {
        return estadoRegistroDuplicado;
    }

    /**
     * Define el valor de la propiedad estadoRegistroDuplicado.
     * 
     * @param value
     *     allowed object is
     *     {@link EstadoRegistroSFType }
     *     
     * @see #getEstadoRegistroDuplicado()
     */
    public void setEstadoRegistroDuplicado(EstadoRegistroSFType value) {
        this.estadoRegistroDuplicado = value;
    }

    /**
     * Código del error de registro duplicado almacenado en el sistema, en su caso.
     * 
     * @return
     *     possible object is
     *     {@link BigInteger }
     *     
     */
    public BigInteger getCodigoErrorRegistro() {
        return codigoErrorRegistro;
    }

    /**
     * Define el valor de la propiedad codigoErrorRegistro.
     * 
     * @param value
     *     allowed object is
     *     {@link BigInteger }
     *     
     * @see #getCodigoErrorRegistro()
     */
    public void setCodigoErrorRegistro(BigInteger value) {
        this.codigoErrorRegistro = value;
    }

    /**
     * Descripción detallada del error de registro duplicado almacenado en el sistema, en su caso.
     * 
     * @return
     *     possible object is
     *     {@link String }
     *     
     */
    public String getDescripcionErrorRegistro() {
        return descripcionErrorRegistro;
    }

    /**
     * Define el valor de la propiedad descripcionErrorRegistro.
     * 
     * @param value
     *     allowed object is
     *     {@link String }
     *     
     * @see #getDescripcionErrorRegistro()
     */
    public void setDescripcionErrorRegistro(String value) {
        this.descripcionErrorRegistro = value;
    }

}

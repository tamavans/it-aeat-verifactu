
package es.gossan.it.aeat.verifactu.suministroinformacion;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * 
 * 
 * <p>Clase Java para PrimerRegistroCadenaType.</p>
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.</p>
 * <pre>{@code
 * <simpleType name="PrimerRegistroCadenaType">
 *   <restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     <enumeration value="S"/>
 *   </restriction>
 * </simpleType>
 * }</pre>
 * 
 */
@XmlType(name = "PrimerRegistroCadenaType")
@XmlEnum
public enum PrimerRegistroCadenaType {

    S;

    public String value() {
        return name();
    }

    public static PrimerRegistroCadenaType fromValue(String v) {
        return valueOf(v);
    }

}

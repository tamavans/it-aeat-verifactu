
package es.aeat.suministroinformacion;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para PrimerRegistroCadenaType.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * <pre>
 * &lt;simpleType name="PrimerRegistroCadenaType"&gt;
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&gt;
 *     &lt;enumeration value="S"/&gt;
 *   &lt;/restriction&gt;
 * &lt;/simpleType&gt;
 * </pre>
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

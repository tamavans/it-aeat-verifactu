
package es.aeat.suministroinformacion;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * <p>Clase Java para CompletaSinDestinatarioType.
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.
 * <pre>
 * &lt;simpleType name="CompletaSinDestinatarioType"&gt;
 *   &lt;restriction base="{http://www.w3.org/2001/XMLSchema}string"&gt;
 *     &lt;enumeration value="S"/&gt;
 *     &lt;enumeration value="N"/&gt;
 *   &lt;/restriction&gt;
 * &lt;/simpleType&gt;
 * </pre>
 * 
 */
@XmlType(name = "CompletaSinDestinatarioType")
@XmlEnum
public enum CompletaSinDestinatarioType {

    S,
    N;

    public String value() {
        return name();
    }

    public static CompletaSinDestinatarioType fromValue(String v) {
        return valueOf(v);
    }

}

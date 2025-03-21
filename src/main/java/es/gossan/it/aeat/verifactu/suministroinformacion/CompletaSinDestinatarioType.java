
package es.gossan.it.aeat.verifactu.suministroinformacion;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * 
 * 
 * <p>Clase Java para CompletaSinDestinatarioType.</p>
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.</p>
 * <pre>{@code
 * <simpleType name="CompletaSinDestinatarioType">
 *   <restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     <enumeration value="S"/>
 *     <enumeration value="N"/>
 *   </restriction>
 * </simpleType>
 * }</pre>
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

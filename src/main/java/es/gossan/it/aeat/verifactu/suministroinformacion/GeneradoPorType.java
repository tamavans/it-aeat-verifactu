
package es.gossan.it.aeat.verifactu.suministroinformacion;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * 
 * 
 * <p>Clase Java para GeneradoPorType.</p>
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.</p>
 * <pre>{@code
 * <simpleType name="GeneradoPorType">
 *   <restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     <enumeration value="E"/>
 *     <enumeration value="D"/>
 *     <enumeration value="T"/>
 *   </restriction>
 * </simpleType>
 * }</pre>
 * 
 */
@XmlType(name = "GeneradoPorType")
@XmlEnum
public enum GeneradoPorType {


    /**
     * Expedidor (obligado a Expedir la factura anulada).
     * 
     */
    E,

    /**
     * Destinatario
     * 
     */
    D,

    /**
     * Tercero
     * 
     */
    T;

    public String value() {
        return name();
    }

    public static GeneradoPorType fromValue(String v) {
        return valueOf(v);
    }

}

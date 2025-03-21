
package es.gossan.it.aeat.verifactu.suministroinformacion;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * 
 * 
 * <p>Clase Java para TercerosODestinatarioType.</p>
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.</p>
 * <pre>{@code
 * <simpleType name="TercerosODestinatarioType">
 *   <restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     <enumeration value="D"/>
 *     <enumeration value="T"/>
 *   </restriction>
 * </simpleType>
 * }</pre>
 * 
 */
@XmlType(name = "TercerosODestinatarioType")
@XmlEnum
public enum TercerosODestinatarioType {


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

    public static TercerosODestinatarioType fromValue(String v) {
        return valueOf(v);
    }

}


package es.gossan.it.aeat.verifactu.suministroinformacion;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * 
 * 
 * <p>Clase Java para MostrarSistemaInformaticoType.</p>
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.</p>
 * <pre>{@code
 * <simpleType name="MostrarSistemaInformaticoType">
 *   <restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     <enumeration value="S"/>
 *     <enumeration value="N"/>
 *   </restriction>
 * </simpleType>
 * }</pre>
 * 
 */
@XmlType(name = "MostrarSistemaInformaticoType")
@XmlEnum
public enum MostrarSistemaInformaticoType {

    S,
    N;

    public String value() {
        return name();
    }

    public static MostrarSistemaInformaticoType fromValue(String v) {
        return valueOf(v);
    }

}

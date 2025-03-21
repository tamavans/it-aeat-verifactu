
package es.gossan.it.aeat.verifactu.respuestaconsultalr;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * 
 * 
 * <p>Clase Java para IndicadorPaginacionType.</p>
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.</p>
 * <pre>{@code
 * <simpleType name="IndicadorPaginacionType">
 *   <restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     <enumeration value="S"/>
 *     <enumeration value="N"/>
 *   </restriction>
 * </simpleType>
 * }</pre>
 * 
 */
@XmlType(name = "IndicadorPaginacionType")
@XmlEnum
public enum IndicadorPaginacionType {

    S,
    N;

    public String value() {
        return name();
    }

    public static IndicadorPaginacionType fromValue(String v) {
        return valueOf(v);
    }

}

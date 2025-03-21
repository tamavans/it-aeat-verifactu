
package es.gossan.it.aeat.verifactu.suministroinformacion;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * 
 * 
 * <p>Clase Java para ClaveTipoRectificativaType.</p>
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.</p>
 * <pre>{@code
 * <simpleType name="ClaveTipoRectificativaType">
 *   <restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     <enumeration value="S"/>
 *     <enumeration value="I"/>
 *   </restriction>
 * </simpleType>
 * }</pre>
 * 
 */
@XmlType(name = "ClaveTipoRectificativaType")
@XmlEnum
public enum ClaveTipoRectificativaType {


    /**
     * SUSTITUTIVA
     * 
     */
    S,

    /**
     * INCREMENTAL
     * 
     */
    I;

    public String value() {
        return name();
    }

    public static ClaveTipoRectificativaType fromValue(String v) {
        return valueOf(v);
    }

}

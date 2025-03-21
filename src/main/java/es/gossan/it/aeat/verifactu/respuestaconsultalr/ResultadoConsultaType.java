
package es.gossan.it.aeat.verifactu.respuestaconsultalr;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * 
 * 
 * <p>Clase Java para ResultadoConsultaType.</p>
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.</p>
 * <pre>{@code
 * <simpleType name="ResultadoConsultaType">
 *   <restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     <enumeration value="ConDatos"/>
 *     <enumeration value="SinDatos"/>
 *   </restriction>
 * </simpleType>
 * }</pre>
 * 
 */
@XmlType(name = "ResultadoConsultaType")
@XmlEnum
public enum ResultadoConsultaType {

    @XmlEnumValue("ConDatos")
    CON_DATOS("ConDatos"),
    @XmlEnumValue("SinDatos")
    SIN_DATOS("SinDatos");
    private final String value;

    ResultadoConsultaType(String v) {
        value = v;
    }

    /**
     * Gets the value associated to the enum constant.
     * 
     * @return
     *     The value linked to the enum.
     */
    public String value() {
        return value;
    }

    /**
     * Gets the enum associated to the value passed as parameter.
     * 
     * @param v
     *     The value to get the enum from.
     * @return
     *     The enum which corresponds to the value, if it exists.
     * @throws IllegalArgumentException
     *     If no value matches in the enum declaration.
     */
    public static ResultadoConsultaType fromValue(String v) {
        for (ResultadoConsultaType c: ResultadoConsultaType.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}

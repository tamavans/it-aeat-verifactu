
package es.gossan.it.aeat.verifactu.suministroinformacion;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * 
 * 
 * <p>Clase Java para OperacionExentaType.</p>
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.</p>
 * <pre>{@code
 * <simpleType name="OperacionExentaType">
 *   <restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     <enumeration value="E1"/>
 *     <enumeration value="E2"/>
 *     <enumeration value="E3"/>
 *     <enumeration value="E4"/>
 *     <enumeration value="E5"/>
 *     <enumeration value="E6"/>
 *   </restriction>
 * </simpleType>
 * }</pre>
 * 
 */
@XmlType(name = "OperacionExentaType")
@XmlEnum
public enum OperacionExentaType {


    /**
     * EXENTA por Art. 20
     * 
     */
    @XmlEnumValue("E1")
    E_1("E1"),

    /**
     * EXENTA por Art. 21
     * 
     */
    @XmlEnumValue("E2")
    E_2("E2"),

    /**
     * EXENTA por Art. 22
     * 
     */
    @XmlEnumValue("E3")
    E_3("E3"),

    /**
     * EXENTA por Art. 24
     * 
     */
    @XmlEnumValue("E4")
    E_4("E4"),

    /**
     * EXENTA por Art. 25
     * 
     */
    @XmlEnumValue("E5")
    E_5("E5"),

    /**
     * EXENTA otros
     * 
     */
    @XmlEnumValue("E6")
    E_6("E6");
    private final String value;

    OperacionExentaType(String v) {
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
    public static OperacionExentaType fromValue(String v) {
        for (OperacionExentaType c: OperacionExentaType.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}

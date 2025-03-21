
package es.gossan.it.aeat.verifactu.suministroinformacion;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlEnumValue;
import jakarta.xml.bind.annotation.XmlType;


/**
 * 
 * 
 * <p>Clase Java para CalificacionOperacionType.</p>
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.</p>
 * <pre>{@code
 * <simpleType name="CalificacionOperacionType">
 *   <restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     <enumeration value="S1"/>
 *     <enumeration value="S2"/>
 *     <enumeration value="N1"/>
 *     <enumeration value="N2"/>
 *   </restriction>
 * </simpleType>
 * }</pre>
 * 
 */
@XmlType(name = "CalificacionOperacionType")
@XmlEnum
public enum CalificacionOperacionType {


    /**
     * OPERACIÓN SUJETA Y NO EXENTA - SIN INVERSIÓN DEL SUJETO PASIVO.
     * 
     */
    @XmlEnumValue("S1")
    S_1("S1"),

    /**
     * OPERACIÓN SUJETA Y NO EXENTA - CON INVERSIÓN DEL SUJETO PASIVO
     * 
     */
    @XmlEnumValue("S2")
    S_2("S2"),

    /**
     * OPERACIÓN NO SUJETA ARTÍCULO 7, 14, OTROS.
     * 
     */
    @XmlEnumValue("N1")
    N_1("N1"),

    /**
     * OPERACIÓN NO SUJETA POR REGLAS DE LOCALIZACIÓN
     * 
     */
    @XmlEnumValue("N2")
    N_2("N2");
    private final String value;

    CalificacionOperacionType(String v) {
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
    public static CalificacionOperacionType fromValue(String v) {
        for (CalificacionOperacionType c: CalificacionOperacionType.values()) {
            if (c.value.equals(v)) {
                return c;
            }
        }
        throw new IllegalArgumentException(v);
    }

}

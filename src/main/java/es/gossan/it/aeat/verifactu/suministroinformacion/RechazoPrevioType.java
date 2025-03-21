
package es.gossan.it.aeat.verifactu.suministroinformacion;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * 
 * 
 * <p>Clase Java para RechazoPrevioType.</p>
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.</p>
 * <pre>{@code
 * <simpleType name="RechazoPrevioType">
 *   <restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     <enumeration value="N"/>
 *     <enumeration value="S"/>
 *     <enumeration value="X"/>
 *   </restriction>
 * </simpleType>
 * }</pre>
 * 
 */
@XmlType(name = "RechazoPrevioType")
@XmlEnum
public enum RechazoPrevioType {


    /**
     * No ha habido rechazo previo por la AEAT.
     * 
     */
    N,

    /**
     * Ha habido rechazo previo por la AEAT.
     * 
     */
    S,

    /**
     * Independientemente de si ha habido o no algún rechazo previo por la AEAT, el registro de facturación no existe en la AEAT (registro existente en ese SIF o en algún SIF del obligado tributario y que no se remitió a la AEAT, por ejemplo, al acogerse a Veri*factu desde no Veri*factu). No deberían existir operaciones de alta (N,X), por lo que no se admiten.
     * 
     */
    X;

    public String value() {
        return name();
    }

    public static RechazoPrevioType fromValue(String v) {
        return valueOf(v);
    }

}

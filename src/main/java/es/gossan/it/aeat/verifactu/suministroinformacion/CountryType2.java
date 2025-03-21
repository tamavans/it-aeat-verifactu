
package es.gossan.it.aeat.verifactu.suministroinformacion;

import jakarta.xml.bind.annotation.XmlEnum;
import jakarta.xml.bind.annotation.XmlType;


/**
 * 
 * 
 * <p>Clase Java para CountryType2.</p>
 * 
 * <p>El siguiente fragmento de esquema especifica el contenido que se espera que haya en esta clase.</p>
 * <pre>{@code
 * <simpleType name="CountryType2">
 *   <restriction base="{http://www.w3.org/2001/XMLSchema}string">
 *     <enumeration value="AF"/>
 *     <enumeration value="AL"/>
 *     <enumeration value="DE"/>
 *     <enumeration value="AD"/>
 *     <enumeration value="AO"/>
 *     <enumeration value="AI"/>
 *     <enumeration value="AQ"/>
 *     <enumeration value="AG"/>
 *     <enumeration value="SA"/>
 *     <enumeration value="DZ"/>
 *     <enumeration value="AR"/>
 *     <enumeration value="AM"/>
 *     <enumeration value="AW"/>
 *     <enumeration value="AU"/>
 *     <enumeration value="AT"/>
 *     <enumeration value="AZ"/>
 *     <enumeration value="BS"/>
 *     <enumeration value="BH"/>
 *     <enumeration value="BD"/>
 *     <enumeration value="BB"/>
 *     <enumeration value="BE"/>
 *     <enumeration value="BZ"/>
 *     <enumeration value="BJ"/>
 *     <enumeration value="BM"/>
 *     <enumeration value="BY"/>
 *     <enumeration value="BO"/>
 *     <enumeration value="BA"/>
 *     <enumeration value="BW"/>
 *     <enumeration value="BV"/>
 *     <enumeration value="BR"/>
 *     <enumeration value="BN"/>
 *     <enumeration value="BG"/>
 *     <enumeration value="BF"/>
 *     <enumeration value="BI"/>
 *     <enumeration value="BT"/>
 *     <enumeration value="CV"/>
 *     <enumeration value="KY"/>
 *     <enumeration value="KH"/>
 *     <enumeration value="CM"/>
 *     <enumeration value="CA"/>
 *     <enumeration value="CF"/>
 *     <enumeration value="CC"/>
 *     <enumeration value="CO"/>
 *     <enumeration value="KM"/>
 *     <enumeration value="CG"/>
 *     <enumeration value="CD"/>
 *     <enumeration value="CK"/>
 *     <enumeration value="KP"/>
 *     <enumeration value="KR"/>
 *     <enumeration value="CI"/>
 *     <enumeration value="CR"/>
 *     <enumeration value="HR"/>
 *     <enumeration value="CU"/>
 *     <enumeration value="TD"/>
 *     <enumeration value="CZ"/>
 *     <enumeration value="CL"/>
 *     <enumeration value="CN"/>
 *     <enumeration value="CY"/>
 *     <enumeration value="CW"/>
 *     <enumeration value="DK"/>
 *     <enumeration value="DM"/>
 *     <enumeration value="DO"/>
 *     <enumeration value="EC"/>
 *     <enumeration value="EG"/>
 *     <enumeration value="AE"/>
 *     <enumeration value="ER"/>
 *     <enumeration value="SK"/>
 *     <enumeration value="SI"/>
 *     <enumeration value="ES"/>
 *     <enumeration value="US"/>
 *     <enumeration value="EE"/>
 *     <enumeration value="ET"/>
 *     <enumeration value="FO"/>
 *     <enumeration value="PH"/>
 *     <enumeration value="FI"/>
 *     <enumeration value="FJ"/>
 *     <enumeration value="FR"/>
 *     <enumeration value="GA"/>
 *     <enumeration value="GM"/>
 *     <enumeration value="GE"/>
 *     <enumeration value="GS"/>
 *     <enumeration value="GH"/>
 *     <enumeration value="GI"/>
 *     <enumeration value="GD"/>
 *     <enumeration value="GR"/>
 *     <enumeration value="GL"/>
 *     <enumeration value="GU"/>
 *     <enumeration value="GT"/>
 *     <enumeration value="GG"/>
 *     <enumeration value="GN"/>
 *     <enumeration value="GQ"/>
 *     <enumeration value="GW"/>
 *     <enumeration value="GY"/>
 *     <enumeration value="HT"/>
 *     <enumeration value="HM"/>
 *     <enumeration value="HN"/>
 *     <enumeration value="HK"/>
 *     <enumeration value="HU"/>
 *     <enumeration value="IN"/>
 *     <enumeration value="ID"/>
 *     <enumeration value="IR"/>
 *     <enumeration value="IQ"/>
 *     <enumeration value="IE"/>
 *     <enumeration value="IM"/>
 *     <enumeration value="IS"/>
 *     <enumeration value="IL"/>
 *     <enumeration value="IT"/>
 *     <enumeration value="JM"/>
 *     <enumeration value="JP"/>
 *     <enumeration value="JE"/>
 *     <enumeration value="JO"/>
 *     <enumeration value="KZ"/>
 *     <enumeration value="KE"/>
 *     <enumeration value="KG"/>
 *     <enumeration value="KI"/>
 *     <enumeration value="KW"/>
 *     <enumeration value="LA"/>
 *     <enumeration value="LS"/>
 *     <enumeration value="LV"/>
 *     <enumeration value="LB"/>
 *     <enumeration value="LR"/>
 *     <enumeration value="LY"/>
 *     <enumeration value="LI"/>
 *     <enumeration value="LT"/>
 *     <enumeration value="LU"/>
 *     <enumeration value="XG"/>
 *     <enumeration value="MO"/>
 *     <enumeration value="MK"/>
 *     <enumeration value="MG"/>
 *     <enumeration value="MY"/>
 *     <enumeration value="MW"/>
 *     <enumeration value="MV"/>
 *     <enumeration value="ML"/>
 *     <enumeration value="MT"/>
 *     <enumeration value="FK"/>
 *     <enumeration value="MP"/>
 *     <enumeration value="MA"/>
 *     <enumeration value="MH"/>
 *     <enumeration value="MU"/>
 *     <enumeration value="MR"/>
 *     <enumeration value="YT"/>
 *     <enumeration value="UM"/>
 *     <enumeration value="MX"/>
 *     <enumeration value="FM"/>
 *     <enumeration value="MD"/>
 *     <enumeration value="MC"/>
 *     <enumeration value="MN"/>
 *     <enumeration value="ME"/>
 *     <enumeration value="MS"/>
 *     <enumeration value="MZ"/>
 *     <enumeration value="MM"/>
 *     <enumeration value="NA"/>
 *     <enumeration value="NR"/>
 *     <enumeration value="CX"/>
 *     <enumeration value="NP"/>
 *     <enumeration value="NI"/>
 *     <enumeration value="NE"/>
 *     <enumeration value="NG"/>
 *     <enumeration value="NU"/>
 *     <enumeration value="NF"/>
 *     <enumeration value="NO"/>
 *     <enumeration value="NC"/>
 *     <enumeration value="NZ"/>
 *     <enumeration value="IO"/>
 *     <enumeration value="OM"/>
 *     <enumeration value="NL"/>
 *     <enumeration value="BQ"/>
 *     <enumeration value="PK"/>
 *     <enumeration value="PW"/>
 *     <enumeration value="PA"/>
 *     <enumeration value="PG"/>
 *     <enumeration value="PY"/>
 *     <enumeration value="PE"/>
 *     <enumeration value="PN"/>
 *     <enumeration value="PF"/>
 *     <enumeration value="PL"/>
 *     <enumeration value="PT"/>
 *     <enumeration value="PR"/>
 *     <enumeration value="QA"/>
 *     <enumeration value="GB"/>
 *     <enumeration value="RW"/>
 *     <enumeration value="RO"/>
 *     <enumeration value="RU"/>
 *     <enumeration value="SB"/>
 *     <enumeration value="SV"/>
 *     <enumeration value="WS"/>
 *     <enumeration value="AS"/>
 *     <enumeration value="KN"/>
 *     <enumeration value="SM"/>
 *     <enumeration value="SX"/>
 *     <enumeration value="PM"/>
 *     <enumeration value="VC"/>
 *     <enumeration value="SH"/>
 *     <enumeration value="LC"/>
 *     <enumeration value="ST"/>
 *     <enumeration value="SN"/>
 *     <enumeration value="RS"/>
 *     <enumeration value="SC"/>
 *     <enumeration value="SL"/>
 *     <enumeration value="SG"/>
 *     <enumeration value="SY"/>
 *     <enumeration value="SO"/>
 *     <enumeration value="LK"/>
 *     <enumeration value="SZ"/>
 *     <enumeration value="ZA"/>
 *     <enumeration value="SD"/>
 *     <enumeration value="SS"/>
 *     <enumeration value="SE"/>
 *     <enumeration value="CH"/>
 *     <enumeration value="SR"/>
 *     <enumeration value="TH"/>
 *     <enumeration value="TW"/>
 *     <enumeration value="TZ"/>
 *     <enumeration value="TJ"/>
 *     <enumeration value="PS"/>
 *     <enumeration value="TF"/>
 *     <enumeration value="TL"/>
 *     <enumeration value="TG"/>
 *     <enumeration value="TK"/>
 *     <enumeration value="TO"/>
 *     <enumeration value="TT"/>
 *     <enumeration value="TN"/>
 *     <enumeration value="TC"/>
 *     <enumeration value="TM"/>
 *     <enumeration value="TR"/>
 *     <enumeration value="TV"/>
 *     <enumeration value="UA"/>
 *     <enumeration value="UG"/>
 *     <enumeration value="UY"/>
 *     <enumeration value="UZ"/>
 *     <enumeration value="VU"/>
 *     <enumeration value="VA"/>
 *     <enumeration value="VE"/>
 *     <enumeration value="VN"/>
 *     <enumeration value="VG"/>
 *     <enumeration value="VI"/>
 *     <enumeration value="WF"/>
 *     <enumeration value="YE"/>
 *     <enumeration value="DJ"/>
 *     <enumeration value="ZM"/>
 *     <enumeration value="ZW"/>
 *     <enumeration value="QU"/>
 *     <enumeration value="XB"/>
 *     <enumeration value="XU"/>
 *     <enumeration value="XN"/>
 *   </restriction>
 * </simpleType>
 * }</pre>
 * 
 */
@XmlType(name = "CountryType2")
@XmlEnum
public enum CountryType2 {

    AF,
    AL,
    DE,
    AD,
    AO,
    AI,
    AQ,
    AG,
    SA,
    DZ,
    AR,
    AM,
    AW,
    AU,
    AT,
    AZ,
    BS,
    BH,
    BD,
    BB,
    BE,
    BZ,
    BJ,
    BM,
    BY,
    BO,
    BA,
    BW,
    BV,
    BR,
    BN,
    BG,
    BF,
    BI,
    BT,
    CV,
    KY,
    KH,
    CM,
    CA,
    CF,
    CC,
    CO,
    KM,
    CG,
    CD,
    CK,
    KP,
    KR,
    CI,
    CR,
    HR,
    CU,
    TD,
    CZ,
    CL,
    CN,
    CY,
    CW,
    DK,
    DM,
    DO,
    EC,
    EG,
    AE,
    ER,
    SK,
    SI,
    ES,
    US,
    EE,
    ET,
    FO,
    PH,
    FI,
    FJ,
    FR,
    GA,
    GM,
    GE,
    GS,
    GH,
    GI,
    GD,
    GR,
    GL,
    GU,
    GT,
    GG,
    GN,
    GQ,
    GW,
    GY,
    HT,
    HM,
    HN,
    HK,
    HU,
    IN,
    ID,
    IR,
    IQ,
    IE,
    IM,
    IS,
    IL,
    IT,
    JM,
    JP,
    JE,
    JO,
    KZ,
    KE,
    KG,
    KI,
    KW,
    LA,
    LS,
    LV,
    LB,
    LR,
    LY,
    LI,
    LT,
    LU,
    XG,
    MO,
    MK,
    MG,
    MY,
    MW,
    MV,
    ML,
    MT,
    FK,
    MP,
    MA,
    MH,
    MU,
    MR,
    YT,
    UM,
    MX,
    FM,
    MD,
    MC,
    MN,
    ME,
    MS,
    MZ,
    MM,
    NA,
    NR,
    CX,
    NP,
    NI,
    NE,
    NG,
    NU,
    NF,
    NO,
    NC,
    NZ,
    IO,
    OM,
    NL,
    BQ,
    PK,
    PW,
    PA,
    PG,
    PY,
    PE,
    PN,
    PF,
    PL,
    PT,
    PR,
    QA,
    GB,
    RW,
    RO,
    RU,
    SB,
    SV,
    WS,
    AS,
    KN,
    SM,
    SX,
    PM,
    VC,
    SH,
    LC,
    ST,
    SN,
    RS,
    SC,
    SL,
    SG,
    SY,
    SO,
    LK,
    SZ,
    ZA,
    SD,
    SS,
    SE,
    CH,
    SR,
    TH,
    TW,
    TZ,
    TJ,
    PS,
    TF,
    TL,
    TG,
    TK,
    TO,
    TT,
    TN,
    TC,
    TM,
    TR,
    TV,
    UA,
    UG,
    UY,
    UZ,
    VU,
    VA,
    VE,
    VN,
    VG,
    VI,
    WF,
    YE,
    DJ,
    ZM,
    ZW,
    QU,
    XB,
    XU,
    XN;

    public String value() {
        return name();
    }

    public static CountryType2 fromValue(String v) {
        return valueOf(v);
    }

}

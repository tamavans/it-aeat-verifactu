package es.gossan.it.aeat.verifactu.listas;

public enum L7 {

    /**
     * NIF-IVA
     */
    V02("02", "NIF-IVA"),

    /**
     * Pasaporte
     */
    V03("03", "Pasaporte"),

    /**
     * Documento oficial de identificación expedido por el país o territorio de residencia
     */
    V04("04", "Documento oficial de identificación expedido por el país o territorio de residencia"),

    /**
     * Certificado de residencia
     */
    V05("05", "Certificado de residencia"),

    /**
     * Otro documento probatorio
     */
    V06("06", "Otro documento probatorio"),

    /**
     * No censado
     */
    V07("07", "No censado"),

    ;

    private final String codigo;
    private final String descripcion;

    L7(String codigo, String descripcion) {
        this.codigo = codigo;
        this.descripcion = descripcion;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public static L7 fromCodigo(String codigo) {
        for (L7 v : values()) {
            if (v.codigo.equals(codigo)) {
                return v;
            }
        }
        throw new IllegalArgumentException("Código no válido para L7: " + codigo);
    }
}

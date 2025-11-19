package es.gossan.it.aeat.verifactu.listas;

public enum L1 {

    /**
     * Impuesto sobre el Valor Añadido (IVA)
     */
    V01("01", "Impuesto sobre el Valor Añadido (IVA)"),

    /**
     * Impuesto sobre la Producción, los Servicios y la Importación (IPSI) de Ceuta y Melilla
     */
    V02("02", "Impuesto sobre la Producción, los Servicios y la Importación (IPSI) de Ceuta y Melilla"),

    /**
     * Impuesto General Indirecto Canario (IGIC)
     */
    V03("03", "Impuesto General Indirecto Canario (IGIC)"),

    /**
     * Otros
     */
    V05("05", "Otros"),

    ;

    private final String codigo;
    private final String descripcion;

    L1(String codigo, String descripcion) {
        this.codigo = codigo;
        this.descripcion = descripcion;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public static L1 fromCodigo(String codigo) {
        for (L1 v : values()) {
            if (v.codigo.equals(codigo)) {
                return v;
            }
        }
        throw new IllegalArgumentException("Código no válido para L1: " + codigo);
    }
}

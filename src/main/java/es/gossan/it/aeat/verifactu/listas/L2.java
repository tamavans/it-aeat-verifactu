package es.gossan.it.aeat.verifactu.listas;

public enum L2 {

    /**
     * Factura (art. 6, 7.2 y 7.3 del RD 1619/2012)
     */
    V_F1("F1", "Factura (art. 6, 7.2 y 7.3 del RD 1619/2012)"),

    /**
     * Factura Simplificada y Facturas sin identificación del destinatario art. 6.1.d) RD 1619/2012
     */
    V_F2("F2", "Factura Simplificada y Facturas sin identificación del destinatario art. 6.1.d) RD 1619/2012"),

    /**
     * Factura emitida en sustitución de facturas simplificadas facturadas y declaradas
     */
    V_F3("F3", "Factura emitida en sustitución de facturas simplificadas facturadas y declaradas"),

    /**
     * Factura Rectificativa (Error fundado en derecho y Art. 80 Uno Dos y Seis LIVA)
     */
    V_R1("R1", "Factura Rectificativa (Error fundado en derecho y Art. 80 Uno Dos y Seis LIVA)"),

    /**
     * Factura Rectificativa (Art. 80.3)
     */
    V_R2("R2", "Factura Rectificativa (Art. 80.3)"),

    /**
     * Factura Rectificativa (Art. 80.4)
     */
    V_R3("R3", "Factura Rectificativa (Art. 80.4)"),

    /**
     * Factura Rectificativa (Resto)
     */
    V_R4("R4", "Factura Rectificativa (Resto)"),

    /**
     * Factura Rectificativa en facturas simplificadas
     */
    V_R5("R5", "Factura Rectificativa en facturas simplificadas"),

    ;

    private final String codigo;
    private final String descripcion;

    L2(String codigo, String descripcion) {
        this.codigo = codigo;
        this.descripcion = descripcion;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public static L2 fromCodigo(String codigo) {
        for (L2 v : values()) {
            if (v.codigo.equals(codigo)) {
                return v;
            }
        }
        throw new IllegalArgumentException("Código no válido para L2: " + codigo);
    }
}

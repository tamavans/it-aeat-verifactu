package es.gossan.it.aeat.verifactu.listas;

public enum L8A {

    /**
     * Operación de régimen general.
     */
    V01("01", "Operación de régimen general."),

    /**
     * Exportación.
     */
    V02("02", "Exportación."),

    /**
     * Operaciones a las que se aplique el régimen especial de bienes usados, objetos de arte, antigüedades y objetos de colección.
     */
    V03("03", "Operaciones a las que se aplique el régimen especial de bienes usados, objetos de arte, antigüedades y objetos de colección."),

    /**
     * Régimen especial del oro de inversión.
     */
    V04("04", "Régimen especial del oro de inversión."),

    /**
     * Régimen especial de las agencias de viajes.
     */
    V05("05", "Régimen especial de las agencias de viajes."),

    /**
     * Régimen especial grupo de entidades en IVA (Nivel Avanzado)
     */
    V06("06", "Régimen especial grupo de entidades en IVA (Nivel Avanzado)"),

    /**
     * Régimen especial del criterio de caja.
     */
    V07("07", "Régimen especial del criterio de caja."),

    /**
     * Operaciones sujetas al IPSI / IGIC (Impuesto sobre la Producción, los Servicios y la Importación / Impuesto General Indirecto Canario).
     */
    V08("08",
            "Operaciones sujetas al IPSI / IGIC (Impuesto sobre la Producción, los Servicios y la Importación / Impuesto General Indirecto Canario)."),

    /**
     * Facturación de las prestaciones de servicios de agencias de viaje que actúan como mediadoras en nombre y por cuenta ajena (D.A.4ª RD1619/2012)
     */
    V09("09",
            "Facturación de las prestaciones de servicios de agencias de viaje que actúan como mediadoras en nombre y por cuenta ajena (D.A.4ª RD1619/2012)"),

    /**
     * Cobros por cuenta de terceros de honorarios profesionales o de derechos derivados de la propiedad industrial, de autor u otros por cuenta de
     * sus socios, asociados o colegiados efectuados por sociedades, asociaciones, colegios profesionales u otras entidades que realicen estas
     * funciones de cobro.
     */
    V10("10",
            "Cobros por cuenta de terceros de honorarios profesionales o de derechos derivados de la propiedad industrial, de autor u otros por cuenta de sus socios, asociados o colegiados efectuados por sociedades, asociaciones, colegios profesionales u otras entidades que realicen estas funciones de cobro."),

    /**
     * Operaciones de arrendamiento de local de negocio.
     */
    V11("11", "Operaciones de arrendamiento de local de negocio."),

    /**
     * Factura con IVA pendiente de devengo en certificaciones de obra cuyo destinatario sea una Administración Pública.
     */
    V14("14", "Factura con IVA pendiente de devengo en certificaciones de obra cuyo destinatario sea una Administración Pública."),

    /**
     * Factura con IVA pendiente de devengo en operaciones de tracto sucesivo.
     */
    V15("15", "Factura con IVA pendiente de devengo en operaciones de tracto sucesivo."),

    /**
     * Operación acogida a alguno de los regímenes previstos en el Capítulo XI del Título IX (OSS e IOSS)
     */
    V17("17", "Operación acogida a alguno de los regímenes previstos en el Capítulo XI del Título IX (OSS e IOSS)"),

    /**
     * Recargo de equivalencia.
     */
    V18("18", "Recargo de equivalencia."),

    /**
     * Operaciones de actividades incluidas en el Régimen Especial de Agricultura, Ganadería y Pesca (REAGYP)
     */
    V19("19", "Operaciones de actividades incluidas en el Régimen Especial de Agricultura, Ganadería y Pesca (REAGYP)"),

    /**
     * Régimen simplificado
     */
    V20("20", "Régimen simplificado"),

    ;

    private final String codigo;
    private final String descripcion;

    L8A(String codigo, String descripcion) {
        this.codigo = codigo;
        this.descripcion = descripcion;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public static L8A fromCodigo(String codigo) {
        for (L8A v : values()) {
            if (v.codigo.equals(codigo)) {
                return v;
            }
        }
        throw new IllegalArgumentException("Código no válido para L8A: " + codigo);
    }
}

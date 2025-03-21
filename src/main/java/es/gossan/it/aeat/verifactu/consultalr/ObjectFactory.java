
package es.gossan.it.aeat.verifactu.consultalr;

import javax.xml.namespace.QName;
import jakarta.xml.bind.JAXBElement;
import jakarta.xml.bind.annotation.XmlElementDecl;
import jakarta.xml.bind.annotation.XmlRegistry;


/**
 * This object contains factory methods for each 
 * Java content interface and Java element interface 
 * generated in the es.gossan.it.aeat.verifactu.consultalr package. 
 * <p>An ObjectFactory allows you to programmatically 
 * construct new instances of the Java representation 
 * for XML content. The Java representation of XML 
 * content can consist of schema derived interfaces 
 * and classes representing the binding of schema 
 * type definitions, element declarations and model 
 * groups.  Factory methods for each of these are 
 * provided in this class.
 * 
 */
@XmlRegistry
public class ObjectFactory {

    private static final QName _ConsultaFactuSistemaFacturacion_QNAME = new QName("https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/ConsultaLR.xsd", "ConsultaFactuSistemaFacturacion");

    /**
     * Create a new ObjectFactory that can be used to create new instances of schema derived classes for package: es.gossan.it.aeat.verifactu.consultalr
     * 
     */
    public ObjectFactory() {
    }

    /**
     * Create an instance of {@link ConsultaFactuSistemaFacturacionType }
     * 
     * @return
     *     the new instance of {@link ConsultaFactuSistemaFacturacionType }
     */
    public ConsultaFactuSistemaFacturacionType createConsultaFactuSistemaFacturacionType() {
        return new ConsultaFactuSistemaFacturacionType();
    }

    /**
     * Create an instance of {@link LRFiltroRegFacturacionType }
     * 
     * @return
     *     the new instance of {@link LRFiltroRegFacturacionType }
     */
    public LRFiltroRegFacturacionType createLRFiltroRegFacturacionType() {
        return new LRFiltroRegFacturacionType();
    }

    /**
     * Create an instance of {@link DatosAdicionalesRespuestaType }
     * 
     * @return
     *     the new instance of {@link DatosAdicionalesRespuestaType }
     */
    public DatosAdicionalesRespuestaType createDatosAdicionalesRespuestaType() {
        return new DatosAdicionalesRespuestaType();
    }

    /**
     * Create an instance of {@link JAXBElement }{@code <}{@link ConsultaFactuSistemaFacturacionType }{@code >}
     * 
     * @param value
     *     Java instance representing xml element's value.
     * @return
     *     the new instance of {@link JAXBElement }{@code <}{@link ConsultaFactuSistemaFacturacionType }{@code >}
     */
    @XmlElementDecl(namespace = "https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/ConsultaLR.xsd", name = "ConsultaFactuSistemaFacturacion")
    public JAXBElement<ConsultaFactuSistemaFacturacionType> createConsultaFactuSistemaFacturacion(ConsultaFactuSistemaFacturacionType value) {
        return new JAXBElement<>(_ConsultaFactuSistemaFacturacion_QNAME, ConsultaFactuSistemaFacturacionType.class, null, value);
    }

}

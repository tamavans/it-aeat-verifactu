package es.gossan.it.aeat.verifactu.wrapper;

import es.gossan.it.aeat.verifactu.respuestasuministro.RespuestaRegFactuSistemaFacturacionType;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(name = "RespuestaRegFactuSistemaFacturacion", namespace = "https://www2.agenciatributaria.gob.es/static_files/common/internet/dep/aplicaciones/es/aeat/tike/cont/ws/RespuestaSuministro.xsd")
public class RespuestaRegFactuSistemaFacturacionTypeWrapper extends RespuestaRegFactuSistemaFacturacionType {

}

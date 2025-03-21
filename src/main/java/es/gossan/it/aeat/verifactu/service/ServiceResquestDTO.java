package es.gossan.it.aeat.verifactu.service;

import java.util.List;

import es.gossan.it.aeat.verifactu.suministroinformacion.CabeceraType;
import es.gossan.it.aeat.verifactu.suministrolr.RegistroFacturaType;

public class ServiceResquestDTO {
    private CabeceraType cabecera;
    private List<RegistroFacturaType> listRegistroFactura;

    public CabeceraType getCabecera() {
        return cabecera;
    }

    public void setCabecera(CabeceraType cabecera) {
        this.cabecera = cabecera;
    }

    public List<RegistroFacturaType> getListRegistroFactura() {
        return listRegistroFactura;
    }

    public void setListRegistroFactura(List<RegistroFacturaType> listRegistroFactura) {
        this.listRegistroFactura = listRegistroFactura;
    }
}

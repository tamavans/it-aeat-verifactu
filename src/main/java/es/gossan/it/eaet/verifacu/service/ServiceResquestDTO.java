package es.gossan.it.eaet.verifacu.service;

import java.util.List;

import es.aeat.suministroinformacion.CabeceraType;
import es.aeat.suministrolr.RegistroFacturaType;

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

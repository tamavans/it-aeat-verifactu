package es.gossan.it.eaet.verifacu;

import es.aeat.suministroinformacion.CabeceraType;
import es.aeat.suministroinformacion.PersonaFisicaJuridicaESType;

public class Cabecera {

    private Cabecera() {

    }

    public static CabeceraType generarCabecera() {
        CabeceraType cabecera = new CabeceraType();

        cabecera.setObligadoEmision(new PersonaFisicaJuridicaESType());
        cabecera.getObligadoEmision().setNombreRazon("Manuel Gutiérrez Pérez"); // Gossan Software Sal
        cabecera.getObligadoEmision().setNIF("48927465W"); // B83699363

        return cabecera;
    }

}

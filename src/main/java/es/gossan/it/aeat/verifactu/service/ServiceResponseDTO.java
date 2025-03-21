package es.gossan.it.aeat.verifactu.service;

import java.util.List;

import org.apache.cxf.ext.logging.event.LogEvent;

import es.gossan.it.aeat.verifactu.respuestasuministro.EstadoEnvioType;
import es.gossan.it.aeat.verifactu.respuestasuministro.RespuestaExpedidaType;
import es.gossan.it.aeat.verifactu.suministroinformacion.DatosPresentacionType;

public class ServiceResponseDTO {
    private String csv;
    private DatosPresentacionType datosPresentacion;
    private String tiempoEsperaEnvio;
    private EstadoEnvioType estadoEnvio;
    private List<RespuestaExpedidaType> respuestaLinea;
    private LogEvent logEventOutSender;
    private LogEvent logEventInSender;

    public String getCsv() {
        return csv;
    }

    public void setCsv(String csv) {
        this.csv = csv;
    }

    public DatosPresentacionType getDatosPresentacion() {
        return datosPresentacion;
    }

    public void setDatosPresentacion(DatosPresentacionType datosPresentacion) {
        this.datosPresentacion = datosPresentacion;
    }

    public String getTiempoEsperaEnvio() {
        return tiempoEsperaEnvio;
    }

    public void setTiempoEsperaEnvio(String tiempoEsperaEnvio) {
        this.tiempoEsperaEnvio = tiempoEsperaEnvio;
    }

    public EstadoEnvioType getEstadoEnvio() {
        return estadoEnvio;
    }

    public void setEstadoEnvio(EstadoEnvioType estadoEnvio) {
        this.estadoEnvio = estadoEnvio;
    }

    public List<RespuestaExpedidaType> getRespuestaLinea() {
        return respuestaLinea;
    }

    public void setRespuestaLinea(List<RespuestaExpedidaType> respuestaLinea) {
        this.respuestaLinea = respuestaLinea;
    }

    public LogEvent getLogEventOutSender() {
        return logEventOutSender;
    }

    public void setLogEventOutSender(LogEvent logEventOutSender) {
        this.logEventOutSender = logEventOutSender;
    }

    public LogEvent getLogEventInSender() {
        return logEventInSender;
    }

    public void setLogEventInSender(LogEvent logEventInSender) {
        this.logEventInSender = logEventInSender;
    }

}

package es.gossan.it.aeat.verifactu.service;

import org.apache.cxf.ext.logging.event.LogEvent;

public class ServiceException extends RuntimeException {

    private static final long serialVersionUID = -2179902807068206321L;

    private final transient LogEvent logEventOutSender;
    private final transient LogEvent logEventInSender;

    public ServiceException(Throwable cause, LogEvent logEventOutSender, LogEvent logEventInSender) {
        super(cause);

        this.logEventOutSender = logEventOutSender;
        this.logEventInSender = logEventInSender;
    }

    public ServiceException(Throwable cause) {
        super(cause);

        logEventOutSender = null;
        logEventInSender = null;
    }

    public LogEvent getLogEventOutSender() {
        return logEventOutSender;
    }

    public LogEvent getLogEventInSender() {
        return logEventInSender;
    }
}

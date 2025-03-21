package es.gossan.it.aeat.verifactu.service;

import org.apache.cxf.ext.logging.event.LogEvent;
import org.apache.cxf.ext.logging.event.PrettyLoggingFilter;
import org.apache.cxf.ext.logging.slf4j.Slf4jVerboseEventSender;

public class LogEventSenderService extends PrettyLoggingFilter {

    public LogEventSenderService() {
        super(new Slf4jVerboseEventSender());
    }

    private LogEvent event;

    @Override
    public void send(LogEvent event) {
        this.event = event;

        super.send(event);
    }

    public LogEvent getEvent() {
        return event;
    }

}

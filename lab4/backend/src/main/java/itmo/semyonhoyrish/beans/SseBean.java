package itmo.semyonhoyrish.beans;

import jakarta.ejb.Singleton;
import jakarta.ws.rs.sse.OutboundSseEvent;
import jakarta.ws.rs.sse.Sse;
import jakarta.ws.rs.sse.SseBroadcaster;
import jakarta.ws.rs.sse.SseEventSink;

@Singleton
public class SseBean {

    private SseBroadcaster sseBroadcaster;
    private Sse sse;


    private void init(Sse sse) {
        this.sse = sse;
        this.sseBroadcaster = sse.newBroadcaster();
    }

    public void register(SseEventSink sseEventSink, Sse sse) {
        if (this.sse == null) init(sse);
        this.sseBroadcaster.register(sseEventSink);
    }

    public void broadcast(String message) {
        if (sseBroadcaster != null) {
            OutboundSseEvent event = sse.newEvent(message);
            sseBroadcaster.broadcast(event);
        }
    }

}

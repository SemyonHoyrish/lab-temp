package itmo.semyonhoyrish.resources;

import itmo.semyonhoyrish.beans.SseBean;
import jakarta.ejb.EJB;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.sse.OutboundSseEvent;
import jakarta.ws.rs.sse.Sse;
import jakarta.ws.rs.sse.SseBroadcaster;
import jakarta.ws.rs.sse.SseEventSink;

@Path("/sse")
public class SseResource {

    @EJB
    private SseBean sseBean;

    @GET
    @Produces("text/event-stream")
    public void sse(@Context SseEventSink sseEventSink, @Context Sse sse) {
        sseBean.register(sseEventSink, sse);
    }
}

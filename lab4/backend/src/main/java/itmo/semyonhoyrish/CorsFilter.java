package itmo.semyonhoyrish;

import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.container.ContainerResponseContext;
import jakarta.ws.rs.container.ContainerResponseFilter;
import jakarta.ws.rs.ext.Provider;

import java.io.IOException;
import java.util.Set;

@Provider
public class CorsFilter implements ContainerResponseFilter {

    @Override
    public void filter(ContainerRequestContext requestContext,
                       ContainerResponseContext responseContext) throws IOException {

//        responseContext.getHeaders().add("Access-Control-Allow-Origin", "http://localhost:5173");
//        responseContext.getHeaders().add("Access-Control-Allow-Origin", "*");
//        responseContext.getHeaders().add("Access-Control-Allow-Origin", "http://127.0.0.1:5173");
        responseContext.getHeaders().add("Access-Control-Allow-Headers", "origin, content-type, accept, authorization");
        responseContext.getHeaders().add("Access-Control-Allow-Credentials", "true");
        responseContext.getHeaders().add("Access-Control-Allow-Methods", "GET, POST, PUT, DELETE, OPTIONS, HEAD");
//        responseContext.getHeaders().add("Access-Control-Allow-Methods", Set.of("GET", "POST", "DELETE", "OPTIONS"));
//        responseContext.getHeaders().add("Access-Control-Allow-Headers", Set.of("Origin", "Content-Type", "Accept", "Authorization",
//                "X-Requested-With", "X-CSRF-Token", "Cache-Control", "Cookie", "Set-Cookie"
//        ));
    }

}

package itmo.semyonhoyrish;

import com.auth0.jwt.exceptions.JWTVerificationException;
import jakarta.ejb.EJBException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;

@Provider
//public class TokenExceptionHandler implements ExceptionMapper<JWTVerificationException> {
    public class TokenExceptionHandler implements ExceptionMapper<EJBException> {

    @Override
    public Response toResponse(EJBException e) {
//        return Response.status(401).entity("user unauthorized").build();

        Throwable cause = e.getCause();
        if (cause instanceof JWTVerificationException) {
            return Response.status(401).entity("user unauthorized").build();
        }

        return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                .entity("Internal Server Error: " + e.getMessage())
                .build();
    }
}

package itmo.semyonhoyrish.resources;

import itmo.semyonhoyrish.beans.AuthBean;
import itmo.semyonhoyrish.beans.DataRepositoryBean;
import itmo.semyonhoyrish.beans.SseBean;
import itmo.semyonhoyrish.dto.UserDto;
import itmo.semyonhoyrish.dto.UserRegisterResponseDto;
import itmo.semyonhoyrish.dto.UserRequestDto;
import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.NewCookie;
import jakarta.ws.rs.core.Response;

@Path("/token")
public class TokenResource {

    @EJB
    private DataRepositoryBean repo;

    @EJB
    private AuthBean auth;

    @EJB
    private SseBean sse;

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public Response getToken(UserRequestDto user) {
        var u = repo.getUser(user.getLogin(), user.getPassword());
        if (u == null) {
            return Response.status(401).entity("invalid credentials or user not found").build();
        }

        sse.broadcast(String.format("User %s logged in", user.getLogin()));

        return Response.ok().cookie(
                new NewCookie
                        .Builder("token")
                .value(auth.issueToken(new UserDto(u.getId(), u.getLogin())))
                .path("/")
                .maxAge(120 * 60)
                .secure(false)
                .httpOnly(true)
                .build()).build();
    }

    @DELETE
    public Response revokeToken(@CookieParam("token") String token) {
        auth.revokeToken(token);
        return Response.ok().cookie(
                new NewCookie
                        .Builder("token")
                        .value("")
                        .path("/")
                        .maxAge(0)
                        .secure(false)
                        .httpOnly(true)
                        .build()).build();
    }

}

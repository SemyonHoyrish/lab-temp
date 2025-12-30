package itmo.semyonhoyrish.resources;

import itmo.semyonhoyrish.beans.AuthBean;
import itmo.semyonhoyrish.beans.DataRepositoryBean;
import itmo.semyonhoyrish.beans.SseBean;
import itmo.semyonhoyrish.dto.UserDto;
import itmo.semyonhoyrish.dto.UserRegisterResponseDto;
import itmo.semyonhoyrish.dto.UserRequestDto;
import jakarta.ejb.EJB;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.NewCookie;
import jakarta.ws.rs.core.Response;

@Path("user")
public class UserResource {

    @EJB
    private DataRepositoryBean repo;

    @EJB
    private AuthBean auth;

    @EJB
    private SseBean sse;

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response createUser(UserRequestDto user) {
        boolean exists = repo.checkForUser(user.getLogin());
        if (exists) {
            return Response.status(409).entity("user already exists").build();
        }

        repo.createUser(user.getLogin(), user.getPassword());

        var u = repo.getUser(user.getLogin(), user.getPassword());

        if (u != null) {
            sse.broadcast(String.format("Say hello to %s!", user.getLogin()));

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

        return Response.status(500).build();
    }

}

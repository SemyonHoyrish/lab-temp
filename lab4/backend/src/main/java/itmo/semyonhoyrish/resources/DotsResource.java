package itmo.semyonhoyrish.resources;

import itmo.semyonhoyrish.beans.AuthBean;
import itmo.semyonhoyrish.beans.DataRepositoryBean;
import itmo.semyonhoyrish.beans.DotBean;
import itmo.semyonhoyrish.dto.DotDto;
import itmo.semyonhoyrish.dto.DotResultDto;
import jakarta.ejb.EJB;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.ArrayList;
import java.util.List;


@Path("/")
public class DotsResource {

    @EJB
    private AuthBean auth;

    @EJB
    private DotBean dotBean;

    @Path("/dots")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<DotResultDto> getDots(@CookieParam("token") String token) {
        var opt = auth.verifyToken(token);

        return dotBean.getAllDots(opt.getId());

//        var a = new ArrayList<DotResultDto>();
//        a.add(new DotResultDto("1", "2", "3", false));
//        a.add(new DotResultDto("1", "1", "1", false));
//        a.add(new DotResultDto("-1.2344234234234234232433424223", "1.2344234234234234232433424223", "12344234234234234232433424223", true));
//        a.add(new DotResultDto("-1", "1", "1", true));
//        a.add(new DotResultDto("-1", "1", "1", true));
//        a.add(new DotResultDto("-1", "1", "1", true));
//        a.add(new DotResultDto("-1", "1", "1", true));
//        a.add(new DotResultDto("-1", "1", "1", true));
//        a.add(new DotResultDto("-1", "1", "1", true));
//        a.add(new DotResultDto("-1", "1", "1", true));
//        a.add(new DotResultDto("-1", "1", "1", true));
//        a.add(new DotResultDto("-1", "1", "1", true));
//        a.add(new DotResultDto("-1", "1", "1", true));
//        a.add(new DotResultDto("-1", "1", "1", true));
//        a.add(new DotResultDto("-1", "1", "1", true));
//        a.add(new DotResultDto("-1", "1", "1", true));
//        a.add(new DotResultDto("-1", "1", "1", true));
//        a.add(new DotResultDto("-1", "1", "1", true));
//        a.add(new DotResultDto("-1", "1", "1", true));
//        a.add(new DotResultDto("-1", "1", "1", true));
//        a.add(new DotResultDto("-1", "1", "1", true));
//        a.add(new DotResultDto("-1", "1", "1", true));
//        a.add(new DotResultDto("-1", "1", "1", true));
//        a.add(new DotResultDto("-1", "1", "1", true));
//        a.add(new DotResultDto("-1", "1", "1", true));
//        a.add(new DotResultDto("-1", "1", "1", true));
//        a.add(new DotResultDto("-1", "1", "1", true));
//        a.add(new DotResultDto("-1", "1", "1", true));
//        a.add(new DotResultDto("-1", "1", "1", true));
//        a.add(new DotResultDto("-1", "1", "1", true));
//        a.add(new DotResultDto("-1", "1", "1", true));
//        a.add(new DotResultDto("-1", "1", "1", true));
//        a.add(new DotResultDto("-1", "1", "1", true));
//        a.add(new DotResultDto("-1", "1", "1", true));
//        a.add(new DotResultDto("-1", "1", "1", true));
//        a.add(new DotResultDto("-1", "1", "1", true));
//        a.add(new DotResultDto("-1", "1", "1", true));
//        a.add(new DotResultDto("-1", "1", "1", true));
//        a.add(new DotResultDto("-1", "1", "1", true));
//        a.add(new DotResultDto("-1", "1", "1", true));
//        a.add(new DotResultDto("-1", "1", "1", true));
//        a.add(new DotResultDto("-1", "1", "1", true));
//        a.add(new DotResultDto("-1", "1", "1", true));
//        a.add(new DotResultDto("-1", "1", "1", true));
//        a.add(new DotResultDto("-1", "1", "1", true));
//        a.add(new DotResultDto("-1", "1", "1", true));
//        a.add(new DotResultDto("-1", "1", "1", true));
//        a.add(new DotResultDto("-1", "1", "1", true));
//        a.add(new DotResultDto("-1", "1", "1", true));
//        a.add(new DotResultDto("-1", "1", "1", true));
//        a.add(new DotResultDto("-1", "1", "1", true));
//        a.add(new DotResultDto("-1", "1", "1", true));
//        a.add(new DotResultDto("-1", "1", "1", true));
//        return a;
    }

    @Path("/dot")
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public DotResultDto postDot(@CookieParam("token") String token, DotDto dot) {
        var opt = auth.verifyToken(token);

        return dotBean.addDot(opt.getId(), dot);
    }

}

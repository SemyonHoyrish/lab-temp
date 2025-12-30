package itmo.semyonhoyrish.beans;


import itmo.semyonhoyrish.dto.DotDto;
import itmo.semyonhoyrish.dto.DotResultDto;
import itmo.semyonhoyrish.entities.DotEntity;
import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;

import java.util.ArrayList;
import java.util.List;

@Stateless
public class DotBean {

    @EJB
    private DataRepositoryBean repo;

    @EJB
    private AreaCheckBean check;

    public List<DotResultDto> getAllDots(long userId) {
        var result = new ArrayList<DotResultDto>();
        for (var de : repo.getAllDots(userId)) {
            result.add(new DotResultDto(de.getX(), de.getY(), de.getR(), de.getHit()));
        }
        return result;
    }

    public DotResultDto addDot(long userId, DotDto dot) {
        boolean hit = check.check(dot);
        var r = new DotResultDto(dot.getX(), dot.getY(), dot.getR(), hit);

        if (repo.addDot(userId, r)) {
            return r;
        }

        return null;
    }

}

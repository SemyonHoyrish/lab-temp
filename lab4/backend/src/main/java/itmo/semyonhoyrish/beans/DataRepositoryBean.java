package itmo.semyonhoyrish.beans;

import itmo.semyonhoyrish.dto.DotResultDto;
import itmo.semyonhoyrish.entities.DotEntity;
import itmo.semyonhoyrish.entities.RevokedTokenEntity;
import itmo.semyonhoyrish.entities.UserEntity;
import jakarta.ejb.EJB;
import jakarta.ejb.Singleton;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Persistence;
import jakarta.persistence.PersistenceContext;
import jakarta.transaction.Transactional;

import java.util.List;

@Singleton
public class DataRepositoryBean {
    @EJB
    private HashBean hashBean;

    @PersistenceContext(name = "default")
    private EntityManager entityManager;

    public boolean checkForUser(String login) {
        var b = entityManager.getCriteriaBuilder();
        var q = b.createQuery(UserEntity.class);
        var r = q.from(UserEntity.class);
        q.select(r);
        q.where(b.equal(r.get("login"), login));

        return entityManager.createQuery(q).getResultStream()
                .findFirst()
                .orElse(null) != null;
    }

    public UserEntity getUser(String login, String password) {
        try {
            var b = entityManager.getCriteriaBuilder();
            var q = b.createQuery(UserEntity.class);
            var r = q.from(UserEntity.class);
            q.select(r);
            q.where(
                    b.and(
                            b.equal(r.get("login"), login),
                            b.equal(r.get("password"), hashBean.hashPassword(password))
                    ));

            return entityManager.createQuery(q).getResultStream()
                    .findFirst()
                    .orElse(null); //.getSingleResultOrNull();
        } catch (Exception e) {
            System.out.println(
                    "FINDME" + e.getMessage()
            );
        }
        return null;
    }

    @Transactional
    public void createUser(String login, String password) {
        var u = new UserEntity();
        u.setLogin(login);
        u.setPassword(hashBean.hashPassword(password));
        entityManager.persist(u);
    }

    public List<DotEntity> getAllDots(long userId) {
        var b = entityManager.getCriteriaBuilder();
        var q = b.createQuery(UserEntity.class);
        var r = q.from(UserEntity.class);
        q.select(r);
        q.where(b.equal(r.get("id"), userId));
        var u = entityManager.createQuery(q).getResultStream()
                .findFirst()
                .orElse(null);
        if (u == null) return null;
        return u.getDots();
    }

    @Transactional
    public boolean addDot(long userId, DotResultDto dot) {
        var b = entityManager.getCriteriaBuilder();
        var q = b.createQuery(UserEntity.class);
        var r = q.from(UserEntity.class);
        q.select(r);
        q.where(b.equal(r.get("id"), userId));
        var u = entityManager.createQuery(q).getResultStream()
                .findFirst()
                .orElse(null);
        if (u == null) return false;
        u.addDot(new DotEntity(dot.getX(), dot.getY(), dot.getR(), dot.getHit()));
        entityManager.persist(u);
        return true;
    }

    @Transactional
    public void addRevokedToken(String token) {
        var t = new RevokedTokenEntity();
        t.setToken(token);
        entityManager.persist(t);
    }

    public boolean findRevokedToken(String token) {
        var b = entityManager.getCriteriaBuilder();
        var q = b.createQuery(RevokedTokenEntity.class);
        var r = q.from(RevokedTokenEntity.class);
        q.select(r);
        q.where(b.equal(r.get("token"), token));

        return entityManager.createQuery(q).getResultStream()
                .findFirst()
                .orElse(null) != null;
    }

}

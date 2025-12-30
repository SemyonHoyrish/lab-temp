package itmo.semyonhoyrish.entities;

import jakarta.persistence.*;

import java.util.List;


@Entity
@Table(name = "users")
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String login;
    private String password;

    @OneToMany(cascade = CascadeType.ALL)
    private List<DotEntity> dots;

    public UserEntity() {}

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getLogin() {
        return login;
    }

    public void setLogin(String login) {
        this.login = login;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String passwordHash) {
        this.password = passwordHash;
    }

    public List<DotEntity> getDots() {
        return dots;
    }

    public void setDots(List<DotEntity> dots) {
        this.dots = dots;
    }

    public void addDot(DotEntity d) {
        dots.add(d);
    }
}

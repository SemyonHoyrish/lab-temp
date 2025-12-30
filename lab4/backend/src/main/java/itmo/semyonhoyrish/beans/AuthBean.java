package itmo.semyonhoyrish.beans;


import com.auth0.jwt.JWT;
import com.auth0.jwt.JWTVerifier;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.DecodedJWT;
import itmo.semyonhoyrish.dto.UserDto;
import jakarta.ejb.EJB;
import jakarta.ejb.Stateless;

import java.io.Serializable;
import java.util.Date;

@Stateless
public class AuthBean implements Serializable {

    @EJB
    private DataRepositoryBean repo;


    private Algorithm algorithm = Algorithm.HMAC256(System.getProperty("TOKEN_SECRET"));
    private JWTVerifier verifier = JWT.require(algorithm)
                                        .withClaimPresence("login")
                                        .withClaimPresence("id")
                                        .build();


    public String issueToken(UserDto user) {
        return JWT.create()
                .withClaim("login", user.getLogin())
                .withClaim("id", user.getId())
                .withIssuedAt(new Date())
                .withExpiresAt(new Date(System.currentTimeMillis() + 1000 * 60 * 60))
                .sign(algorithm);
    }

    public UserDto verifyToken(String token) {
        if (token == null) {
            throw new JWTVerificationException("token is null");
        }
        if (repo.findRevokedToken(token)) {
            throw new JWTVerificationException("token is revoked!");
        }
        DecodedJWT decoded = verifier.verify(token);
        return new UserDto(decoded.getClaim("id").asLong(), decoded.getClaim("login").asString());
    }

    public void revokeToken(String token) {
        repo.addRevokedToken(token);
    }

}

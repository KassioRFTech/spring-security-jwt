package estudo.seguranca.service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;

import estudo.seguranca.entities.User;

@Service
public class TokenService {
	
	//Chave da minha aplicação para geração de token usando variavel de ambiente.
	@Value("${api.security.token}")
	private String secret;
	
	//Gerar o token para o usuario
	public String generatedToken(User user) {
		try{
			Algorithm alg = Algorithm.HMAC256(secret);
			String token = JWT.create()
					.withIssuer("api-auth")
					.withSubject(user.getUsername())
					.withExpiresAt(generatedTimeExp())
					.sign(alg);
			return token;
		}catch(JWTCreationException e) {
			throw new RuntimeException("Erro ao gerar o token", e);
		}
	}
	
	//Método para gerar o tempo de expiração do token poderia ser pela variavel de ambiente também
	private Instant generatedTimeExp() {
		return LocalDateTime.now().plusHours(1).toInstant(ZoneOffset.of("-03:00"));
	}
	
	//Validando o token para verificar se é mesmo da nossa aplicação e se está expirado ou não
	public String validateToken(String token) {
		try {
			Algorithm alg = Algorithm.HMAC256(secret);
			return JWT.require(alg)
					.withIssuer("api-auth")
					.build()
					.verify(token)
					.getSubject();
		}catch(JWTVerificationException e) {
			return "";
		}
	}

}

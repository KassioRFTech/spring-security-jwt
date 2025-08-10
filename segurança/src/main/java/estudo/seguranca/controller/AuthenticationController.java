package estudo.seguranca.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import estudo.seguranca.dto.AuthDto;
import estudo.seguranca.dto.UserDto;
import estudo.seguranca.entities.Role;
import estudo.seguranca.entities.User;
import estudo.seguranca.repositories.RoleRepository;
import estudo.seguranca.repositories.UserRepository;
import estudo.seguranca.service.TokenService;

@RestController
public class AuthenticationController {

	private final AuthenticationManager auth;

	public AuthenticationController(AuthenticationManager auth) {
	    this.auth = auth;
	}
	
	@Autowired
	private UserRepository repository;
	
	@Autowired
	private RoleRepository repositoryR;
	
	@Autowired
	private TokenService tokenService;
	
	
	@PostMapping(value = "/login")
	public ResponseEntity<String> authentication(@RequestBody AuthDto dto){
		var authenti = auth.authenticate(new UsernamePasswordAuthenticationToken(dto.getUsername(), dto.getPassword()));
		var token = tokenService.generatedToken((User)authenti.getPrincipal());
		return ResponseEntity.ok(token);
	}
	
	@PostMapping(value = "/register")
	public ResponseEntity<Void> register(@RequestBody UserDto dto){
		
		User user = new User();
	    user.setUsername(dto.getUsername());
	    user.setPassword(new BCryptPasswordEncoder()
	    	.encode(dto.getPassword()));
	    
	    repository.save(user);

	    Role role = new Role();
	    role.setAuthority("ROLE_OPERATOR");
	    role.setUser(user);

	    repositoryR.save(role);
	    user.addRoles(role);

	    return ResponseEntity.ok().build();
	}
}

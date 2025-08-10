package estudo.seguranca.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import estudo.seguranca.entities.User;
import estudo.seguranca.repositories.UserRepository;

@Service
public class DetailsService implements UserDetailsService{
	
	@Autowired
	private UserRepository repository;

	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException{
		
		User user = repository.findByUsername(username)
	    .orElseThrow(() -> new UsernameNotFoundException("Usuario não encontrado"));
		
		return user;
	}

}

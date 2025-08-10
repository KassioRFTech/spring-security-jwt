package estudo.seguranca.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import estudo.seguranca.entities.User;

public interface UserRepository extends JpaRepository<User, Long> {
	
		Optional<User> findByUsername(String username);

}

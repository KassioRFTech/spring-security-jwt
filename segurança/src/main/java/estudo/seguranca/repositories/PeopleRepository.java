package estudo.seguranca.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import estudo.seguranca.entities.People;

@Repository
public interface PeopleRepository extends JpaRepository<People, Long>{
	
}

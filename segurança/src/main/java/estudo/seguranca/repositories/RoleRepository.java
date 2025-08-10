package estudo.seguranca.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import estudo.seguranca.entities.Role;

public interface RoleRepository extends JpaRepository<Role, Long>{

}

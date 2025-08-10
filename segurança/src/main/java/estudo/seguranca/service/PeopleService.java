package estudo.seguranca.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import estudo.seguranca.dto.PeopleDto;
import estudo.seguranca.repositories.PeopleRepository;

@Service
public class PeopleService {

	@Autowired
	private PeopleRepository repository;
	
	@Transactional(readOnly = true)
	public Page<PeopleDto> findAll(Pageable page){
		return repository.findAll(page).map(p -> new PeopleDto(p));
	}
}

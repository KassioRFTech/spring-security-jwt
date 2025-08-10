package estudo.seguranca.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import estudo.seguranca.dto.PeopleDto;
import estudo.seguranca.service.PeopleService;

@RestController
@RequestMapping(value = "/people")
public class PeopleController {

	@Autowired
	private PeopleService service;
	
	@GetMapping
	@PreAuthorize("hasRole('ROLE_ADMIN')")
	public ResponseEntity<Page<PeopleDto>> findAll(Pageable page){
		return ResponseEntity.ok(service.findAll(page));
	}
}

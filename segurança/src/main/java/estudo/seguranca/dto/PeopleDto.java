package estudo.seguranca.dto;

import estudo.seguranca.entities.People;

public class PeopleDto {
	
	private Long id;
	private String name;
	private Integer age;
	
	
	public PeopleDto() {
		
	}
	
	public PeopleDto(People p) {
		id = p.getId();
		name = p.getName();
		age = p.getAge();
	}
	
	public Long getId() {
		return id;
	}
	
	public String getName() {
		return name;
	}
	
	public Integer getAge() {
		return age;
	}

}

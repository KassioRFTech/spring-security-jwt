package estudo.seguranca.dto;

import estudo.seguranca.entities.Role;

public class RoleDto {
	
	private Long id;
	private String authority;
	
	public RoleDto() {
		
	}
	
	public RoleDto(Role r) {
		id = r.getId();
		authority = r.getAuthority();
	}

	public Long getId() {
		return id;
	}

	public String getAuthority() {
		return authority;
	}

}

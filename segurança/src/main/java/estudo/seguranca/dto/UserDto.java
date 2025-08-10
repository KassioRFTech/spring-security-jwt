package estudo.seguranca.dto;

import estudo.seguranca.entities.User;

public class UserDto {

	private Long id;
	private String username;
	private String password;
	
	public UserDto() {
		
	}
	
	public UserDto(User u) {
		id = u.getId();
		username = u.getUsername();
		password = u.getPassword();
	}

	public Long getId() {
		return id;
	}

	public String getUsername() {
		return username;
	}

	public String getPassword() {
		return password;
	}
}

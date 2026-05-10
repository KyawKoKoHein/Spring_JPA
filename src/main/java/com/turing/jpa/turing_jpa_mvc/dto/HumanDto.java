package com.turing.jpa.turing_jpa_mvc.dto;

import java.util.Date;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class HumanDto {
	Long id;
	
	@NotBlank(message = "{required.human.firstName}")
	@Size(min = 3, max =100, message = "{size.human.firstName}")
	String firstName;
	
	@NotBlank(message = "{required.human.lastName}")
	@Size(min = 3, max =100, message = "{size.human.lastName}")
	String lastName;
	
	@NotNull(message = "{required.human.birthday}")
	Date birthday;
	
	@NotBlank(message = "{required.human.gender}")
	String gender;

}

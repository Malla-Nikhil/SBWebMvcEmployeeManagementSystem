package com.nikhil.binding;

import jakarta.validation.constraints.NotEmpty;
import lombok.Data;

@Data
public class Login {
	@NotEmpty(message ="username is mandatory")
	 private  String username;
	 @NotEmpty(message ="password is mandatory")
	 private  String password;

}

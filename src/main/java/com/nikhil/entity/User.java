package com.nikhil.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {
 @Id
 @GeneratedValue(strategy  =GenerationType.IDENTITY)
 private Integer uid;
 @NotEmpty(message ="uname is mandatory")
 private  String uname;
 @NotEmpty(message ="pwd is mandatory")
 private  String pwd;
 @Email
 @NotEmpty(message ="email is mandatory")
 private  String email;
 @NotEmpty(message ="phone is mandatory")
 private  String phone;
 @NotNull(message ="age is reguired")
 @Min(value = 20, message ="min age should be 21 years")
 @Max(value = 30, message ="max age should be 21 years")
 private Integer age;
	
	
}

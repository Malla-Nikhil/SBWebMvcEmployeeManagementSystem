package com.nikhil.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Entity
@Data
public class Employee {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer eid;
	@NotEmpty(message = "empname is mandtory")
	private String empname;
	@NotNull(message = "age is mandtory")
	@Min(value = 20, message = "min age should be 20")
	@Max(value = 30, message = "min age should be 20")
	private Integer age;
	@NotEmpty(message = "phoneno is mandtory")
	private String phone;
	@NotNull(message = "salary is mandtory")
	private Float salary;
}

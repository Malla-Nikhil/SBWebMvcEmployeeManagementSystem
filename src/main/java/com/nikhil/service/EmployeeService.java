package com.nikhil.service;

import java.util.List;

import com.nikhil.entity.Employee;

public interface EmployeeService {
	public List<Employee> empList();
	public void saveEmp(Employee employee);
	public Employee getEmp(Integer id);
	public void deleteEmp(Integer id);

}

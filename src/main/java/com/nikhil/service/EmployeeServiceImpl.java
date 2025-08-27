package com.nikhil.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nikhil.entity.Employee;
import com.nikhil.repository.EmployeeRepository;
@Service
public class EmployeeServiceImpl implements EmployeeService {
@Autowired
   private EmployeeRepository employeeRepository;
	@Override
	public List<Employee> empList() {
		
		return employeeRepository.findAll();
	}

	@Override
	public void saveEmp(Employee employee) {
		employeeRepository.save(employee);

	}

	@Override
	public Employee getEmp(Integer id) {
		
		return employeeRepository.findById(id).get();
	}

	@Override
	public void deleteEmp(Integer id) {
		employeeRepository.deleteById(id);

	}

}

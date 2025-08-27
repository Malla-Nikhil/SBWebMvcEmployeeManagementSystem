package com.nikhil.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import com.nikhil.entity.Employee;
import com.nikhil.repository.EmployeeRepository;
import com.nikhil.service.EmployeeService;

import jakarta.validation.Valid;

@Controller
public class EmployeeController {

	@Autowired
	private EmployeeService employeeService;
	@Autowired
	private EmployeeRepository  employeeRepository;
	@GetMapping("/view")
	public String viewEmployee(Model model)
	{
		List<Employee>empRecs=employeeService.empList();
		model.addAttribute("empRecs", empRecs);
		return "showemp";
	}
	@GetMapping("/new")
	public String insertEmpForm(Model model) {
	    Employee employee=new Employee();
	    model.addAttribute("employee", employee);

	    return "insertemp";
	}
	
	@PostMapping("/save")
	public String saveEmp(@Valid Employee employee,BindingResult result) {
		if(result.hasErrors())
			return "insertemp";
		else
	    employeeService.saveEmp(employee);
	    return "redirect:/view";
	}
	@GetMapping("/delsearch")
	public String deleteSearch(Model model)
	{
		Employee employee=new Employee();
	    model.addAttribute("employee", employee);

	    return "delsearch";
	}
	
	@PostMapping("/delrec")
	public String deleteEmpRec(Employee employee, Model model)
	{
		Optional<Employee>e = employeeRepository.findById(employee.getEid());
		if(e.isPresent())
		{
		employeeService.deleteEmp(employee.getEid());
		return "redirect:/view";
		}
		else
		{
	       model.addAttribute("msg","Invalid emp id...try again ");
	       return "delsearch";
		}
		
	}
	@GetMapping("/updsearch")
	public String updateSearch(Model model)
	{
		Employee employee=new Employee();
	    model.addAttribute("employee", employee);

	    return "updatesearch";
	}
	@PostMapping("/updaterec")
	public String updateEmpRec(Employee employee, Model model)
	{
		Optional<Employee>e = employeeRepository.findById(employee.getEid());
		if(e.isPresent())
		{
		
			model.addAttribute("employee",e);
			return "updateemp";
		}
		else
		{
	       model.addAttribute("msg","Invalid emp id...try again ");
	       return "updatesearch";
		}
		
	}
	@GetMapping("/edit/{id}")
	public String editEmpPage(@PathVariable(name="id") Integer id,Model model)
	{
		Employee employee=employeeService.getEmp(id);
		model.addAttribute("employee",employee);
		return "updateemp";
	}
	@GetMapping("/delete/{id}")
	public String deleteEmpId(@PathVariable(name="id") Integer id)
	{
		employeeService.deleteEmp(id);
		return "forward:/view";
	}
	
	
}

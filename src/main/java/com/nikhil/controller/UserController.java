package com.nikhil.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.nikhil.binding.Login;
import com.nikhil.entity.User;
import com.nikhil.service.UserService;

import jakarta.validation.Valid;

@Controller
public class UserController {
	@Autowired
	private UserService  userService;
	@GetMapping("/reg")
	public String getFrom(Model model)
	{
		User u=new User();
		model.addAttribute("user", u);
		return "registration";
	}
	
	@PostMapping("/register")
	public String userRegister(@Valid User userform,BindingResult result,Model model)
	{
		if(result.hasErrors())
			return "registration";
		userService.saveUser(userform);
		model.addAttribute("msg","your Registration is succ....  please login");
		Login log=new Login();
		model.addAttribute("login", log);
		return "login";
		
		
	}

}

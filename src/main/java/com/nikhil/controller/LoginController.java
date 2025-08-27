package com.nikhil.controller;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import com.nikhil.binding.Login;
import com.nikhil.entity.User;
import com.nikhil.repository.UserRepository;

import jakarta.validation.Valid;

@Controller
public class LoginController {

	@Autowired
	private UserRepository userRepository;
	@GetMapping("/")
	public String LoginForm(Model model)
	{
		Login log=new Login();
		model.addAttribute("login", log);
		return "login";
	}
	@PostMapping("/loginform")
	public String userLogin(@Valid Login loginform,BindingResult result,Model model)
	{
		if(result.hasErrors())
			return "login";
		else
		{
			User u=new User();
			u.setUname(loginform.getUsername());
			u.setPwd(loginform.getPassword());
			Example<User> exp=Example.of(u);
			Optional<User>ur=userRepository.findOne(exp);
			if(ur.isPresent())
			{
				return "home";
			}
			else
			{
			
			 model.addAttribute("msg", "Invalid login...please try again");
			return "login";
			}
		}
	}
	@GetMapping("/hm")
	public String HomePage(Model model)
	{
	
		return "home";
	}
	
}

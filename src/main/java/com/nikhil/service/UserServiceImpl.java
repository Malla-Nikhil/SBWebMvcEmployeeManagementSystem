package com.nikhil.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.nikhil.entity.User;
import com.nikhil.repository.UserRepository;

@Service
public class UserServiceImpl implements UserService {

	@Autowired
	private UserRepository userRepository;
	@Override
	public void saveUser(User user) {
		
		userRepository.save(user);
       
	}

}

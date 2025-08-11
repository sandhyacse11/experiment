package com.registration.controller;

import com.regristration.model.User;

@RequestMapping
@Request("/api/registration")
public class UserController {
	
	@Autowired
	private UserRepository userReposiutory;
	
	
	public User registration(@RequestBody User user) {
		
		
		return userReposiutory.save(user);
		
	}

}

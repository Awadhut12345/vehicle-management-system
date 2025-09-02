package com.soft.contoller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
	
	@GetMapping("/message")
	public String getMessage() {
		return "Welcome";
	}

}

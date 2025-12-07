package com.international.school.student.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/student")
public class TestController {
	
	@GetMapping("/test")
	public String test() {
		
		return "Welcome to International_School";
		
	}

}

package com.international.school.student.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.international.school.student.model.StudentInformation;
import com.international.school.student.service.StudentServiceImpl;

@RestController
@RequestMapping("/student")
public class TestController {
	@Autowired
	private StudentServiceImpl studentService;
	
	@GetMapping("/test")
	public String test() {
		
		return "Welcome to International School";
	}
	@PostMapping("/savestudent")
    public ResponseEntity<StudentInformation> saveStudent(@RequestBody StudentInformation information) {
		StudentInformation studentDetails = studentService.saveStudent(information);
		
		return new ResponseEntity<StudentInformation>(studentDetails, HttpStatus.CREATED);
	}
}

package com.international.school.student.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.international.school.student.dao.StudentDAO;
import com.international.school.student.model.StudentInformation;

@Service
public class StudentServiceImpl implements StudentService{
	
	@Autowired
	private StudentDAO studentdao;
	
	@Override
	public StudentInformation saveStudent(StudentInformation information) {
		
		return studentdao.save(information);	
	}

}

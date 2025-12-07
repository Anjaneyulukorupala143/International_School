package com.international.school.student.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.international.school.student.model.StudentInformation;

@Repository
public interface StudentDAO extends JpaRepository<StudentInformation, Integer>{

}

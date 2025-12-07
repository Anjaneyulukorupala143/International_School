package com.international.school.student.model;

import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Data
public class StudentInformation {
	
	@Id
	private int studentID;
	private String studentName;
	private Date studentDOB;
	private Date studentDOJ;
	private String studentAddrass;
	private String studentreligion;
	private String studentFatherName;
	private String studentMotherName;
	private String fatherMobileNumber;
	private String motherMobileNumber;
		

}

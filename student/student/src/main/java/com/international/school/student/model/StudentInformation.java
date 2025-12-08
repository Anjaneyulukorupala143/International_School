package com.international.school.student.model;

import java.util.Date;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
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
	@GeneratedValue(strategy = GenerationType.IDENTITY)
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
	
	/*
	 * { "studentName": "John Doe", "studentDOB": "john@example.com", "studentDOJ":
	 * "2025-12-08T14:30:00Z", "studentAddrass": "2025-12-08T14:30:00Z",
	 * "studentreligion": "BC-D", "studentFatherName": "anjaneyulu",
	 * "studentMotherName": "Akhila", "fatherMobileNumber": "7680044357",
	 * "motherMobileNumber": "8886274944" }
	 */
		

}

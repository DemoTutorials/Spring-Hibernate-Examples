package com.hibernate.example.entities;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

import org.hibernate.annotations.CreationTimestamp;

@Entity
@Table(name = "student_tbl")
public class Student
{
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
//    @SequenceGenerator(name = "student_seq", sequenceName = "student_seq", allocationSize = 1)
	@Column(name = "ID")
private long studentId;
	
	@Column(name ="NAME")
private String studentName;
	
@Column(name = "EMAIL",nullable = false,length = 40,unique = true)
private String studentEmail;

@Column(name="BIRTHDATE")
@Temporal(TemporalType.DATE)
private Date birthDate;

@CreationTimestamp
@Column(name = "CREATED_AT")
private Date createdAt;

public Student() {
	super();
	// TODO Auto-generated constructor stub
}

public Student(long studentId, String studentName, String studentEmail, Date birthDate, Date createdAt) {
	super();
	this.studentId = studentId;
	this.studentName = studentName;
	this.studentEmail = studentEmail;
	this.birthDate = birthDate;
	this.createdAt = createdAt;
}

public long getStudentId() {
	return studentId;
}

public void setStudentId(long studentId) {
	this.studentId = studentId;
}

public String getStudentName() {
	return studentName;
}

public void setStudentName(String studentName) {
	this.studentName = studentName;
}

public String getStudentEmail() {
	return studentEmail;
}

public void setStudentEmail(String studentEmail) {
	this.studentEmail = studentEmail;
}

public Date getBirthDate() {
	return birthDate;
}

public void setBirthDate(Date birthDate) {
	this.birthDate = birthDate;
}

public Date getCreatedAt() {
	return createdAt;
}

public void setCreatedAt(Date createdAt) {
	this.createdAt = createdAt;
}

@Override
public String toString() {
	return "Student [studentId=" + studentId + ", studentName=" + studentName + ", studentEmail=" + studentEmail
			+ ", birthDate=" + birthDate + ", createdAt=" + createdAt + "]";
}



}

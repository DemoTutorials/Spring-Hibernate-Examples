package com.hibernate.example.entities;

import java.util.ArrayList;
import java.util.List;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.Table;

@Entity
@Table(name = "empl")
public class Emp {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "empid")
	private long empId;
	@Column(name = "empname",nullable = false,length = 20)
	private String empName;
	
	@ManyToMany(cascade = CascadeType.ALL,fetch = FetchType.EAGER)
	@JoinTable(name = "emp_project",joinColumns = {@JoinColumn(name="empId")}, inverseJoinColumns = {@JoinColumn(name="projectId")})
	private List<Project> projects=new ArrayList<>();

	public Emp() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Emp(long empId, String empName, List<Project> projects) {
		super();
		this.empId = empId;
		this.empName = empName;
		this.projects = projects;
	}

	public long getEmpId() {
		return empId;
	}

	public void setEmpId(long empId) {
		this.empId = empId;
	}

	public String getEmpName() {
		return empName;
	}

	public void setEmpName(String empName) {
		this.empName = empName;
	}

	public List<Project> getProjects() {
		return projects;
	}

	public void setProjects(List<Project> projects) {
		this.projects = projects;
	}

//	@Override
//	public String toString() {
//		return "Emp [empId=" + empId + ", empName=" + empName + ", projects=" + projects + "]";
//	}
}

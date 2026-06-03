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
@Table(name = "project")
public class Project {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "projectid")
	private long projectId;
	@Column(name = "projectname",nullable = false,length = 20)
	private String projectName;
	
	@ManyToMany(cascade = CascadeType.ALL,fetch = FetchType.EAGER)
	@JoinTable(name = "project_emp",joinColumns = {@JoinColumn(name="projectId")}, inverseJoinColumns = {@JoinColumn(name="empId")})
	private List<Emp> employees=new ArrayList<>();

	public Project() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Project(long projectId, String projectName, List<Emp> employees) {
		super();
		this.projectId = projectId;
		this.projectName = projectName;
		this.employees = employees;
	}

	public long getProjectId() {
		return projectId;
	}

	public void setProjectId(long projectId) {
		this.projectId = projectId;
	}

	public String getProjectName() {
		return projectName;
	}

	public void setProjectName(String projectName) {
		this.projectName = projectName;
	}

	public List<Emp> getEmployees() {
		return employees;
	}

	public void setEmployees(List<Emp> employees) {
		this.employees = employees;
	}

//	@Override
//	public String toString() {
//		return "Project [projectId=" + projectId + ", projectName=" + projectName + ", employees=" + employees + "]";
//	}
}

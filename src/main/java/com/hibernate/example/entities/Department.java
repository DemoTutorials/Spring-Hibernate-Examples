package com.hibernate.example.entities;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

@Entity
@Table(name = "Dept")
public class Department {
	
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "DeptId")
	private long departmentId;
	@Column(name = "Department",nullable = false,length = 25)
	private String departmentName;
	
	@ManyToOne(fetch = FetchType.EAGER)
	private Employee employeee;
	
	public Department() {
		super();
		// TODO Auto-generated constructor stub
	}
	public Department(long departmentId, String departmentName, Employee employeee) {
		super();
		this.departmentId = departmentId;
		this.departmentName = departmentName;
		this.employeee = employeee;
	}
	public long getDepartmentId() {
		return departmentId;
	}
	public void setDepartmentId(long departmentId) {
		this.departmentId = departmentId;
	}
	public String getDepartmentName() {
		return departmentName;
	}
	public void setDepartmentName(String departmentName) {
		this.departmentName = departmentName;
	}
	public Employee getEmployeee() {
		return employeee;
	}
	public void setEmployeee(Employee employeee) {
		this.employeee = employeee;
	}
	@Override
	public String toString() {
		return "Department [departmentId=" + departmentId + ", departmentName=" + departmentName + ", employeee="
				+ employeee + "]";
	}
}

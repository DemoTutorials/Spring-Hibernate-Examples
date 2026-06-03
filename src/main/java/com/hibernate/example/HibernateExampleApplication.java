package com.hibernate.example;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.springframework.boot.ansi.AnsiColors;

import com.hibernate.example.entities.Answer;
import com.hibernate.example.entities.Candidate;
import com.hibernate.example.entities.Course;
import com.hibernate.example.entities.Department;
import com.hibernate.example.entities.Emp;
import com.hibernate.example.entities.Employee;
import com.hibernate.example.entities.Project;
import com.hibernate.example.entities.Question;
import com.hibernate.example.entities.Student;

//@SpringBootApplication
public class HibernateExampleApplication {

	public static void main(String[] args) throws IOException {
		//SpringApplication.run(HibernateExampleApplication.class, args);
	
//		SessionFactory sf =new Configuration().configure().buildSessionFactory();
//		
//		Session session=sf.openSession();
		Configuration configure = new Configuration().configure();
		SessionFactory sessionFactory = configure.buildSessionFactory();
		Session openSession = sessionFactory.openSession();
		
//		Student student = new Student();
//		student.setStudentName("Vin D'Souza");
//		student.setBirthDate(new Date(1996,11,11));
//		student.setStudentEmail("vin.dsouza@gmail.com");
		
		// 1st Candidate & its Course
//		Candidate candidate=new Candidate();
//		candidate.setCandidateName("Abhiman");
//		
//		FileInputStream fis=new FileInputStream("src/main/resources/Jenkins_SignUp_Page.png");
//		byte[] image=new byte[fis.available()];
//		fis.read(image);
//		
//		candidate.setCandidateImage(image);
//		candidate.setX(23.23);
//		
//		Course course = new Course();
//		course.setCourseId(101);
//		course.setCourseName("JPA");
//		candidate.setCourse(course);
		
		// 2nd Candidate & its Course
//				Candidate candidate1=new Candidate();
//				candidate1.setCandidateName("Abhidnya");
//				
//				Course course1 = new Course();
//				course1.setCourseId(102);
//				course1.setCourseName("SpringBoot with AWS");
//				candidate1.setCourse(course1);
		
		
//		ONE-TO-ONE Relationship
		
//		Question question = new Question();
//		question.setQuestion("What is Java");
//		
//		Answer answer = new Answer();
//		answer.setAnswer("Java is a Object Oriented Programming Language");
//		
//		question.setAnswer(answer);
//		
//		String question2 = question.getQuestion();
//		String answer2 = question.getAnswer().getAnswer();
//		
//		System.out.println("Question:- "+question2);
//		System.out.println("Answer:- "+answer2);
		
		
//		ONE-TO-MANY & MANY-TO-ONE Relationship
		
//		Employee employee = new Employee();
//		employee.setEmployeeName("Ashotosh Deshpande");
//		
//		Department department = new Department();
//		department.setDepartmentName("Product Development");
//		department.setEmployeee(employee);
//		
//		Department department1 = new Department();
//		department1.setDepartmentName("Product Testing");
//		department1.setEmployeee(employee);
//		
//		Department department2 = new Department();
//		department2.setDepartmentName("Product Delivery");
//		department2.setEmployeee(employee);
//		
//        List<Department> listOfDepartment=new ArrayList();
//        listOfDepartment.add(department);
//        listOfDepartment.add(department1);
//        listOfDepartment.add(department2);
//        
//        employee.setDepartments(listOfDepartment);
		
//		MANY-TO-MANY Relationship
		
		Emp emp = new Emp();
        emp.setEmpName("Ashotosh");
        
        Emp emp1 = new Emp();
        emp1.setEmpName("Ajinkya");
        
        Project project = new Project();
        project.setProjectName("ChatBot");
        
        Project project1 = new Project();
        project1.setProjectName("Hotel Management");
        
        List<Emp> listOfEmp=new ArrayList();
        listOfEmp.add(emp);
        listOfEmp.add(emp1);
        
        List<Project> listOfProject=new ArrayList();
        listOfProject.add(project);
        listOfProject.add(project1);
        
        emp.setProjects(listOfProject);
        project1.setEmployees(listOfEmp);
        
		Transaction tx = openSession.beginTransaction();
		//openSession.save(student);
//		openSession.save(emp);
//		openSession.save(emp1);
//		openSession.save(question);
//		openSession.save(answer);
	//	openSession.save(employee);
//		openSession.save(department);
//		openSession.save(department1);
//		openSession.save(department2);
		
//		List<Project> projects = emp.getProjects();
//		for(Project p:projects)
//		{
//			System.out.println("Project ID:-"+p.getProjectId()+" "+"Project Name:- "+p.getProjectName());
//			
//			List<Emp> employees = p.getEmployees();
//			for(Emp e:employees)
//			{
//				System.out.println("Employee ID:- "+e.getEmpId()+" "+"Employee Name:-"+e.getEmpName());
//			}
//		}
		
//		Solution 1st
//		List<Project> projects = emp.getProjects();
//		for(Project p: projects) {
//		    System.out.println("Project ID: " + p.getProjectId() + " Project Name: " + p.getProjectName());
//		    System.out.println("Employees working on this project:");
//		    
//		    // Iterate through employees in this project
//		    for(Emp e: p.getEmployees()) {
//		        System.out.println("  Employee ID: " + e.getEmpId() + " Employee Name: " + e.getEmpName());
//		    }
//		    System.out.println(); // Add a blank line for better readability
//		}
		
//		Solution 2nd	
//		List<Project> projects = emp.getProjects();
//		
//		projects.forEach(p -> {
//			System.out.println("Project ID: " + p.getProjectId() + " Project Name: " + p.getProjectName());
//			
//			p.getEmployees().forEach(e -> 
//				System.out.println("  Employee ID: " + e.getEmpId() + " Employee Name: " + e.getEmpName())
//			);
//		});
		
		
//		List<Department> departments = employee.getDepartments();
//		for(Department d:departments)
//		{
//			System.out.println("Department ID:-"+d.getDepartmentId()+" "+"Department Name:- "+d.getDepartmentName()+" "+"Employee ID:- "+d.getEmployeee().getEmployeeId()+" "+"Employee Name:- "+d.getEmployeee().getEmployeeName());
//		}
		
//		List<Department> departments = employee.getDepartments();
//		System.out.println(departments);
//		for(Department d:departments)
//		{
//			System.out.println("Employee data"+d.getEmployeee().getEmployeeId());
//		}
		
		
//		String candidateName = candidate1.getCandidateName();
//		long courseId = candidate1.getCourse().getCourseId();
//		String courseName = candidate1.getCourse().getCourseName();
//		
//		System.out.println("Candidate Name:- "+candidateName+" "+"Course ID:- "+courseId+" "+"Course Name:- "+courseName);
//		
//		openSession.save(candidate);
		//openSession.save(candidate1);
		
		tx.commit();
		openSession.close();
		sessionFactory.close();
		
	}

}

package com.hibernate.example.entities;

import java.util.Arrays;

import javax.persistence.Column;
import javax.persistence.Embedded;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.Table;
import javax.persistence.Transient;

@Entity
@Table(name = "Candidate_Course_tbl")
public class Candidate {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "CID")
 private long candidateId;
	@Column(name = "CNAME",length = 40,nullable = false)
 private String candidateName;
	@Embedded
	private Course course;
	
	@Transient
	private double x;
	
	@Lob
	@Column(name = "Image")
	private byte[] candidateImage;
	

	public Candidate() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Candidate(long candidateId, String candidateName, Course course, double x, byte[] candidateImage) {
		super();
		this.candidateId = candidateId;
		this.candidateName = candidateName;
		this.course = course;
		this.x = x;
		this.candidateImage = candidateImage;
	}


	public long getCandidateId() {
		return candidateId;
	}


	public void setCandidateId(long candidateId) {
		this.candidateId = candidateId;
	}


	public String getCandidateName() {
		return candidateName;
	}


	public void setCandidateName(String candidateName) {
		this.candidateName = candidateName;
	}


	public Course getCourse() {
		return course;
	}


	public void setCourse(Course course) {
		this.course = course;
	}


	public double getX() {
		return x;
	}


	public void setX(double x) {
		this.x = x;
	}


	public byte[] getCandidateImage() {
		return candidateImage;
	}


	public void setCandidateImage(byte[] candidateImage) {
		this.candidateImage = candidateImage;
	}


	@Override
	public String toString() {
		return "Candidate [candidateId=" + candidateId + ", candidateName=" + candidateName + ", course=" + course
				+ ", x=" + x + ", candidateImage=" + Arrays.toString(candidateImage) + "]";
	}

}

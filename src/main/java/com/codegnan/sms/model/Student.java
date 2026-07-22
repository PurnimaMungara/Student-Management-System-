package com.codegnan.sms.model;

public class Student {
private  int studentId;
private String name;
private String course;
private double marks;
private String email;
public Student() {
	super();
	// TODO Auto-generated constructor stub
}
public Student(String name, String course, double marks, String email) {
	super();
	this.name = name;
	this.course = course;
	this.marks = marks;
	this.email = email;
}
public Student(int studentId, String name, String course, double marks, String email) {
	super();
	this.studentId = studentId;
	this.name = name;
	this.course = course;
	this.marks = marks;
	this.email = email;
}
public int getStudentId() {
	return studentId;
}
public void setStudentId(int studentId) {
	this.studentId = studentId;
}
public String getName() {
	return name;
}
public void setName(String name) {
	this.name = name;
}
public String getCourse() {
	return course;
}
public void setCourse(String course) {
	this.course = course;
}
public double getMarks() {
	return marks;
}
public void setMarks(double marks) {
	this.marks = marks;
}
public String getEmail() {
	return email;
}
public void setEmail(String email) {
	this.email = email;
}
@Override
public String toString() {
	return String.format("Student[id=%-3d    name=%-20s   course=%-15s marks=%.1f email=%s ]", 
			studentId,name,course,marks,email);
}

}

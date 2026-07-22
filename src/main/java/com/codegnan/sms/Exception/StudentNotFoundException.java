package com.codegnan.sms.Exception;

public class StudentNotFoundException extends Exception {
	private final int studentId;

public StudentNotFoundException(String msg) {
super(msg);
this.studentId=-1;
}
public StudentNotFoundException(int studentId) {
super("Student Not FOund With ID:"+studentId);
this.studentId=studentId;
}
public int getStudentId(){
 return studentId;	
}
}
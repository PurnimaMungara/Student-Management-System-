package com.codegnan.sms.service;

import java.sql.SQLException;
import java.util.List;

import com.codegnan.sms.Exception.StudentNotFoundException;
import com.codegnan.sms.model.Student;

public interface StudentService {
int addStudent(Student student)throws SQLException;

List<Student> getAllStudent() throws SQLException;
Student getStudentById(int id)throws SQLException,StudentNotFoundException;
List<Student>getStudentBycouse(int id)throws SQLException;
int updateStudentMarks(int studentId,double newMarks) throws SQLException,StudentNotFoundException;
int deleteStudent(int studentId) throws SQLException,StudentNotFoundException;

List<Student> getStudentByCourse(String course) throws SQLException;

Student getStudentById() throws SQLException, StudentNotFoundException;

List<Student> getStudentBycouse(String course) throws SQLException;

	
}


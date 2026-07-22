package com.codegnan.sms.dao;

import java.sql.SQLException;
import java.util.List;

import com.codegnan.sms.Exception.StudentNotFoundException;
import com.codegnan.sms.model.Student;

public interface StudentDao {
	
	int save(Student student) throws SQLException;
	
	List<Student> findAll() throws SQLException;
	
	Student findById(int studentId) throws StudentNotFoundException,SQLException;
	
	List<Student> findStudentByCourse(String course) throws SQLException;
	
	int updateStudentMarks(int studentId, double newMarks) throws StudentNotFoundException,SQLException;
	
	public int deleteById(int studentId) throws StudentNotFoundException,SQLException;

	int insertStudent(Student student);

	int UpdateStudentMarks(int studentid, double newMarks) throws SQLException, StudentNotFoundException;
}
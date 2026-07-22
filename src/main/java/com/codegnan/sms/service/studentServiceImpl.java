package com.codegnan.sms.service;



import java.sql.SQLException;
import java.util.List;

import com.codegnan.sms.Exception.StudentNotFoundException;
import com.codegnan.sms.dao.StudentDao;
import com.codegnan.sms.dao.StudentDaoImpl;
import com.codegnan.sms.model.Student;

public class studentServiceImpl implements StudentService {

    private final StudentDao studentDao = new StudentDaoImpl();

    private void validateStudent(Student student) {
        if (student == null) {
            throw new IllegalArgumentException("Student must not be null");
        }

        if (student.getName() == null || student.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("Student name must not be empty");
        }

        if (student.getCourse() == null || student.getCourse().trim().isEmpty()) {
            throw new IllegalArgumentException("Course must not be empty");
        }

        if (student.getMarks() < 0 || student.getMarks() > 100) {
            throw new IllegalArgumentException("Marks must be between 0 and 100");
        }

        if (student.getEmail() == null || !student.getEmail().contains("@")) {
            throw new IllegalArgumentException("Valid email is required");
        }
    }

    private void validateStudentId(int studentId) {
        if (studentId <= 0) {
            throw new IllegalArgumentException("Student ID must be positive");
        }
    }

    @Override
    public int addStudent(Student student) throws SQLException {
        validateStudent(student);
        return studentDao.save(student);
    }

    @Override
    public List<Student> getAllStudent() throws SQLException {
        return studentDao.findAll();
    }

    @Override
    public Student getStudentById(int studentId)
            throws SQLException, StudentNotFoundException {

        validateStudentId(studentId);

        Student student = studentDao.findById(studentId);

        if (student == null) {
            throw new StudentNotFoundException(
                    "Student not found with ID: " + studentId);
        }

        return student;
    }

    @Override
    public List<Student> getStudentByCourse(String course)
            throws SQLException {

        if (course == null || course.trim().isEmpty()) {
            throw new IllegalArgumentException("Course must not be empty");
        }

        return studentDao.findStudentByCourse(course);
    }

    @Override
    public int updateStudentMarks(int studentId, double newMarks)
            throws SQLException, StudentNotFoundException {

        validateStudentId(studentId);

        if (newMarks < 0 || newMarks > 100) {
            throw new IllegalArgumentException(
                    "Marks must be between 0 and 100");
        }

        Student student = studentDao.findById(studentId);

        if (student == null) {
            throw new StudentNotFoundException(
                    "Student not found with ID: " + studentId);
        }

        return studentDao.UpdateStudentMarks(studentId, newMarks);
    }

    @Override
    public int deleteStudent(int studentId)
            throws SQLException, StudentNotFoundException {

        validateStudentId(studentId);

        Student student = studentDao.findById(studentId);

        if (student == null) {
            throw new StudentNotFoundException(
                    "Student not found with ID: " + studentId);
        }

        return studentDao.deleteById(studentId);
    }

	@Override
	public Student getStudentById() throws SQLException, StudentNotFoundException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Student> getStudentBycouse(String course) throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<Student> getStudentBycouse(int id) throws SQLException {
		// TODO Auto-generated method stub
		return null;
	}
}
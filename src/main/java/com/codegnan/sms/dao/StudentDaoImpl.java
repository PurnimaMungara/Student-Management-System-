package com.codegnan.sms.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.codegnan.sms.Exception.StudentNotFoundException;
import com.codegnan.sms.model.Student;
import com.codegnan.sms.util.DbConnection;

public class StudentDaoImpl implements StudentDao{
	private static final String INSERT_SQL = "INSERT INTO STUDENTS(name, course, marks, email) VALUES(?,?,?,?)";
	private static final String SELECT_ALL_SQL = "SELECT student_id, name, course, marks, email FROM STUDENTS ORDER BY student_id";
	private static final String SELECT_BY_ID_SQL = "SELECT student_id, name, course, marks, email FROM STUDENTS WHERE student_id=?";
	private static final String SELECT_BY_COURSE_SQL = "SELECT student_id, name, course, marks, email FROM STUDENTS WHERE course=?";
	private static final String UPDATE_SQL = "UPDATE students SET marks=? WHERE student_id = ?";
	private static final String DELETE_SQL = "DELETE FROM students WHERE student_id=?";
	
	private Student mapRow(ResultSet rs) throws SQLException{
		return new Student(rs.getInt(1), rs.getString(2), rs.getString(3), rs.getDouble(4), rs.getString(5));
	}
	
	@Override
	public int save(Student student) throws SQLException {
		try(Connection con = DbConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(INSERT_SQL, Statement.RETURN_GENERATED_KEYS)){
			ps.setString(1, student.getName());
			ps.setString(2, student.getCourse());
			ps.setDouble(3, student.getMarks());
			ps.setString(4, student.getEmail());
			
			int rows = ps.executeUpdate();
			try(ResultSet keys = ps.getGeneratedKeys()){
				if(keys.next()) {
					student.setStudentId(keys.getInt(1));
				}
			}
			return rows;
		}
	}

	@Override
	public List<Student> findAll() throws SQLException {
		List<Student> list = new ArrayList<>();
		try(Connection con = DbConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(SELECT_ALL_SQL);
				ResultSet rs = ps.executeQuery()){
			while(rs.next()) {
				list.add(mapRow(rs));
			}
		}
		return list;
	}

	@Override
	public Student findById(int studentId) throws StudentNotFoundException, SQLException {
		try(Connection con = DbConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(SELECT_BY_ID_SQL)){
			ps.setInt(1, studentId);
			try(ResultSet rs = ps.executeQuery()){
				if(rs.next()) {
					return mapRow(rs);
				}
			}
		}
		throw new StudentNotFoundException(studentId);
	}

	@Override
	public List<Student> findStudentByCourse(String course) throws SQLException {
		List<Student> list = new ArrayList<>();
		try(Connection con = DbConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(SELECT_BY_COURSE_SQL)){
			ps.setString(1, course);
			try(ResultSet rs = ps.executeQuery()){
				while(rs.next()) {
					list.add(mapRow(rs));
				}
			}
		}
		return list;
	}

	@Override
	public int updateStudentMarks(int studentId, double newMarks) throws StudentNotFoundException, SQLException {
		try(Connection con = DbConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(UPDATE_SQL)){
			ps.setDouble(1, newMarks);
			ps.setInt(2, studentId);
			int rows = ps.executeUpdate();
			if(rows == 0) {
				throw new StudentNotFoundException(studentId);
			}
			return rows;
		}
	}

	@Override
	public int deleteById(int studentId) throws StudentNotFoundException, SQLException {
		try(Connection con = DbConnection.getConnection();
				PreparedStatement ps = con.prepareStatement(DELETE_SQL)){
			ps.setInt(1, studentId);
			int rows = ps.executeUpdate();
			if(rows == 0) {
				throw new StudentNotFoundException(studentId);
			}
			return rows;
		}
	}

	@Override
	public int insertStudent(Student student) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public int UpdateStudentMarks(int studentid, double newMarks)
			throws SQLException, com.codegnan.sms.Exception.StudentNotFoundException {
		// TODO Auto-generated method stub
		return 0;
	}
	
}
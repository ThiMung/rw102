package org.example.backend.repository;

import org.example.entity.Student;
import java.sql.SQLException;
import java.util.List;

public interface IStudentRepository {
    List<Student> getAllStudents() throws SQLException;
    boolean existsByEmail(String email) throws SQLException;
    boolean addStudent(Student student) throws SQLException;
    boolean updateMajor(int studentId, int newMajorId) throws SQLException;
    boolean deleteStudent(int studentId) throws SQLException;
    List<Student> searchByMajorName(String majorName) throws SQLException;
}
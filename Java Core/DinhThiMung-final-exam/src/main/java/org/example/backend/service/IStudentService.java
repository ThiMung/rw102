package org.example.backend.service;

import org.example.entity.Student;
import java.util.List;

public interface IStudentService {
    List<Student> getAllStudents() throws Exception;
    boolean addStudent(Student student) throws Exception;
    boolean updateMajor(int studentId, int newMajorId) throws Exception;
    boolean deleteStudent(int studentId) throws Exception;
    List<Student> searchByMajorName(String majorName) throws Exception;
}
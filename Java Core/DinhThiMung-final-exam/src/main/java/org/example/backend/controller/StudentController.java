package org.example.backend.controller;

import org.example.backend.service.IStudentService;
import org.example.backend.service.impl.StudentServiceImpl;
import org.example.entity.Student;

import java.time.LocalDate;
import java.util.List;

public class StudentController {
    private final IStudentService service = new StudentServiceImpl();

    public List<Student> getAllStudents() throws Exception {
        return service.getAllStudents();
    }

    public boolean createStudent(String name, String email, LocalDate dob, Integer majorId) throws Exception {
        Student st = new Student(name, email, dob, majorId);
        return service.addStudent(st);
    }

    public boolean updateMajor(int studentId, int majorId) throws Exception {
        return service.updateMajor(studentId, majorId);
    }

    public boolean deleteStudent(int studentId) throws Exception {
        return service.deleteStudent(studentId);
    }

    public List<Student> searchByMajor(String majorName) throws Exception {
        return service.searchByMajorName(majorName);
    }
}
package org.example.backend.service.impl;

import org.example.backend.repository.IStudentRepository;
import org.example.backend.repository.impl.StudentRepositoryImpl;
import org.example.backend.service.IStudentService;
import org.example.entity.Student;

import java.util.List;

public class StudentServiceImpl implements IStudentService {
    private final IStudentRepository repository = new StudentRepositoryImpl();

    @Override
    public List<Student> getAllStudents() throws Exception {
        return repository.getAllStudents();
    }

    @Override
    public boolean addStudent(Student student) throws Exception {
        if (repository.existsByEmail(student.getEmail())) {
            throw new Exception("Email '" + student.getEmail() + "' đã tồn tại trên hệ thống!");
        }
        return repository.addStudent(student);
    }

    @Override
    public boolean updateMajor(int studentId, int newMajorId) throws Exception {
        return repository.updateMajor(studentId, newMajorId);
    }

    @Override
    public boolean deleteStudent(int studentId) throws Exception {
        return repository.deleteStudent(studentId);
    }

    @Override
    public List<Student> searchByMajorName(String majorName) throws Exception {
        return repository.searchByMajorName(majorName);
    }
}
package org.example.backend.repository.impl;

import org.example.backend.repository.IStudentRepository;
import org.example.entity.Student;
import org.example.utils.JDBCUtils;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class StudentRepositoryImpl implements IStudentRepository {

    @Override
    public List<Student> getAllStudents() throws SQLException {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT s.student_id, s.full_name, s.email, s.date_of_birth, m.major_name " +
                "FROM Student s LEFT JOIN Major m ON s.major_id = m.major_id";
        try (Connection conn = JDBCUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Student st = new Student();
                st.setStudentId(rs.getInt("student_id"));
                st.setFullName(rs.getString("full_name"));
                st.setEmail(rs.getString("email"));
                Date dob = rs.getDate("date_of_birth");
                if (dob != null) st.setDateOfBirth(dob.toLocalDate());
                st.setMajorName(rs.getString("major_name"));
                list.add(st);
            }
        }
        return list;
    }

    @Override
    public boolean existsByEmail(String email) throws SQLException {
        String sql = "SELECT COUNT(*) FROM Student WHERE email = ?";
        try (Connection conn = JDBCUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, email);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) return rs.getInt(1) > 0;
            }
        }
        return false;
    }

    @Override
    public boolean addStudent(Student student) throws SQLException {
        String sql = "INSERT INTO Student(full_name, email, date_of_birth, major_id) VALUES(?, ?, ?, ?)";
        try (Connection conn = JDBCUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, student.getFullName());
            ps.setString(2, student.getEmail());
            ps.setDate(3, student.getDateOfBirth() != null ? Date.valueOf(student.getDateOfBirth()) : null);
            if (student.getMajorId() != null) ps.setInt(4, student.getMajorId());
            else ps.setNull(4, Types.INTEGER);
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean updateMajor(int studentId, int newMajorId) throws SQLException {
        String sql = "UPDATE Student SET major_id = ? WHERE student_id = ?";
        try (Connection conn = JDBCUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, newMajorId);
            ps.setInt(2, studentId);
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public boolean deleteStudent(int studentId) throws SQLException {
        String sql = "DELETE FROM Student WHERE student_id = ?";
        try (Connection conn = JDBCUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, studentId);
            return ps.executeUpdate() > 0;
        }
    }

    @Override
    public List<Student> searchByMajorName(String majorName) throws SQLException {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT s.student_id, s.full_name, s.email, s.date_of_birth, m.major_name " +
                "FROM Student s JOIN Major m ON s.major_id = m.major_id " +
                "WHERE m.major_name LIKE ?";
        try (Connection conn = JDBCUtils.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + majorName + "%");
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Student st = new Student();
                    st.setStudentId(rs.getInt("student_id"));
                    st.setFullName(rs.getString("full_name"));
                    st.setEmail(rs.getString("email"));
                    Date dob = rs.getDate("date_of_birth");
                    if (dob != null) st.setDateOfBirth(dob.toLocalDate());
                    st.setMajorName(rs.getString("major_name"));
                    list.add(st);
                }
            }
        }
        return list;
    }
}
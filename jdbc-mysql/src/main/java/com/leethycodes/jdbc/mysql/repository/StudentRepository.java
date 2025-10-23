package com.leethycodes.jdbc.mysql.repository;

import com.leethycodes.jdbc.mysql.model.Student;

import java.util.List;

public interface StudentRepository {
    int addStudent(Student student);
    List<Student> getAllStudents();
    Student getStudentById(int id);
    int updateStudent(Student student,int id);

    int deleteStudentById(int id);
}

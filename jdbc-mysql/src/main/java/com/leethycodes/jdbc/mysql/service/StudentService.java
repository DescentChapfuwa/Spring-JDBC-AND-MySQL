package com.leethycodes.jdbc.mysql.service;


import com.leethycodes.jdbc.mysql.model.Student;

import java.util.List;

public interface StudentService {
    String addStudent(Student student);
    List<Student> getAllStudents();
    Student getStudentById(int id);
    String updateStudent(Student student,int id);

    String deleteStudent(int id);


}

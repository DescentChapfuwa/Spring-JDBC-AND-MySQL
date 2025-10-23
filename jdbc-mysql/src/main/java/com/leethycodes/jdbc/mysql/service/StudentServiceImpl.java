package com.leethycodes.jdbc.mysql.service;

import com.leethycodes.jdbc.mysql.model.Student;
import com.leethycodes.jdbc.mysql.repository.StudentRepositoryImpl;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService{

    @Autowired
    StudentRepositoryImpl repository;

    private static final Logger log = LoggerFactory.getLogger(StudentServiceImpl.class);

    @Override
    public String addStudent(Student student) {
        try{
           repository.addStudent(student);
        }catch(Exception e){
            log.error("Error adding student",e);
        }
        return "Student has been added successfully";
    }

    @Override
    public List<Student> getAllStudents() {
        return repository.getAllStudents();
    }

    @Override
    public Student getStudentById(int id) {
        return repository.getStudentById(id);
    }

    @Override
    public String updateStudent(Student student,int id) {
        try{
            repository.updateStudent(student,id);
        }catch(Exception e){
            log.error("Error updating student",e);
        }
        return "Student has been updated successfully";
    }

    @Override
    public String deleteStudent(int id) {
        try{
            repository.deleteStudentById(id);
        }catch(Exception e){
            log.error("Error adding student",e);
        }
        return "Student has been deleted successfully";
    }
}

package com.leethycodes.jdbc.mysql.repository;

import com.leethycodes.jdbc.mysql.model.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class StudentRepositoryImpl implements StudentRepository{

    @Autowired
    JdbcTemplate jdbcTemplate;

    @Override
    public int addStudent(Student student) {
        String insertQuery = "insert into students(first_name,last_name,email) values(?,?,?)";
        return jdbcTemplate.update(insertQuery,student.getFirst_name(),student.getLast_name(),student.getEmail());
    }

    @Override
    public List<Student> getAllStudents() {
        String getQuery = "select id,first_name,last_name,email from students";
        List<Student> allStudentsList = jdbcTemplate.query(getQuery,new BeanPropertyRowMapper<Student>(Student.class));
        return allStudentsList;
    }

    @Override
    public Student getStudentById(int id) {
        String getQuery = "select id,first_name,last_name,email from students where id = ?";
        Student selectedStudent = jdbcTemplate.queryForObject(getQuery,new BeanPropertyRowMapper<Student>(Student.class),id);
        return selectedStudent;
    }

    @Override
    public int updateStudent(Student student,int id) {
        String updateQuery = "update students set id = ?,first_name = ?,last_name = ?, email = ? where id  ?";
        return jdbcTemplate.update(updateQuery,student.getFirst_name(),student.getLast_name(),student.getEmail(),id);
    }

    @Override
    public int deleteStudentById(int id) {
        String deleteQuery = "delete from students where id = ?";
        return jdbcTemplate.update(deleteQuery,id);
    }
}

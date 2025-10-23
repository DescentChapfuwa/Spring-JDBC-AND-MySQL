package com.leethycodes.jdbc.mysql.controller;

import com.leethycodes.jdbc.mysql.model.Student;
import com.leethycodes.jdbc.mysql.service.StudentService;
import com.leethycodes.jdbc.mysql.service.StudentServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    StudentServiceImpl studentService;

    @PostMapping("/addStudent")
    public ResponseEntity<String> addStudent(@RequestBody Student student){
        studentService.addStudent(student);
        return ResponseEntity.ok("Saved successfully");
    }

   @GetMapping("/allStudents")
   public ResponseEntity<List<Student>> allStudents(){
        List<Student> allStudents = studentService.getAllStudents();
        return ResponseEntity.ok(allStudents);
   }

    @GetMapping("/getStudentById/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable int id){
        Student student = studentService.getStudentById(id);
        return ResponseEntity.ok(student);
    }

   @PutMapping("/updateStudent/{id}")
    public ResponseEntity<String> updateStudent(@RequestBody Student student,@PathVariable int id){
        studentService.updateStudent(student,id);
        return ResponseEntity.ok("Updated successfully");
   }

   @DeleteMapping("/deleteStudent/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable int id){
        studentService.deleteStudent(id);
        return ResponseEntity.ok("Deleted successfully");
   }
}

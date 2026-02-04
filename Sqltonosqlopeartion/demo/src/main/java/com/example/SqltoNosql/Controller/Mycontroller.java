package com.example.SqltoNosql.Controller;



import com.example.SqltoNosql.models.Student;
import com.example.SqltoNosql.repo.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*; // Use wildcard to cover Get, Post, etc.

@RestController // 1. Added this so Spring treats this as a REST Controller
@RequestMapping("/student")
public class Mycontroller {

    @Autowired
    private StudentRepository studentRepository;

    @PostMapping("/")
    public ResponseEntity<?> addStudent(@RequestBody Student student){
        // 2. You must return the saved object wrapped in a ResponseEntity
        Student save = this.studentRepository.save(student);
        return ResponseEntity.ok(save);
    }

    @GetMapping("/")
    public ResponseEntity<?> getStudents(){
        return ResponseEntity.ok(this.studentRepository.findAll());
    }
}
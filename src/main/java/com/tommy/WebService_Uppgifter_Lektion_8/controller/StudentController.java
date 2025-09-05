package com.tommy.WebService_Uppgifter_Lektion_8.controller;

import com.tommy.WebService_Uppgifter_Lektion_8.model.Student;
import com.tommy.WebService_Uppgifter_Lektion_8.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentRepository studentRepository;

    public StudentController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @PostMapping()
    public ResponseEntity<Student> createStudent(@RequestBody Student student) {

        return ResponseEntity.ok(studentRepository.save(student));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Optional<Student>> getStudentById(@PathVariable("id") Long id) {
        Optional<Student> student = studentRepository.findStudentById(id);

        if (student.isPresent()) {
            return ResponseEntity.ok(student);
        }
        return ResponseEntity.status(204).build();
    }
}

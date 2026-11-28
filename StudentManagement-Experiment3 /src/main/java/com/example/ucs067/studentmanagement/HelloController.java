package com.example.ucs067.studentmanagement;

import java.util.ArrayList;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    // Temporary in-memory storage. Data resets when the application restarts.
    private final List<Student> students = new ArrayList<>(
            List.of(
                    new Student(1, "Rahul", "rahul@example.com"),
                    new Student(2, "Priya", "priya@example.com"),
                    new Student(3, "Amit", "amit@example.com")
            )
    );

    // READ: Get all students.
    @GetMapping("/students")
    public List<Student> getStudents() {
        return students;
    }

    // CREATE: Add a student from the JSON request body.
    @PostMapping("/students")
    public Student addStudent(@RequestBody Student student) {
        students.add(student);
        return student;
    }

    // READ: Get one student by ID.
    @GetMapping("/students/{id}")
    public ResponseEntity<Student> getStudentById(@PathVariable int id) {
        for (Student student : students) {
            if (student.getId() == id) {
                return ResponseEntity.ok(student);
            }
        }
        return ResponseEntity.notFound().build();
    }

    // UPDATE: Change the name and email of an existing student.
    @PutMapping("/students/{id}")
    public ResponseEntity<Student> updateStudent(
            @PathVariable int id,
            @RequestBody Student updatedStudent) {

        for (Student student : students) {
            if (student.getId() == id) {
                student.setName(updatedStudent.getName());
                student.setEmail(updatedStudent.getEmail());
                return ResponseEntity.ok(student);
            }
        }
        return ResponseEntity.notFound().build();
    }

    // DELETE: Remove a student by ID.
    // removeIf avoids modifying the list inside an enhanced for-loop.
    @DeleteMapping("/students/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable int id) {
        boolean deleted = students.removeIf(student -> student.getId() == id);

        if (deleted) {
            return ResponseEntity.ok("Student deleted successfully");
        }
        return ResponseEntity.notFound().build();
    }
}

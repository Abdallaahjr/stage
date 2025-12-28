package tn.esprit.spring.stage.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tn.esprit.spring.stage.Entity.Student;
import tn.esprit.spring.stage.Service.StudentService;

import java.util.List;
import java.util.Optional;


    @RestController
    @RequestMapping("/students")
    public class StudentController {
        @Autowired
        private StudentService studentService;

        @PostMapping("/add-student")
        public Student createStudent(@RequestBody Student student) {
            return studentService.createStudent(student);
        }

        @GetMapping("/get-students")
        public List<Student> getAllStudents() {
            return studentService.getAllStudents();
        }

        @GetMapping("/get-student/{id}")
        public ResponseEntity<Student> getStudentById(@PathVariable Long id) {
            Optional<Student> student = studentService.getStudentById(id);

            if (student.isPresent()) {
                return ResponseEntity.ok(student.get());
            } else {
                return ResponseEntity.notFound().build();
            }
        }

        @PutMapping("/put-student/{id}")
        public ResponseEntity<Student> updateStudent(
                @PathVariable Long id,
                @RequestBody Student studentDetails) {

            Optional<Student> optionalStudent = studentService.getStudentById(id);

            if (optionalStudent.isPresent()) {
                Student existingStudent = optionalStudent.get();
                existingStudent.setFirstName(studentDetails.getFirstName());
                existingStudent.setLastName(studentDetails.getLastName());
                existingStudent.setEmail(studentDetails.getEmail());

                existingStudent.setPhonenumber(studentDetails.getPhonenumber());

                Student updatedStudent = studentService.updateStudent(existingStudent);
                return ResponseEntity.ok(updatedStudent);
            } else {
                return ResponseEntity.notFound().build();
            }
        }

        @DeleteMapping("/delete-student/{id}")
        public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
            if (studentService.getStudentById(id).isPresent()) {
                studentService.deleteStudent(id);
                return ResponseEntity.noContent().build();
            } else {
                return ResponseEntity.notFound().build();
            }
        }
    }


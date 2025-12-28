package tn.esprit.spring.stage.Service;

import tn.esprit.spring.stage.Entity.Student;

import java.util.List;
import java.util.Optional;
import java.util.List;
import java.util.Optional;
public interface StudentService {


        Student createStudent(Student student);

        List<Student> getAllStudents();

        Optional<Student> getStudentById(Long id);

        Student updateStudent(Student student);

        void deleteStudent(Long id);
    }



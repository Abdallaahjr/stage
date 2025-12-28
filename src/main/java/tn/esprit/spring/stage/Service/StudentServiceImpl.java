package tn.esprit.spring.stage.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import tn.esprit.spring.stage.Entity.Student;
import tn.esprit.spring.stage.Repository.StudentRepository;

import java.util.List;
import java.util.Optional;


    @Service
    public class StudentServiceImpl implements StudentService {

        private final StudentRepository studentRepository;

        @Autowired
        public StudentServiceImpl(StudentRepository studentRepository) {
            this.studentRepository = studentRepository;
        }

        @Override
        public Student createStudent(Student student) {
            return studentRepository.save(student);
        }

        @Override
        public List<Student> getAllStudents() {
            return studentRepository.findAll();
        }

        @Override
        public Optional<Student> getStudentById(Long id) {
            return studentRepository.findById(id);
        }

        @Override
        public Student updateStudent(Student student) {
            return studentRepository.save(student);
        }

        @Override
        public void deleteStudent(Long id) {
            studentRepository.deleteById(id);
        }
    }


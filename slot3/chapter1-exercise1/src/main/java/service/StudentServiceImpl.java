package service;

import Pojo.Student;
import repository.StudentRepository;
import repository.StudentRepositoryImpl;

import java.util.List;

public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;

    public StudentServiceImpl() {
        this.studentRepository = new StudentRepositoryImpl();
    }

    @Override
    public void save(Student student) {

        if (student == null) {
            throw new IllegalArgumentException("Student không được null");
        }
        if (student.getEmail() == null || student.getEmail().trim().isEmpty()) {
            throw new IllegalArgumentException("Email của Student không được để trống");
        }
        if (student.getPassword() == null || student.getPassword().trim().isEmpty()) {
            throw new IllegalArgumentException("Password không được để trống");
        }

        studentRepository.save(student);
    }

    @Override
    public Student findById(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("ID không được null");
        }
        return studentRepository.findById(id);
    }

    @Override
    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    @Override
    public void update(Student student) {
        if (student == null || student.getId() == null) {
            throw new IllegalArgumentException("Student và ID không được null để update");
        }
        studentRepository.update(student);
    }

    @Override
    public void delete(Long id) {
        if (id == null) {
            throw new IllegalArgumentException("ID không được null");
        }
        studentRepository.delete(id);
    }
}

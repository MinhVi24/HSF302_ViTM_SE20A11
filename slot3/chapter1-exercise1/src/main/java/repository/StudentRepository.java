package repository;

import Pojo.Student;

import java.util.List;

public interface StudentRepository {
    void save(Student student);

    Student findById(Long id);

    List<Student> findAll();

    void update(Student student);

    void delete(Long id);
}

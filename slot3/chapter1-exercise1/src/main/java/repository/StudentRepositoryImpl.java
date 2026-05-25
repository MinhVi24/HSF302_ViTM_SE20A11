package repository;

import Pojo.Student;
import dao.StudentDAO;

import java.util.List;

public class StudentRepositoryImpl implements StudentRepository {

    private final StudentDAO studentDAO;

    public StudentRepositoryImpl() {
        this.studentDAO = new StudentDAO();
    }

    @Override
    public void save(Student student) {
        studentDAO.save(student);
    }

    @Override
    public Student findById(Long id) {
        return studentDAO.findById(id);
    }

    @Override
    public List<Student> findAll() {
        return studentDAO.findAll();
    }

    @Override
    public void update(Student student) {
        studentDAO.update(student);
    }

    @Override
    public void delete(Long id) {
        studentDAO.delete(id);
    }
}

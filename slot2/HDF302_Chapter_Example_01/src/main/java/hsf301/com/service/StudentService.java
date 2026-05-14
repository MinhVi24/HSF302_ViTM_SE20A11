package hsf301.com.service;

import hsf301.com.entity.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class StudentService implements IStudentService {

    @PersistenceContext
    private EntityManager em;

    @Override
    @Transactional
    public void createStudent(String name, String email, int age) {
        Student s = new Student(name, email, age);
        em.persist(s);    
        System.out.println("Saved with ID = " + s.getId());
    }

    @Override
    @Transactional(readOnly = true)
    public void printAll() {
        em.createQuery("SELECT s FROM Student s", Student.class)
                .getResultList()
                .forEach(System.out::println);
    }

    @Override
    @Transactional
    public Student updateStudent(Long id, String newName, String newEmail, int newAge) {
        Student student = em.find(Student.class, id);
        if (student != null) {
            student.setName(newName);
            student.setEmail(newEmail);
            student.setAge(newAge);
            em.merge(student);
            System.out.println("Updated Student ID = " + id);
        } else {
            System.out.println("Student with ID = " + id + " not found!");
        }
        return student;
    }
}

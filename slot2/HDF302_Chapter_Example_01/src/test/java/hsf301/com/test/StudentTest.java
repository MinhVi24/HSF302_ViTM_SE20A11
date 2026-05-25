package hsf301.com.test;

import hsf301.com.entity.Student;
import hsf301.com.Main;
import hsf301.com.service.StudentService;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest(classes = Main.class)
@Transactional
public class StudentTest {

    @Autowired
    private StudentService studentService;

    @PersistenceContext
    private EntityManager entityManager;

    @Test
    public void testCreateAndRetrieveStudentFromDatabase() {
       
        studentService.createStudent("Test Student", "test@fpt.edu.vn", 25);
        entityManager.flush();
        entityManager.clear();

      
        Student retrievedStudent = entityManager.createQuery("SELECT s FROM Student s WHERE s.email = :email", Student.class)
                .setParameter("email", "test@fpt.edu.vn")
                .getSingleResult();

        assertNotNull(retrievedStudent, "Student should exist in database");
        assertEquals("Test Student", retrievedStudent.getName());
        assertEquals("test@fpt.edu.vn", retrievedStudent.getEmail());
        assertEquals(25, retrievedStudent.getAge());
    }

    @Test
    public void testUpdateStudent() {
       
        studentService.createStudent("Old Name", "old@fpt.edu.vn", 20);
        entityManager.flush();
        entityManager.clear();

        
        Student initialStudent = entityManager.createQuery("SELECT s FROM Student s WHERE s.email = :email", Student.class)
                .setParameter("email", "old@fpt.edu.vn")
                .getSingleResult();
        Long targetId = initialStudent.getId();

       
        studentService.updateStudent(targetId, "Updated Name", "updated@fpt.edu.vn", 99);
        entityManager.flush();
        entityManager.clear();

       
        Student retrievedStudent = entityManager.find(Student.class, targetId);

        assertNotNull(retrievedStudent, "Student should exist in database");
        assertEquals("Updated Name", retrievedStudent.getName());
        assertEquals("updated@fpt.edu.vn", retrievedStudent.getEmail());
        assertEquals(99, retrievedStudent.getAge());
    }






}

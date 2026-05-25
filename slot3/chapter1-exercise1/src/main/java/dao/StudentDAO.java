package dao;

import Pojo.Student;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.List;

public class StudentDAO {

    // EntityManagerFactory được tạo một lần duy nhất cho toàn bộ ứng dụng
    private EntityManagerFactory emf;

    public StudentDAO() {
        
        emf = Persistence.createEntityManagerFactory("hsf302-chapter1");
    }

    // Thêm mới một Student
    public void save(Student student) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.persist(student);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    
    public Student findById(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            return em.find(Student.class, id);
        } finally {
            em.close();
        }
    }

    // Lấy toàn bộ danh sách Student
    public List<Student> findAll() {
        EntityManager em = emf.createEntityManager();
        try {
            // Lưu ý: "Student" trong câu query là tên Entity Class, không phải tên bảng DB
            return em.createQuery("SELECT s FROM Student s", Student.class).getResultList();
        } finally {
            em.close();
        }
    }

    // Cập nhật thông tin Student
    public void update(Student student) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            em.merge(student);
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    // Xóa Student theo ID
    public void delete(Long id) {
        EntityManager em = emf.createEntityManager();
        try {
            em.getTransaction().begin();
            Student student = em.find(Student.class, id);
            if (student != null) {
                em.remove(student);
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            em.close();
        }
    }

    // Đóng Factory khi ứng dụng tắt (tùy chọn nhưng khuyến khích)
    public void close() {
        if (emf != null && emf.isOpen()) {
            emf.close();
        }
    }
}

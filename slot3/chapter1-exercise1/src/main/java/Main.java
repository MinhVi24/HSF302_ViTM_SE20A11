import Pojo.Student;
import service.StudentService;
import service.StudentServiceImpl;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        StudentService studentService = new StudentServiceImpl();

        System.out.println("--- 1.Tạo Student ---");
        Student newStudent = new Student();
        newStudent.setEmail("vin@fpt.com");
        newStudent.setPassword("pass123");
        newStudent.setFirstName("Nguyen");
        newStudent.setLastName("Vi");
        newStudent.setMarks(8);

        studentService.save(newStudent);
        System.out.println("Đã lưu thành công với ID: " + newStudent.getId());


        System.out.println("\n--- 2. Tìm kiếm Student ---");
        Student foundStudent = studentService.findById(newStudent.getId());
        if (foundStudent != null) {
            System.out.println("Tìm thấy: " + foundStudent.getFirstName() + " " + foundStudent.getLastName() +
                    ", Email: " + foundStudent.getEmail());
        }


        System.out.println("\n--- 3. Cập nhật Studen ---");
        if (foundStudent != null) {
            foundStudent.setMarks(10);
            studentService.update(foundStudent);

            Student updatedStudent = studentService.findById(foundStudent.getId());
            System.out.println("Điểm sau khi cập nhật : " + updatedStudent.getMarks());
        }

        System.out.println("\n--- 4.danh sách---");
        List<Student> students = studentService.findAll();
        for (Student s : students) {
            System.out.println("ID: " + s.getId() + " - " + s.getFirstName() + " " + s.getLastName());
        }


        System.out.println("\n--- 5. Delete ---");

        System.out.println("\nHoàn Thành");
    }
}

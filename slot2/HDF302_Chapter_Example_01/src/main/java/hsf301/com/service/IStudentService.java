package hsf301.com.service;

public interface IStudentService {
    void createStudent(String name, String email, int age);
    void printAll();
    hsf301.com.entity.Student updateStudent(Long id, String newName, String newEmail, int newAge);
}

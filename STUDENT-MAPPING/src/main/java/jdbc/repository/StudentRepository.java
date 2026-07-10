package jdbc.repository;

import jdbc.dto.StudentDTO;
import jdbc.entity.Course;
import jdbc.entity.Student;

import java.util.List;

public interface StudentRepository {

    void saveStudent(Student student);

    Student findStudent(int studentId);

    Student findStudentWithCourses(int studentId);

    void updateStudent(Student student);

    void deleteStudent(int studentId);

    void addCourse(int studentId, Course course);

    void updateCourseDetails(int studentId, int courseId, String duration);

    void deleteCourse(int studentId, int courseId);
    //List<StudentDTO> findAllStudents();
}
package jdbc.service;

import jdbc.dto.CourseDTO;
import jdbc.dto.StudentDTO;
import jdbc.entity.Student;

import java.util.List;

public interface StudentService {

    void saveStudent(StudentDTO studentDTO);

    StudentDTO findStudent(int studentId);

    StudentDTO findStudentWithCourses(int studentId);

    void deleteStudent(int studentId);

    void addCourse(int studentId, CourseDTO courseDTO);

    void deleteCourse(int studentId, int courseId);

    void updateCourseDetails(int studentId, int courseId, String duration);
    //List<Student> findAllStudents();
}
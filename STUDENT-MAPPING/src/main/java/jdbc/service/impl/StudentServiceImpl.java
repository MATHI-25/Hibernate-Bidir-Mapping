package jdbc.service.impl;

import java.util.List;
import java.util.Objects;

import jdbc.dto.CourseDTO;
import jdbc.dto.StudentDTO;
import jdbc.entity.Course;
import jdbc.entity.Student;
import jdbc.exception.StudentNotFoundException;
import jdbc.repository.StudentRepository;
import jdbc.repository.impl.StudentRepositoryImpl;
import jdbc.service.StudentService;
import jdbc.util.MapperUtil;

public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository = new StudentRepositoryImpl();

    @Override
    public void saveStudent(StudentDTO studentDTO) {
        Student student = MapperUtil.mapToStudentEntity(studentDTO);
        studentRepository.saveStudent(student);
    }
    @Override
    public StudentDTO findStudent(int studentId) {
        Student student = studentRepository.findStudent(studentId);
        if (Objects.isNull(student)) {
            throw new StudentNotFoundException("Student not found with id : " + studentId);
        }
        return MapperUtil.mapToStudentDTO(student);
    }

    @Override
    public StudentDTO findStudentWithCourses(int studentId) {
        Student student = studentRepository.findStudentWithCourses(studentId);
        if (Objects.isNull(student)) {
            throw new StudentNotFoundException("Student not found with id : " + studentId);
        }
        return MapperUtil.mapToStudentDTO(student);
    }
    @Override
    public void updateCourseDetails(int studentId, int courseId, String duration) {
        Student student = studentRepository.findStudent(studentId);
        if (Objects.isNull(student)) {
            throw new StudentNotFoundException("Student not found with id : " + studentId);
        }
        studentRepository.updateCourseDetails(studentId, courseId, duration);
    }

    /*@Override
    public List<StudentDTO> findAllStudents() {
        return studentRepository.findAllStudents()
                .stream()
                .map(MapperUtil::mapToStudentDTO)
                .toList();
    }*/

    @Override
    public void deleteStudent(int studentId) {
        Student student = studentRepository.findStudent(studentId);
        if (Objects.isNull(student)) {
            throw new StudentNotFoundException("Student not found with id : " + studentId);
        }
        studentRepository.deleteStudent(studentId);
    }
    @Override
    public void addCourse(int studentId, CourseDTO courseDTO) {
        Student student = studentRepository.findStudent(studentId);
        if (Objects.isNull(student)) {
            throw new StudentNotFoundException("Student not found with id : " + studentId);
        }
        Course course = MapperUtil.mapToCourseEntity(courseDTO);
        studentRepository.addCourse(studentId, course);
    }
    @Override
    public void deleteCourse(int studentId, int courseId) {
        Student student = studentRepository.findStudent(studentId);
        if (Objects.isNull(student)) {
            throw new StudentNotFoundException("Student not found with id : " + studentId);
        }
        studentRepository.deleteCourse(studentId, courseId);
    }
}
package jdbc.service.impl;

import java.util.Objects;

import jdbc.dto.CourseDTO;
import jdbc.entity.Course;
import jdbc.entity.Student;
import jdbc.exception.CourseNotFoundException;
import jdbc.exception.StudentNotFoundException;
import jdbc.repository.CourseRepository;
import jdbc.repository.StudentRepository;
import jdbc.repository.impl.CourseRepositoryImpl;
import jdbc.repository.impl.StudentRepositoryImpl;
import jdbc.service.CourseService;
import jdbc.util.MapperUtil;

public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository = new CourseRepositoryImpl();
    private final StudentRepository studentRepository = new StudentRepositoryImpl();

    @Override
    public void saveCourse(int studentId, CourseDTO courseDTO) {

        Student student = studentRepository.findStudent(studentId);

        if (Objects.isNull(student)) {
            throw new StudentNotFoundException("Student not found with id : " + studentId);
        }

        Course course = MapperUtil.mapToCourseEntity(courseDTO);
        course.setStudent(student);

        courseRepository.saveCourse(course);
    }

    @Override
    public CourseDTO findCourse(int courseId) {

        Course course = courseRepository.findCourse(courseId);

        if (Objects.isNull(course)) {
            throw new CourseNotFoundException("Course not found with id : " + courseId);
        }

        return MapperUtil.mapToCourseDTO(course);
    }

    @Override
    public void updateCourse(CourseDTO courseDTO) {

        Course course = courseRepository.findCourse(courseDTO.getId());

        if (Objects.isNull(course)) {
            throw new CourseNotFoundException("Course not found with id : " + courseDTO.getId());
        }

        course.setCourseName(courseDTO.getCourseName());
        course.setDuration(courseDTO.getDuration());

        courseRepository.updateCourse(course);
    }

    @Override
    public void deleteCourse(int courseId) {

        Course course = courseRepository.findCourse(courseId);

        if (Objects.isNull(course)) {
            throw new CourseNotFoundException("Course not found with id : " + courseId);
        }

        courseRepository.deleteCourse(courseId);
    }
}
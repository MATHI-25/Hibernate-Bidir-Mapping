package jdbc.util;

import java.util.ArrayList;
import java.util.List;

import jdbc.dto.CourseDTO;
import jdbc.dto.StudentDTO;
import jdbc.entity.Course;
import jdbc.entity.Student;

public class MapperUtil {
    public static Student mapToStudentEntity(StudentDTO studentDTO) {

        if (studentDTO == null) {
            return null;
        }

        Student student = new Student();

        student.setId(studentDTO.getId());
        student.setFirstName(studentDTO.getFirstName());
        student.setLastName(studentDTO.getLastName());
        student.setGender(studentDTO.getGender());
        student.setCity(studentDTO.getCity());
        student.setState(studentDTO.getState());
        student.setMobileNumber(studentDTO.getMobileNumber());
        student.setEmailId(studentDTO.getEmailId());

        List<Course> courseList = new ArrayList<>();

        if (studentDTO.getCourseDTOList() != null) {

            for (CourseDTO courseDTO : studentDTO.getCourseDTOList()) {

                Course course = new Course();

                course.setId(courseDTO.getId());
                course.setCourseName(courseDTO.getCourseName());
                course.setDuration(courseDTO.getDuration());
                course.setStudent(student); // ManyToOne mapping

                courseList.add(course);
            }
        }

        student.setCourseList(courseList);

        return student;
    }
    public static StudentDTO mapToStudentDTO(Student student) {

        if (student == null) {
            return null;
        }

        StudentDTO studentDTO = new StudentDTO();

        studentDTO.setId(student.getId());
        studentDTO.setFirstName(student.getFirstName());
        studentDTO.setLastName(student.getLastName());
        studentDTO.setGender(student.getGender());
        studentDTO.setCity(student.getCity());
        studentDTO.setState(student.getState());
        studentDTO.setMobileNumber(student.getMobileNumber());
        studentDTO.setEmailId(student.getEmailId());

        List<CourseDTO> courseDTOList = new ArrayList<>();

        if (student.getCourseList() != null) {

            for (Course course : student.getCourseList()) {

                CourseDTO courseDTO = new CourseDTO();

                courseDTO.setId(course.getId());
                courseDTO.setCourseName(course.getCourseName());
                courseDTO.setDuration(course.getDuration());

                if (course.getStudent() != null) {
                    courseDTO.setStudentId(course.getStudent().getId());
                }

                courseDTOList.add(courseDTO);
            }
        }

        studentDTO.setCourseDTOList(courseDTOList);

        return studentDTO;
    }
    public static Course mapToCourseEntity(CourseDTO courseDTO) {

        if (courseDTO == null) {
            return null;
        }

        Course course = new Course();

        course.setId(courseDTO.getId());
        course.setCourseName(courseDTO.getCourseName());
        course.setDuration(courseDTO.getDuration());

        return course;
    }
    public static CourseDTO mapToCourseDTO(Course course) {

        if (course == null) {
            return null;
        }

        CourseDTO courseDTO = new CourseDTO();

        courseDTO.setId(course.getId());
        courseDTO.setCourseName(course.getCourseName());
        courseDTO.setDuration(course.getDuration());

        if (course.getStudent() != null) {
            courseDTO.setStudentId(course.getStudent().getId());
        }

        return courseDTO;
    }

}
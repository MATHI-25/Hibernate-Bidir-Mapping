package jdbc.service;

import jdbc.dto.CourseDTO;

public interface CourseService {

    void saveCourse(int studentId, CourseDTO courseDTO);

    CourseDTO findCourse(int courseId);

    void updateCourse(CourseDTO courseDTO);

    void deleteCourse(int courseId);

}
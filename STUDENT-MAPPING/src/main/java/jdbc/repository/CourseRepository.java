package jdbc.repository;

import java.util.List;

import jdbc.entity.Course;

public interface CourseRepository {

    void saveCourse(Course course);

    Course findCourse(int courseId);

    List<Course> findAllCourses();

    void updateCourse(Course course);

    void deleteCourse(int courseId);

}
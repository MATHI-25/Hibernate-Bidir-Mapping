package jdbc.dto;

import jdbc.enums.Course;
import lombok.Data;

@Data
public class CourseDTO {

    private int id;
    private String courseName;
    private String duration;
    private Course course;
    // Many Courses One Student
    private int studentId;

}
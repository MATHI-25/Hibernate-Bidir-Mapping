package jdbc.dto;

import java.util.List;

import jdbc.enums.Gender;
import lombok.Data;

@Data
public class StudentDTO {

    private int id;
    private String firstName;
    private String lastName;
    private Gender gender;
    private String city;
    private String state;
    private String mobileNumber;
    private String emailId;
    // One Student Many Courses
    private List<CourseDTO> courseDTOList;

}
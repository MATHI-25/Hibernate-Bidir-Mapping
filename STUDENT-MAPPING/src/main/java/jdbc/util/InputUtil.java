package jdbc.util;

import java.util.Arrays;
import java.util.Scanner;

import jdbc.dto.CourseDTO;
import jdbc.dto.StudentDTO;
import jdbc.enums.Course;
import jdbc.enums.Gender;

public class InputUtil {

    private InputUtil() {

    }

    public static int acceptMenuOption(Scanner scanner) {

        System.out.println("Press 1 to add new student.");
        System.out.println("Press 2 to fetch student details.");
        System.out.println("Press 3 to update course details.");
        System.out.println("Press 4 to delete student details.");
        System.out.println("Press 5 to fetch course details.");
        System.out.println("Press 6 to add new course.");
        System.out.println("Press 7 to delete course details.");
        System.out.println("Press 8 to Fetch all students");

        int menuOption = scanner.nextInt();

        if (menuOption >= 1 && menuOption <= 7) {
            return menuOption;
        } else {
            return acceptMenuOption(scanner);
        }
    }

    public static boolean wantToContinue(Scanner scanner) {

        System.out.println("Press Y to continue and N to exit.");

        char choice = scanner.next().toUpperCase().charAt(0);

        return choice == 'Y';
    }

    public static StudentDTO acceptStudentDetailsToSave(Scanner scanner) {

        System.out.println("Enter first name of student:");
        String firstName = scanner.next();

        System.out.println("Enter last name of student:");
        String lastName = scanner.next();

        System.out.println("Enter gender of student : " + Arrays.asList(Gender.values()));
        String gender = scanner.next().toUpperCase();

        System.out.println("Enter city:");
        String city = scanner.next();

        System.out.println("Enter state:");
        String state = scanner.next();

        System.out.println("Enter mobile number:");
        String mobileNumber = scanner.next();

        System.out.println("Enter email id:");
        String emailId = scanner.next();

        try {

            StudentDTO studentDTO = new StudentDTO();

            studentDTO.setFirstName(firstName);
            studentDTO.setLastName(lastName);
            studentDTO.setGender(Gender.valueOf(gender));
            studentDTO.setCity(city);
            studentDTO.setState(state);
            studentDTO.setMobileNumber(mobileNumber);
            studentDTO.setEmailId(emailId);

            return studentDTO;

        } catch (Exception exception) {

            System.out.println(exception.getMessage());

            return acceptStudentDetailsToSave(scanner);
        }
    }

    public static CourseDTO acceptCourseDetailsToSave(Scanner scanner) {

        System.out.println("Enter Course : " + Arrays.asList(Course.values()));
        String courseName = scanner.next().toUpperCase();

        System.out.println("Enter course duration:");
        String duration = scanner.next();

        try {

            CourseDTO courseDTO = new CourseDTO();

            courseDTO.setCourseName(String.valueOf(Course.valueOf(courseName)));
            courseDTO.setDuration(duration);

            return courseDTO;

        } catch (Exception exception) {

            System.out.println(exception.getMessage());

            return acceptCourseDetailsToSave(scanner);
        }
    }

    public static String acceptCourseDetailsToUpdate(Scanner scanner) {

        System.out.println("Enter updated course duration:");

        return scanner.next();
    }

    public static int acceptStudentIdToOperate(Scanner scanner) {

        System.out.println("Enter student id:");

        return scanner.nextInt();
    }

    public static int acceptCourseIdToOperate(Scanner scanner) {

        System.out.println("Enter course id:");

        return scanner.nextInt();
    }
}
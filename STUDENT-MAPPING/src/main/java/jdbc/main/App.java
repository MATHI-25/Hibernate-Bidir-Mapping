package jdbc.main;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import jdbc.dto.CourseDTO;
import jdbc.dto.StudentDTO;
import jdbc.service.CourseService;
import jdbc.service.StudentService;
import jdbc.service.impl.CourseServiceImpl;
import jdbc.service.impl.StudentServiceImpl;
import jdbc.util.InputUtil;

public class App {

    public static void main(String[] args) {
        App app = new App();
        app.run();
    }
    public void run() {
        StudentService studentService = new StudentServiceImpl();
        CourseService courseService = new CourseServiceImpl();
        try (Scanner scanner = new Scanner(System.in)) {
            do {
                System.out.println("Welcome to Student Management System");
                int menuOption = InputUtil.acceptMenuOption(scanner);
                switch (menuOption) {
                    case 1:
                        StudentDTO studentDTO = InputUtil.acceptStudentDetailsToSave(scanner);
                        CourseDTO courseDTO = InputUtil.acceptCourseDetailsToSave(scanner);
                        List<CourseDTO> courseDTOList = new ArrayList<>();
                        courseDTOList.add(courseDTO);
                        studentDTO.setCourseDTOList(courseDTOList);
                        studentService.saveStudent(studentDTO);
                        System.out.println("Student has been saved successfully.");
                        break;
                    case 2:
                        int studentId = InputUtil.acceptStudentIdToOperate(scanner);
                        studentDTO = studentService.findStudent(studentId);
                        System.out.println("Student has been fetched successfully.");
                        System.out.println(studentDTO);
                        studentDTO = studentService.findStudentWithCourses(studentId);
                        System.out.println("Student with courses has been fetched successfully.");
                        System.out.println(studentDTO);
                        break;
                    case 3:
                        studentId = InputUtil.acceptStudentIdToOperate(scanner);
                        int courseId = InputUtil.acceptCourseIdToOperate(scanner);
                        String duration = InputUtil.acceptCourseDetailsToUpdate(scanner);
                        studentService.updateCourseDetails(studentId, courseId, duration);
                        System.out.println("Course details have been updated successfully.");
                        break;
                    case 4:
                        studentId = InputUtil.acceptStudentIdToOperate(scanner);
                        studentService.deleteStudent(studentId);
                        System.out.println("Student has been deleted successfully.");
                        break;
                    case 5:
                        courseId = InputUtil.acceptCourseIdToOperate(scanner);
                        courseDTO = courseService.findCourse(courseId);
                        System.out.println("Course has been fetched successfully.");
                        System.out.println(courseDTO);
                        break;
                    case 6:
                        studentId = InputUtil.acceptStudentIdToOperate(scanner);
                        courseDTO = InputUtil.acceptCourseDetailsToSave(scanner);
                        studentService.addCourse(studentId, courseDTO);
                        System.out.println("Course has been added successfully.");
                        break;
                    case 7:
                        studentId = InputUtil.acceptStudentIdToOperate(scanner);
                        courseId = InputUtil.acceptCourseIdToOperate(scanner);
                        studentService.deleteCourse(studentId, courseId);
                        System.out.println("Course has been deleted successfully.");
                        break;
                    /*case 8:
                        List<StudentDTO> studentDTOList = studentService.findAllStudents();
                        studentDTOList.forEach(System.out::println);
                        System.out.println("All students fetched successfully.");
                        break; */
                    default:
                        System.out.println("Invalid option entered.");
                }
            } while (InputUtil.wantToContinue(scanner));
        } catch (Exception exception) {
            System.out.println(exception.getMessage());
        }
    }
}
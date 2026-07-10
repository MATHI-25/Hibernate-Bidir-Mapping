package jdbc.repository.impl;

import jdbc.dto.StudentDTO;
import org.hibernate.Hibernate;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import jdbc.config.DatabaseConfig;
import jdbc.entity.Course;
import jdbc.entity.Student;
import jdbc.repository.StudentRepository;

import java.util.List;

public class StudentRepositoryImpl implements StudentRepository {

    private final SessionFactory sessionFactory = DatabaseConfig.getSessionFactory();

    @Override
    public void saveStudent(Student student) {
        try (Session session = sessionFactory.openSession()) {
            Transaction tx = session.beginTransaction();
            session.persist(student);
            tx.commit();
        }
    }
    @Override
    public Student findStudent(int studentId) {
        try (Session session = sessionFactory.openSession()) {
            return session.find(Student.class, studentId);
        }
    }
    @Override
    public Student findStudentWithCourses(int studentId) {
        try (Session session = sessionFactory.openSession()) {
            Student student = session.find(Student.class, studentId);
            if (student != null) {
                Hibernate.initialize(student.getCourseList());
            }
            return student;
        }
    }
    @Override
    public void updateStudent(Student student) {
        try (Session session = sessionFactory.openSession()) {
            Transaction tx = session.beginTransaction();
            session.merge(student);
            tx.commit();
        }
    }
    @Override
    public void deleteStudent(int studentId) {
        try (Session session = sessionFactory.openSession()) {
            Transaction tx = session.beginTransaction();
            Student student = session.find(Student.class, studentId);
            if (student != null) {
                session.remove(student);
            }
            tx.commit();
        }
    }
    @Override
    public void addCourse(int studentId, Course course) {
        try (Session session = sessionFactory.openSession()) {
            Transaction tx = session.beginTransaction();
            Student student = session.find(Student.class, studentId);
            if (student != null) {
                course.setStudent(student);
                student.getCourseList().add(course);
                session.merge(student);
            }
            tx.commit();
        }
    }

    @Override
    public void updateCourseDetails(int studentId, int courseId, String duration) {
        try (Session session = sessionFactory.openSession()) {
            Transaction tx = session.beginTransaction();
            Student student = session.find(Student.class, studentId);
            if (student != null) {
                student.getCourseList()
                        .stream()
                        .filter(course -> course.getId() == courseId)
                        .findFirst()
                        .ifPresent(course -> course.setDuration(duration));
                session.merge(student);
            }
            tx.commit();
        }
    }
    @Override
    public void deleteCourse(int studentId, int courseId) {
        try (Session session = sessionFactory.openSession()) {
            Transaction tx = session.beginTransaction();
            Student student = session.find(Student.class, studentId);
            if (student != null) {
                student.getCourseList()
                        .removeIf(course -> course.getId() == courseId);
                session.merge(student);
            }
            tx.commit();
        }
    }

   /* @Override
    public List<StudentDTO> findAllStudents() {
        String hql = "SELECT o FROM Student o";
        try (Session session = sessionFactory.openSession()){
            return session.createSelectionQuery(hql, Student.class)
                    .getResultList();

        }

    }*/
}

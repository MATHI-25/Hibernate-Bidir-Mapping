package jdbc.repository.impl;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import jdbc.config.DatabaseConfig;
import jdbc.entity.Course;
import jdbc.repository.CourseRepository;

public class CourseRepositoryImpl implements CourseRepository {
    private final SessionFactory sessionFactory = DatabaseConfig.getSessionFactory();
    @Override
    public void saveCourse(Course course) {
        try (Session session = sessionFactory.openSession()) {
            Transaction tx = session.beginTransaction();
            session.persist(course);
            tx.commit();
        }
    }
    @Override
    public Course findCourse(int courseId) {
        try (Session session = sessionFactory.openSession()) {
            return session.find(Course.class, courseId);
        }
    }
    @Override
    public List<Course> findAllCourses() {
        try (Session session = sessionFactory.openSession()) {
            return session.createQuery("FROM Course", Course.class).getResultList();
        }
    }
    @Override
    public void updateCourse(Course course) {
        try (Session session = sessionFactory.openSession()) {
            Transaction tx = session.beginTransaction();
            session.merge(course);
            tx.commit();
        }
    }
    @Override
    public void deleteCourse(int courseId) {
        try (Session session = sessionFactory.openSession()) {
            Transaction tx = session.beginTransaction();
            Course course = session.find(Course.class, courseId);
            if (course != null) {
                session.remove(course);
            }
            tx.commit();
        }
    }

}
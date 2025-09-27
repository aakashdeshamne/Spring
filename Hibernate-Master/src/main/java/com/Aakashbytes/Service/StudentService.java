package com.Aakashbytes.Service;

import com.Aakashbytes.Entity.Student;
import com.Aakashbytes.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import com.Aakashbytes.Service.BookService;

public class StudentService {
    SessionFactory sessionFactory= HibernateUtil.getSessionFactory();
    //save student
    public void saveStudent(Student student){
        try(Session session=sessionFactory.openSession()){
            session.beginTransaction();
            session.persist(student);
            session.getTransaction().commit();
        }catch (Exception e){
            e.printStackTrace();
        }
    }
    //get student by id
    public Student getStudentById(long id){
        Student student=null;
        try(Session session=sessionFactory.openSession()){
            session.beginTransaction();
            student=session.find(Student.class,id);
            session.getTransaction().commit();
        }
        catch (Exception e){
            e.printStackTrace();
        }
        return student;
    }

    //update Student
    public void updateStudent(Student student,Long id){
        try(Session session=sessionFactory.openSession()){
            session.beginTransaction();
            Student respectivestudent=session.find(Student.class,id);
            respectivestudent.setFirstName(student.getFirstName());
            respectivestudent.setLastName(student.getLastName());
            respectivestudent.setEmail(student.getEmail());
            session.getTransaction().commit();
        }catch (Exception e){
            e.printStackTrace();
        }
    }
    //delete student
    public void deleteStudent(long id){
        try(Session session=sessionFactory.openSession()){
            session.beginTransaction();
            Student student=session.find(Student.class,id);
            if(student!=null){
                session.remove(student);
            }
            session.getTransaction().commit();
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    // Add book to student
    public void addBookToStudent(long studentId, long bookId) {
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            Student student = session.find(Student.class, studentId);
            if (student != null) {
                BookService booksService = new BookService();
                var book = booksService.getBookById((int) bookId);
                if (book != null) {
                    student.addBook(book);
                    session.persist(student);
                }
            }
            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //remove book from student
    public void removeBookFromStudent(long studentId, long bookId) {
        try (Session session = sessionFactory.openSession()) {
            session.beginTransaction();
            Student student = session.find(Student.class, studentId);
            if (student != null) {
                BookService booksService = new BookService();
                var book = booksService.getBookById((int) bookId);
                if (book != null) {
                    student.removeBook(book);
                    session.persist(student);
                }
            }
            session.getTransaction().commit();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

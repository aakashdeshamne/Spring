package com.Aakashbytes.Service;

import com.Aakashbytes.Entity.Books;
import com.Aakashbytes.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

public class BookService {
    SessionFactory sessionFactory= HibernateUtil.getSessionFactory();

    public void saveBook(Books book){
        try(Session session=sessionFactory.openSession()){
            session.beginTransaction();
            session.persist(book);
            session.getTransaction().commit();
        }catch (Exception e){
            e.printStackTrace();
        }
    }

    //get book by id
    public Books getBookById(int id){
        Books book=null;
        try(Session session=sessionFactory.openSession()){
            session.beginTransaction();
            book=session.find(Books.class,id);
            session.getTransaction().commit();
        }catch (Exception e){
            e.printStackTrace();
        }
        return book;
    }

    //update book
    public void updateBook(Books book,int id){
        try(Session session=sessionFactory.openSession()){
            session.beginTransaction();
            Books respectivestudent=session.find(Books.class,id);
            respectivestudent.setTitle(book.getTitle());
            respectivestudent.setAuthor(book.getAuthor());
            session.getTransaction().commit();
        }catch (Exception e){
            e.printStackTrace();
        }
    }
    //delete book
    public void deleteBook(int id){
        try(Session session=sessionFactory.openSession()){
            session.beginTransaction();
            Books book=session.find(Books.class,id);
            if(book!=null){
                session.remove(book);
            }
            session.getTransaction().commit();
        }catch (Exception e){
            e.printStackTrace();
        }
    }
}

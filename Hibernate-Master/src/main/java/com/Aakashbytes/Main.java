package com.Aakashbytes;

import com.Aakashbytes.Entity.Student;
import com.Aakashbytes.util.HibernateUtil;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class Main {
    public static void main(String[] args) {

        Student student=new Student();
        student.setFirstName("Aakash");
        student.setLastName("Deshmane");
        student.setEmail("aakashdeshmane@gmail.com");

        //now lets implement/use session factory
        SessionFactory sessionFactory= HibernateUtil.getSessionFactory();
        System.out.println("Session Factory created successfully: "+sessionFactory);

        Session session=sessionFactory.openSession();
        System.out.println("Session created successfully: "+session);

        Transaction transaction=null;
        try{
            transaction=session.beginTransaction();
            session.persist(student);
            System.out.println("Student entity saved successfully");
            transaction.commit();
        }catch (Exception e){
            if(transaction!=null){
                transaction.rollback();
            }
            e.printStackTrace();
        }
        finally {
            session.close();
        }
    }
}
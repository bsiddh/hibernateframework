package com.hibernate6.test;

import com.hibernate.utility.HibernateUtill;
import com.hibernate6.entity.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
//import org.hibernate.query.Query;

public class StudentUpdt {

    public static void main(String[] args) {
        SessionFactory sessionFactory = HibernateUtill.getSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction tx = session.beginTransaction();
////method 1
        Student stud = session.get(Student.class,112);
        stud.setMarks(501);
        session.merge(stud);
        //method 2
//      Query<?> query = session.createQuery("update Student set marks = :marks where sname =:sname");
//        query.setParameter("marks",650);
//        query.setParameter("sname","vinay");
//        query.executeUpdate();
        tx.commit();
        session.close();
    }


}

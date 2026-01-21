package com.hibernate6.test;

import com.hibernate.utility.HibernateUtill;
import com.hibernate6.entity.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class StudentInsert {

    public static void main(String[] args) {
        SessionFactory sessionFactory = HibernateUtill.getSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction tx = session.beginTransaction();

        Student stud = new Student();
        stud.setSno(115);
        stud.setSname("vijay");
        stud.setMarks(551);
        session.persist(stud);
        tx.commit();
        session.close();
    }

}

package com.hibernate6.test;

import com.hibernate.utility.HibernateUtill;
import com.hibernate6.entity.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.hibernate.query.SelectionQuery;

import java.util.List;

public class StudentDelete {

    public static void main(String[] args) {
        SessionFactory sessionFactory = HibernateUtill.getSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction tx = session.beginTransaction();

//        Student stud = new Student();
//        stud.setSno(112);
//        session.remove(stud);
//        Student stud = session.get(Student.class,113);
//        session.remove(stud);
        SelectionQuery<Student> query = session.createSelectionQuery("from Student  where marks >=:marks",Student.class);
        query.setParameter("marks",455);
        List<Student> studentList = query.list();
        for (Student stud : studentList)
            session.remove(stud);
        tx.commit();
        session.close();
    }
}

package com.hibernate6.test;

import com.hibernate.utility.HibernateUtill;
import com.hibernate6.entity.Student;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.query.SelectionQuery;

import java.util.List;

public class StudentList {
    public static void main(String[] args) {
        SessionFactory sessionFactory = HibernateUtill.getSessionFactory();
        Session session = sessionFactory.openSession();
        SelectionQuery<Student> query = session.createSelectionQuery("from  Student",Student.class);
        List<Student> studentList = query.list();
//        for (Student stud : studentList)
//            System.out.println(stud);
        studentList.forEach(stud->System.out.println(stud));
        session.close();
    }
}

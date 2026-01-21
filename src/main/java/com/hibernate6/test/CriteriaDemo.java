package com.hibernate6.test;

import com.hibernate.utility.HibernateUtill;
import com.hibernate6.entity.Employee;
import jakarta.persistence.Query;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Root;
import org.hibernate.Session;
import org.hibernate.SessionFactory;

import java.util.List;

public class CriteriaDemo {

    public static void main(String[] args) {
        SessionFactory sessionFactory = HibernateUtill.getSessionFactory();
        Session session = sessionFactory.openSession();
        CriteriaBuilder cb = session.getCriteriaBuilder();
        CriteriaQuery<Employee> cr = cb.createQuery(Employee.class);
        Root<Employee> root = cr.from(Employee.class);
        //to list employee
//        cr.select(root).where(cb.gt(root.get("eSalary"),150000));
//                cr.select(root).where(cb.lt(root.get("eSalary"),200000));
//cr.select(root).where(cb.ge(root.get("eSalary"),200000));
            cr.select(root).where(cb.like(root.get("eName"),"___"));
        Query query = session.createQuery(cr);
        List<Employee> employeeList = query.getResultList();
        for (Employee emp : employeeList)
            System.out.println(emp);
        session.close();
    }
}

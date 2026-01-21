package com.hibernate6.test;

import com.hibernate.utility.HibernateUtill;
import com.hibernate6.entity.Address;
import com.hibernate6.entity.Customer;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

public class OneToneTest {
    public static void main(String[] args) {
        SessionFactory sessionFactory = HibernateUtill.getSessionFactory();
        Session session = sessionFactory.openSession();
        Transaction tx = session.beginTransaction();
        Address addr1 = new Address();
//        addr1.setAddressId(220);
        addr1.setAddress("Auckland");
        Customer cust1 = new Customer();
//        cust1.setCustId(111);
        cust1.setCustName("sidd");
        cust1.setAddress(addr1);
        session.persist(addr1);
        session.persist(cust1);
        tx.commit();
        session.close();

    }
}

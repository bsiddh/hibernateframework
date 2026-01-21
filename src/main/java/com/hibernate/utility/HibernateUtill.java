package com.hibernate.utility;

import org.hibernate.SessionFactory;
import org.hibernate.boot.Metadata;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.service.Service;
import org.hibernate.service.ServiceRegistry;

public class HibernateUtill
{

    private static StandardServiceRegistry registry;

    private static SessionFactory sessionFactory;

    public static  SessionFactory getSessionFactory()
    {
        if (sessionFactory == null)
        {
            try
            {
                registry = new StandardServiceRegistryBuilder().configure("hibernate.cfg.xml").build();
                MetadataSources sources = new MetadataSources(registry);
                Metadata metaData = sources.getMetadataBuilder().build();
                sessionFactory = metaData.getSessionFactoryBuilder().build();
            } catch (Exception e)
            {
             e.printStackTrace();
            }
        }
        return sessionFactory;

    }
}

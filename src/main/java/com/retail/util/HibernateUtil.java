package com.retail.util;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.cfg.Environment;

import com.retail.entity.Product;

import java.util.Properties;

/**
 * Hibernate Utility class for managing SessionFactory
 * Configures Hibernate with H2 database
 */
public class HibernateUtil {
    
    // Singleton instance
    private static SessionFactory sessionFactory;
    
    private HibernateUtil() {
        // Private constructor to prevent instantiation
    }
    
    /**
     * Get the SessionFactory instance
     */
    public static SessionFactory getSessionFactory() {
        if (sessionFactory == null) {
            try {
                Configuration configuration = new Configuration();
                
                // Configure Hibernate properties
                Properties hibernateProperties = new Properties();
                hibernateProperties.setProperty(Environment.DRIVER, "org.h2.Driver");
                hibernateProperties.setProperty(Environment.URL, "jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE");
                hibernateProperties.setProperty(Environment.USER, "sa");
                hibernateProperties.setProperty(Environment.PASS, "");
                hibernateProperties.setProperty(Environment.DIALECT, "org.hibernate.dialect.H2Dialect");
                hibernateProperties.setProperty(Environment.HBM2DDL_AUTO, "create-drop");
                hibernateProperties.setProperty(Environment.SHOW_SQL, "true");
                hibernateProperties.setProperty(Environment.FORMAT_SQL, "true");
                
                configuration.setProperties(hibernateProperties);
                
                // Add annotated classes
                configuration.addAnnotatedClass(Product.class);
                
                sessionFactory = configuration.buildSessionFactory();
                
            } catch (Exception e) {
                System.err.println("Error creating SessionFactory: " + e.getMessage());
                e.printStackTrace();
                throw new ExceptionInInitializerError(e);
            }
        }
        return sessionFactory;
    }
    
    /**
     * Get a new Session from the SessionFactory
     */
    public static Session getSession() {
        return getSessionFactory().openSession();
    }
    
    /**
     * Close the SessionFactory
     */
    public static void shutdown() {
        if (sessionFactory != null && !sessionFactory.isClosed()) {
            sessionFactory.close();
        }
    }
}

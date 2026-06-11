package com.hotelmanagement.config;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public final class HibernateUtil {

    private static SessionFactory sessionFactory;

    private HibernateUtil() {
    }

    static {

        try {

            sessionFactory =
                    new Configuration()
                            .configure("hibernate.cfg.xml")
                            .buildSessionFactory();
            System.out.println("✅ Hibernate SessionFactory created successfully");
        }
        catch (Exception e) {
            System.err.println("❌ Hibernate init FAILED: " + e.getMessage());
            e.printStackTrace();

            throw new RuntimeException(
                    "Failed to initialize Hibernate", e);
        }
    }

    public static SessionFactory getSessionFactory() {

        return sessionFactory;
    }

    public static void shutdown() {

        if (sessionFactory != null) {
            sessionFactory.close();
        }
    }
}
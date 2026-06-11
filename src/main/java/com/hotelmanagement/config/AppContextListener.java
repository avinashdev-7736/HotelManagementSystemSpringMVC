package com.hotelmanagement.config;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;
import org.hibernate.SessionFactory;

@WebListener
public class AppContextListener
        implements ServletContextListener {

    @Override
    public void contextInitialized(
            ServletContextEvent sce) {

        SessionFactory sessionFactory =
                HibernateUtil.getSessionFactory();

        ServletContext servletContext =
                sce.getServletContext();

        servletContext.setAttribute(
                ApplicationConstants.SESSION_FACTORY,
                sessionFactory
        );

        System.out.println(
                "Hotel Management System Started"
        );
    }

    @Override
    public void contextDestroyed(
            ServletContextEvent sce) {

        HibernateUtil.shutdown();

        System.out.println(
                "Hotel Management System Stopped"
        );
    }
}
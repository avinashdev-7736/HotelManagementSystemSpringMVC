package com.hotelmanagement.listener;

import com.hotelmanagement.async.AsyncExecutor;
import com.hotelmanagement.config.HibernateUtil;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class ApplicationStartupListener
        implements ServletContextListener {

    @Override
    public void contextInitialized(
            ServletContextEvent sce) {

        System.out.println(
                "Application Starting..."
        );

        HibernateUtil
                .getSessionFactory();

        ServletContext context =
                sce.getServletContext();

        context.setAttribute(
                "applicationName",
                "Hotel Management System"
        );

        System.out.println(
                "Application Started"
        );
    }

    @Override
    public void contextDestroyed(
            ServletContextEvent sce) {

        System.out.println(
                "Application Shutting Down..."
        );

        AsyncExecutor.shutdown();

        HibernateUtil.shutdown();

        System.out.println(
                "Application Stopped"
        );
    }
}
package com.hotelmanagement.listener;

import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.HttpSessionEvent;
import jakarta.servlet.http.HttpSessionListener;

@WebListener
public class SessionListener
        implements HttpSessionListener {

    private static int activeUsers = 0;

    @Override
    public void sessionCreated(
            HttpSessionEvent se) {

        activeUsers++;

        System.out.println(
                "Session Created"
        );

        System.out.println(
                "Active Users : "
                        + activeUsers
        );
    }

    @Override
    public void sessionDestroyed(
            HttpSessionEvent se) {

        activeUsers--;

        System.out.println(
                "Session Destroyed"
        );

        System.out.println(
                "Active Users : "
                        + activeUsers
        );
    }

    public static int getActiveUsers() {

        return activeUsers;
    }
}
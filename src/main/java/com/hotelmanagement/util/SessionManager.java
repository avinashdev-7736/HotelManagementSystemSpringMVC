package com.hotelmanagement.util;

import com.hotelmanagement.model.entity.User;
import jakarta.servlet.http.HttpSession;

public final class SessionManager {

    private SessionManager() {
    }

    public static void setLoggedInUser(
            HttpSession session,
            User user) {

        session.setAttribute(
                "loggedInUser",
                user
        );
    }

    public static User getLoggedInUser(
            HttpSession session) {

        return (User) session.getAttribute(
                "loggedInUser"
        );
    }

    public static void invalidateSession(
            HttpSession session) {

        session.invalidate();
    }
}
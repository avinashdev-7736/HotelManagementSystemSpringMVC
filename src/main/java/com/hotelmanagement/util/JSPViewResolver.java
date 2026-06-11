package com.hotelmanagement.util;

public final class JSPViewResolver {

    private JSPViewResolver() {
    }

    private static final String PREFIX =
            "/WEB-INF/views/";

    private static final String SUFFIX =
            ".jsp";

    public static String resolve(
            String viewName) {

        return PREFIX
                + viewName
                + SUFFIX;
    }
}
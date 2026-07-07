package com.weblens.backend.util;

import java.net.URI;

public class UrlValidator {

    private UrlValidator() {
    }

    public static boolean isValid(String url) {
        try {
            URI uri = new URI(url);

            return uri.getScheme() != null &&
                   (uri.getScheme().equalsIgnoreCase("http")
                   || uri.getScheme().equalsIgnoreCase("https"))
                   && uri.getHost() != null;

        } catch (Exception e) {
            return false;
        }
    }
}
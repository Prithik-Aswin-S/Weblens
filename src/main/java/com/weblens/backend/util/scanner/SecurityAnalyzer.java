package com.weblens.backend.util.scanner;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.jsoup.Connection;
import org.jsoup.Jsoup;

public class SecurityAnalyzer {

    public static Map<String, Object> analyze(String url) {

        Map<String, Object> result = new HashMap<>();

        try {

            Connection.Response response = Jsoup.connect(url)
                    .userAgent("Mozilla/5.0 WebLensBot")
                    .timeout(10000)
                    .ignoreContentType(true)
                    .execute();

            Map<String, String> headers = response.headers();

            // HTTPS
            result.put("https", url.startsWith("https://"));

            // Security Headers
            result.put("contentSecurityPolicy",
                    headers.containsKey("Content-Security-Policy"));

            result.put("strictTransportSecurity",
                    headers.containsKey("Strict-Transport-Security"));

            result.put("xFrameOptions",
                    headers.containsKey("X-Frame-Options"));

            result.put("xContentTypeOptions",
                    headers.containsKey("X-Content-Type-Options"));

            result.put("referrerPolicy",
                    headers.containsKey("Referrer-Policy"));

            result.put("permissionsPolicy",
                    headers.containsKey("Permissions-Policy"));

            result.put("status", "SUCCESS");

        } catch (IOException e) {

            result.put("status", "FAILED");
            result.put("error", e.getMessage());

        }

        return result;
    }
}
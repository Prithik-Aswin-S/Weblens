package com.weblens.backend.util.scanner;

import java.util.Map;

public class ScoreCalculator {

    public static int calculate(Map<String, Object> result) {

        int score = 100;

        // HTML Checks
        if ("Unknown".equals(result.get("htmlVersion")))
            score -= 10;

        Integer scripts = (Integer) result.get("scriptsCount");
        if (scripts != null && scripts > 20)
            score -= 5;

        Integer images = (Integer) result.get("imagesCount");
        if (images != null && images > 100)
            score -= 5;

        // Security Checks
        if (Boolean.FALSE.equals(result.get("https")))
            score -= 20;

        if (Boolean.FALSE.equals(result.get("contentSecurityPolicy")))
            score -= 10;

        if (Boolean.FALSE.equals(result.get("strictTransportSecurity")))
            score -= 10;

        if (Boolean.FALSE.equals(result.get("xFrameOptions")))
            score -= 10;

        if (Boolean.FALSE.equals(result.get("xContentTypeOptions")))
            score -= 5;

        if (Boolean.FALSE.equals(result.get("referrerPolicy")))
            score -= 5;

        if (Boolean.FALSE.equals(result.get("permissionsPolicy")))
            score -= 5;

        if (score < 0)
            score = 0;

        return score;
    }
}
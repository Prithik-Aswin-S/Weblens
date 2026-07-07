package com.weblens.backend.util.scanner;

import java.util.HashMap;
import java.util.Map;

public class ScannerEngine {

    public static Map<String, Object> scan(String url) {

        Map<String, Object> result = new HashMap<>();

        // HTML Analysis
        result.putAll(HtmlAnalyzer.analyze(url));

        // Security Analysis
        result.putAll(SecurityAnalyzer.analyze(url));

        // Overall Score
        int score = ScoreCalculator.calculate(result);
        result.put("overallScore", score);

        // Grade
        if (score >= 90) {
            result.put("grade", "A");
        } else if (score >= 80) {
            result.put("grade", "B");
        } else if (score >= 70) {
            result.put("grade", "C");
        } else if (score >= 60) {
            result.put("grade", "D");
        } else {
            result.put("grade", "F");
        }

        return result;
    }
}
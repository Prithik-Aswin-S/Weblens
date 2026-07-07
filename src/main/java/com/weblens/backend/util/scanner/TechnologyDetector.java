package com.weblens.backend.util.scanner;

import org.jsoup.nodes.Document;

import java.util.ArrayList;
import java.util.List;

public class TechnologyDetector {

    public static List<String> detect(Document doc) {

        List<String> technologies = new ArrayList<>();

        String html = doc.html().toLowerCase();

        // React
        if (html.contains("__next") ||
            html.contains("react") ||
            html.contains("_reactroot")) {
            technologies.add("React");
        }

        // Angular
        if (html.contains("ng-app") ||
            html.contains("angular")) {
            technologies.add("Angular");
        }

        // Vue
        if (html.contains("__vue") ||
            html.contains("vue.js")) {
            technologies.add("Vue.js");
        }

        // Next.js
        if (html.contains("__next")) {
            technologies.add("Next.js");
        }

        // Bootstrap
        if (html.contains("bootstrap")) {
            technologies.add("Bootstrap");
        }

        // Tailwind
        if (html.contains("tailwind")) {
            technologies.add("Tailwind CSS");
        }

        // jQuery
        if (html.contains("jquery")) {
            technologies.add("jQuery");
        }

        return technologies;
    }
}
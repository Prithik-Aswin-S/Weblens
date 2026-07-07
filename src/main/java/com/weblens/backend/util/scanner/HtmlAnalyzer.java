package com.weblens.backend.util.scanner;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;

public class HtmlAnalyzer {

    public static Map<String, Object> analyze(String url) {

        Map<String, Object> result = new HashMap<>();

        try {

            // Fetch HTML
            Document doc = Jsoup.connect(url)
                    .userAgent("Mozilla/5.0 WebLensBot")
                    .timeout(10000)
                    .get();

            // Full HTML
            String html = doc.outerHtml();

            // HTML Version
            String htmlVersion =
                    html.toLowerCase().contains("<!doctype html>")
                            ? "HTML5"
                            : "Unknown";

            // Page Size
            int pageSize = html.getBytes().length;

            // Basic Information
            String title = doc.title();

            String metaDescription = doc.select("meta[name=description]")
                    .attr("content");

            String metaKeywords = doc.select("meta[name=keywords]")
                    .attr("content");

            // Counts
            int scriptsCount = doc.select("script").size();
            int imagesCount = doc.select("img").size();
            int linksCount = doc.select("a").size();

            // Technology Detection
            List<String> technologies =
                    TechnologyDetector.detect(doc);

            // Store everything
            result.put("title", title);
            result.put("metaDescription", metaDescription);
            result.put("metaKeywords", metaKeywords);

            result.put("htmlVersion", htmlVersion);
            result.put("pageSize", pageSize);

            result.put("scriptsCount", scriptsCount);
            result.put("imagesCount", imagesCount);
            result.put("linksCount", linksCount);

            result.put("technologies", technologies);

            result.put("status", "SUCCESS");

        } catch (IOException e) {

            result.put("status", "FAILED");
            result.put("error", e.getMessage());

        }

        return result;
    }
}
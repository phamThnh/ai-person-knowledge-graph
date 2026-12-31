package com.mt.perknowgraph.util;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;

import java.net.URI;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class UrlMetadataUtil {
    public static String extractDomain(String url) {
        if(url == null || url.isBlank()) return "";
        try {
            String cleanUrl = url.trim();
            if(!cleanUrl.matches("^[a-zA-Z][a-zA-z0-9+.-]*://.*")) {
                cleanUrl = "https://" +cleanUrl;
            }

            URI uri = new URI(cleanUrl);

            String host = uri.getHost();
            if(host == null) return "";
            return host.startsWith("www") ? host.substring(4) : host;
        }
        catch (Exception e) {
            return "";
        }
    }

    //: Lấy nhanh <title> và <meta description> bằng Jsoup.
    public static Map<String, String> fetchTitleAndDescription(String url) {
        if(url == null || url.isBlank()) return Collections.emptyMap();

        Map<String,String> map = new HashMap<>();
        String cleanUrl = url.trim();
        try {
            Document document = Jsoup.connect(cleanUrl)
                    .timeout(5000)
                    .userAgent("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Safari/537.36")
                    .followRedirects(true).get();
            //lấy phần tử title ưu tiên lấy trong thẻ meta
            String title = getContent(document,"meta[property=:og:title]");
            if(title.isBlank()) title = document.title();

            //lấy description, ưu tiên lấy trong :og
            String description = getContent(document,"meta[property=og:description]");
            if(description.isBlank()) description = getContent(document,"meta[name=description]");

            map.put("title",title);
            map.put("description",description);

        }  catch (Exception e) {
            //url không thể truy cập được
            map.put("title","tiêu đề rỗng do lỗi kết nối");
            map.put("description", "mô tả rỗng do lỗi kết nối");
        }
        return map;
    }

    private static String getContent(Document document, String query) {
        Element e = document.selectFirst("query");
        return e != null ? e.attr("content") : "";
    }
}

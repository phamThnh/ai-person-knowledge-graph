package com.mt.perknowgraph.util;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Entities;
import org.jsoup.safety.Safelist;

//Dùng Jsoup.parse(html).text() tách văn bản thuần.
public class HtmlExporterUtil {
    public static String extractPlainText(String html) {
        if(html == null || html.isBlank()) return "";
        return Jsoup.parse(html).text();
    }

    //Dùng Jsoup.clean(...) lọc mã độc XSS
    public static String sanitizeHtml(String html) {
        if(html == null || html.isBlank()) return "";
        return Jsoup.clean(html, Safelist.basic());
    }

    //: Đóng gói thành file .html hoàn chỉnh có CSS.
    public static String wrapFullHtmlDocument(String title, String bodyHtml) {
        String safeTitle = (title == null || title.isBlank())
                ? "Untitled Note"
                : Entities.escape(title.trim());

        String safeBody = (bodyHtml == null) ? "" : bodyHtml;

        return """
                <!DOCTYPE html>
                <html lang="vi">
                <head>
                    <meta charset="UTF-8">
                    <meta name="viewport" content="width=device-width, initial-scale=1.0">
                    <title>%s</title>
                    <style>
                        :root {
                            --text-color: #1f2937;
                            --muted-color: #6b7280;
                            --bg-color: #ffffff;
                            --surface-color: #f9fafb;
                            --border-color: #e5e7eb;
                            --accent-color: #2563eb;
                        }

                        * {
                            box-sizing: border-box;
                        }

                        body {
                            margin: 0;
                            padding: 40px 20px;
                            font-family: -apple-system, BlinkMacSystemFont, "Segoe UI", Roboto,
                                         "Helvetica Neue", Arial, sans-serif;
                            font-size: 16px;
                            line-height: 1.7;
                            color: var(--text-color);
                            background-color: var(--surface-color);
                        }

                        .note-container {
                            max-width: 860px;
                            margin: 0 auto;
                            padding: 40px 48px;
                            background-color: var(--bg-color);
                            border: 1px solid var(--border-color);
                            border-radius: 12px;
                            box-shadow: 0 2px 10px rgba(0, 0, 0, 0.04);
                        }

                        .note-title {
                            margin: 0 0 24px 0;
                            padding-bottom: 14px;
                            font-size: 2rem;
                            line-height: 1.3;
                            border-bottom: 2px solid var(--border-color);
                        }

                        .note-content img {
                            max-width: 100%%;
                            height: auto;
                            border-radius: 6px;
                        }

                        .note-content a {
                            color: var(--accent-color);
                            text-decoration: underline;
                        }

                        .note-content blockquote {
                            margin: 16px 0;
                            padding: 12px 18px;
                            border-left: 4px solid var(--accent-color);
                            background-color: var(--surface-color);
                            color: var(--muted-color);
                        }

                        .note-content pre {
                            padding: 14px 16px;
                            overflow-x: auto;
                            border-radius: 8px;
                            background-color: #111827;
                            color: #f3f4f6;
                            font-size: 0.9rem;
                        }

                        .note-content code {
                            padding: 2px 6px;
                            border-radius: 4px;
                            background-color: #f3f4f6;
                            font-family: ui-monospace, SFMono-Regular, Menlo, Monaco, Consolas, monospace;
                            font-size: 0.9em;
                        }

                        .note-content pre code {
                            padding: 0;
                            background-color: transparent;
                            color: inherit;
                        }

                        .note-content table {
                            width: 100%%;
                            border-collapse: collapse;
                            margin: 16px 0;
                        }

                        .note-content th,
                        .note-content td {
                            padding: 10px 12px;
                            border: 1px solid var(--border-color);
                            text-align: left;
                        }

                        .note-content th {
                            background-color: var(--surface-color);
                            font-weight: 600;
                        }

                        @media print {
                            body {
                                background-color: #ffffff;
                                padding: 0;
                            }
                            .note-container {
                                border: none;
                                box-shadow: none;
                                padding: 0;
                            }
                        }
                    </style>
                </head>
                <body>
                    <main class="note-container">
                        <h1 class="note-title">%s</h1>
                        <article class="note-content">
                            %s
                        </article>
                    </main>
                </body>
                </html>
                """.formatted(safeTitle, safeTitle, safeBody);
    }
}

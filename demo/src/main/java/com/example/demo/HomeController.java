package com.example.demo;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping(value = "/", produces = MediaType.TEXT_HTML_VALUE)
    public String home() {
        return "<!doctype html>\n"
                + "<html>\n"
                + "<head>\n"
                + "  <meta charset=\"utf-8\">\n"
                + "  <title>Welcome BUDDY!!!!!</title>\n"
                + "  <style>body{font-family:Arial,Helvetica,sans-serif;background:#f7f9fc;padding:40px} .card{max-width:800px;margin:0 auto;background:#fff;padding:24px;border-radius:8px;box-shadow:0 6px 18px rgba(20,20,20,0.06)}</style>\n"
                + "</head>\n"
                + "<body>\n"
                + "  <div class=\"card\">\n"
                + "    <h1>Welcome to the Demo App</h1>\n"
                + "    <p>This is a simple welcome page served by <code>HomeController</code>.</p>\n"
                + "    <p>Try <a href=\"/\">refreshing</a> this page.</p>\n"
                + "    <footer><small>Simple server-rendered HTML (no template engine).</small></footer>\n"
                + "  </div>\n"
                + "</body>\n"
                + "</html>";
    }

}
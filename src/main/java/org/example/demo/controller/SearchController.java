package org.example.demo.controller;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
public class SearchController {

    // НАВМИСНО: хардкод пароля для демонстрації SAST
    private static final String DB_PASSWORD = "admin123"; // <- вразливість

    @PostMapping("/search")
    public String search(@RequestBody SearchRequest req) {
        String query = req.getQuery();

        // НАВМИСНО: конкатенація (симуляція SQL-патерну)
        String sql = "SELECT * FROM users WHERE name = '" + query + "'";
        System.out.println("[DEBUG] SQL: " + sql);
        System.out.println("[DEBUG] DB_PASSWORD: " + DB_PASSWORD);

        return "Results for: " + query;
    }

    public static class SearchRequest {
        private String query;
        public String getQuery() { return query; }
        public void setQuery(String query) { this.query = query; }
    }
}

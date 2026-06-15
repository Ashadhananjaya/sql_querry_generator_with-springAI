package dev.asha.sql_query_generator.controller;

import dev.asha.sql_query_generator.model.SqlRequest;
import dev.asha.sql_query_generator.service.SqlService;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/api")
public class SqlController {

    private final SqlService sqlService;

    public SqlController(SqlService sqlService) {
        this.sqlService = sqlService;
    }

    @PostMapping("/generate")
    public String generate(@RequestBody SqlRequest request) {

        return sqlService.generateSql(request.getPrompt());
    }
}
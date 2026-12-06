package com.team.library.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class InfoController {

    @GetMapping("/info")
    public ResponseEntity<Map<String, String>> getApplicationInfo() {
        Map<String, String> info = new LinkedHashMap<>();
        info.put("studentId", "73704");
        info.put("applicationName", "First-Java-CRUD-REST (The Cozy Corner Community Library)");
        info.put("version", "1.0.0");
        return ResponseEntity.ok(info);
    }
}

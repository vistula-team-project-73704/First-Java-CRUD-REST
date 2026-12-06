package com.team.library.controller;

import com.team.library.service.LibraryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/books")
public class BookStatisticsController {

    private final LibraryService service;

    public BookStatisticsController(LibraryService service) {
        this.service = service;
    }

    @GetMapping("/statistics")
    public ResponseEntity<Map<String, Object>> getBookStatistics() {
        Map<String, Object> response = new LinkedHashMap<>();
        response.put("totalBooks", service.getTotalBookCount());
        response.put("contributorStudentId", "73206");
        return ResponseEntity.ok(response);
    }
}

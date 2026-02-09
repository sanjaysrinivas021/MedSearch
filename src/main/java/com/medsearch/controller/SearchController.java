package com.medsearch.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;
import org.springframework.ui.Model;

import java.util.*;

import com.medsearch.service.SearchService;
import com.medsearch.service.SearchHistoryService;

@Controller
public class SearchController {

    private final SearchService service;
    private final SearchHistoryService historyService;

    // Constructor injection
    public SearchController(SearchService service,
                            SearchHistoryService historyService) {
        this.service = service;
        this.historyService = historyService;
    }

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @GetMapping("/search")
    public String search(@RequestParam String query, Model model) {

        // Save search to history
        historyService.addQuery(query);

        // Get results
        List<Map<String, String>> results = service.search(query);

        // Send data to results page
        model.addAttribute("results", results);
        model.addAttribute("query", query);

        return "results";
    }
}

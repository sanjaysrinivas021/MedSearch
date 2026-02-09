package com.medsearch.controller;

import com.medsearch.service.SearchHistoryService;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
public class SuggestController {

    private final SearchHistoryService historyService;

    public SuggestController(SearchHistoryService historyService) {
        this.historyService = historyService;
    }

    @GetMapping("/suggest")
    public List<String> suggest(@RequestParam(required = false) String q) {

        List<String> suggestions = new ArrayList<>();

        // If no query, return full history
        if (q == null || q.isBlank()) {
            suggestions.addAll(historyService.getHistory());
            return suggestions;
        }

        // Add previous searches
        suggestions.addAll(historyService.getHistory(q));

        // Static medical suggestions
        List<String> medical = List.of(
                "heart attack",
                "heart disease",
                "heart failure",
                "heart rate",
                "diabetes",
                "hypertension",
                "asthma",
                "covid symptoms"
        );

        for (String m : medical) {
            if (m.startsWith(q.toLowerCase()) && !suggestions.contains(m)) {
                suggestions.add(m);
            }
        }

        return suggestions;
    }
}

package com.medsearch.service;

import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class SearchHistoryService {

    private final List<String> history = new ArrayList<>();

    // Save search query
    public void addQuery(String query) {
        if (query != null && !query.isBlank()) {
            query = query.toLowerCase();

            history.remove(query);   // remove duplicate if exists
            history.add(0, query);   // add newest on top
        }
    }

    // Get all history
    public List<String> getHistory() {
    	return new ArrayList<>(history);
    }

    // Get filtered suggestions
    public List<String> getHistory(String prefix) {
        List<String> results = new ArrayList<>();

        if (prefix == null || prefix.isBlank()) {
            return history;
        }

        for (String q : history) {
            if (q.startsWith(prefix.toLowerCase())) {
                results.add(q);
            }
        }
        return results;
    }

}

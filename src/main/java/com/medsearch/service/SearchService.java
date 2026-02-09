package com.medsearch.service;

import org.springframework.stereotype.Service;
import java.util.*;

import com.medsearch.service.SearchHistoryService;
import java.net.*;
import java.io.*;


@Service
public class SearchService {

    public List<Map<String, String>> search(String query) {

        List<Map<String, String>> results = new ArrayList<>();

        results.add(createResult(
            query + " - WHO",
            "https://www.who.int/search?query=" + query,
            "Official global health information from WHO."
        ));

        results.add(createResult(
            query + " - CDC",
            "https://www.cdc.gov/search/?query=" + query,
            "US Centers for Disease Control medical guidance."
        ));

        results.add(createResult(
            query + " - Mayo Clinic",
            "https://www.mayoclinic.org/search/search-results?q=" + query,
            "Trusted patient-friendly medical explanations."
        ));

        results.add(createResult(
            query + " - PubMed",
            "https://pubmed.ncbi.nlm.nih.gov/?term=" + query,
            "Latest peer-reviewed medical research articles."
        ));

        results.add(createResult(
            query + " - NHS",
            "https://www.nhs.uk/search/results?q=" + query,
            "UK National Health Service medical information."
        ));

        results.add(createResult(
            query + " - MedlinePlus",
            "https://medlineplus.gov/search/?query=" + query,
            "US National Library of Medicine health topics."
        ));

        results.add(createResult(
            query + " - WebMD",
            "https://www.webmd.com/search/search_results/default.aspx?query=" + query,
            "General health and medical information."
        ));

        results.add(createResult(
            query + " - Cleveland Clinic",
            "https://my.clevelandclinic.org/search?q=" + query,
            "Specialist-reviewed medical guidance."
        ));

        return results;
    }

    private Map<String, String> createResult(String title, String url, String description) {
        Map<String, String> result = new HashMap<>();
        result.put("title", title);
        result.put("url", url);
        result.put("description", description);
        return result;
    }
}

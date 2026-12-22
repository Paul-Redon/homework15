package org.skypro.skyshop.engine;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;
import java.util.stream.Collectors;

import org.skypro.skyshop.search.Searchable;
import org.skypro.skyshop.search.SearchableComparator;

public class SearchEngine {
    private final Set<Searchable> searchables = new HashSet<>();

    public SearchEngine() {
    }

    public void add(Searchable searchable) {
        if (searchable == null) {
            throw new IllegalArgumentException("Searchable не может быть null");
        }
        searchables.add(searchable);
    }

    public Set<Searchable> search(String query) {
        if (query == null || query.isBlank()) {
            return new TreeSet<>(new SearchableComparator());
        }
        return searchables.stream()
                .filter(searchable -> searchable.getSearchTerm().contains(query))
                .collect(Collectors.toCollection(
                        () -> new TreeSet<>(new SearchableComparator())
                ));
    }

    public Searchable findBestMatch(String search) throws BestResultNotFound {
        if (search == null || search.isBlank()) {
            throw new BestResultNotFound(search);
        }
        Searchable best = null;
        int bestCount = 0;
        for (Searchable searchable : searchables) {
            int occurrences = countOccurrences(searchable.getSearchTerm(), search);
            if (occurrences > bestCount) {
                bestCount = occurrences;
                best = searchable;
            }
        }
        if (best == null) {
            throw new BestResultNotFound(search);
        }
        return best;
    }

    private int countOccurrences(String str, String substring) {
        int count = 0;
        int index = 0;
        int subIndex = str.indexOf(substring, index);
        while (subIndex != -1) {
            count++;
            index = subIndex + substring.length();
            subIndex = str.indexOf(substring, index);
        }
        return count;
    }
}
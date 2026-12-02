package org.skypro.skyshop.engine;

import org.skypro.skyshop.search.Searchable;

public class SearchEngine {
    private final Searchable[] searchables;
    private int count = 0;

    public SearchEngine(int size) {
        this.searchables = new Searchable[size];
    }

    public void add(Searchable searchable) {
        if (count < searchables.length) {
            searchables[count] = searchable;
            count++;
        } else {
            throw new IllegalStateException("Поисковый движок заполнен");
        }
    }

    public Searchable[] search(String query) {
        Searchable[] results = new Searchable[5];
        int found = 0;

        for (int i = 0; i < count; i++) {
            Searchable searchable = searchables[i];
            if (searchable.getSearchTerm().contains(query)) {
                results[found] = searchable;
                found++;
                if (found == 5) {
                    break;
                }
            }
        }
        return results;
    }

    public Searchable findBestMatch(String search) throws BestResultNotFound {
        if (search == null || search.isBlank()) {
            throw new BestResultNotFound(search);
        }

        Searchable best = null;
        int bestCount = 0;

        for (int i = 0; i < count; i++) {
            Searchable searchable = searchables[i];
            if (searchable == null) {
                continue;
            }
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
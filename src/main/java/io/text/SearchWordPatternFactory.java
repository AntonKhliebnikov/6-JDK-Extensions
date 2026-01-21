package io.text;

import java.util.regex.Pattern;

public class SearchWordPatternFactory {
    public Pattern buildSearchWordPattern(String searchWord) {
        String trimmedWord = searchWord.trim();
        if (trimmedWord.isEmpty()) {
            throw new IllegalArgumentException("Search word must not be empty.");
        }

        String escapedWord = Pattern.quote(trimmedWord);

        return Pattern.compile(
                "(?<![\\p{L}\\p{N}_])" + escapedWord + "(?![\\p{L}\\p{N}_])",
                Pattern.CASE_INSENSITIVE | Pattern.UNICODE_CASE
        );
    }
}
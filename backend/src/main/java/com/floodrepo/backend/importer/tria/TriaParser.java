package com.floodrepo.backend.importer.tria;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

/**
 * turns the text of the tria difficulty list into parsed entries
 * test using /backend/resources/fixtures/tria/List.md
 * parses into: Map Rank, Difficulty Name, Difficulty Rating, Name, Author(s), ID, and YT Video
 * potentially missing fields, ID would return null and author would also return null, as well as YT video
 */



public class TriaParser {
    public static List<String> parse(String inFile) {
        List<String> lines = inFile.lines().toList();
        List<String> parsedText = new ArrayList<>();
        TriaDifficulty currentDiff = null;

        for (int i = 0; i < lines.size(); i++) {
            String currentLine = lines.get(i).strip();
            if (currentLine.isBlank()) {
                continue;
            }
            if (currentLine.startsWith(">")) {
                TriaDifficulty diff = TriaDifficulty.fromLabel(headingText(currentLine));
                if (diff != null) {
                    currentDiff = diff;
                }
                continue;
            }
            if (isMapLine(currentLine)) {
                parsedText.add(currentLine);
            }
        }

        return parsedText;
    }

    private static boolean isMapLine(String line) {
        int dot = line.indexOf('.');
        if (dot == 0 || dot == -1) {
            return false;
        }
        for (int i = 0; i < dot; i++) {
            if (!Character.isDigit(line.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    static int rank(String line) {
        int dot = line.indexOf('.');
        return Integer.parseInt(line.substring(0, dot));
    }

    static Double rating(String line) {
        int ratingStart = line.indexOf('`') + 1;
        int ratingEnd = line.indexOf('`', ratingStart);
        return Double.parseDouble(line.substring(ratingStart,ratingEnd));
    }

    static String name(String line) {
        int nameStart = line.indexOf("**") + 2;
        int nameEnd = line.indexOf("**", nameStart);
        return line.substring(nameStart,nameEnd);
    }

    static List<String> authors(String line) {
        List<String> authorsList = new ArrayList<>();
        int by = line.indexOf("** by ");
        if (by == -1) {
            return authorsList;
        }
        int authorsStart = by + 6;
        int authorsEnd = line.indexOf(" [", authorsStart);
        String currentAuthors = line.substring(authorsStart,authorsEnd);

        currentAuthors = currentAuthors.replace(" & ",", ");
        currentAuthors = currentAuthors.replace(" and ",", ");
        String[] authors = currentAuthors.split(",");
        for (int i = 0; i < authors.length; i++) {
            if (authors[i].isBlank()) {
                continue;
            }
            String author = authors[i].strip();
            authorsList.add(author);
        }

        return authorsList;
    }

    static String id(String line) {
        int idStart = line.indexOf("[") + 1;
        int idEnd = line.indexOf("]");
        if (line.substring(idStart,idEnd).contains("https://www.youtube.com/")) {
            return null;
        } else {
            return line.substring(idStart,idEnd);
        }
    }

    static String youtube(String line) {
        int ytStart = line.indexOf("](") + 2;
        int ytEnd = line.indexOf(")]");
        String ytURL = line.substring(ytStart,ytEnd);
        if (ytURL.isBlank()) {
            return null;
        } else { return ytURL; }
    }

    static String headingText(String text) {
        return text.replace("**", "").substring(1).strip();
    }
}

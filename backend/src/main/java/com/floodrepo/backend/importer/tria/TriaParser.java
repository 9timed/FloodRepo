package com.floodrepo.backend.importer.tria;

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

    static String authorsRaw(String line) {
        int by = line.indexOf("** by ");
        if (by == -1) {
            return null;
        }
        int authorsStart = by + 6;
        int authorsEnd = line.indexOf(" [", authorsStart);
        return line.substring(authorsStart,authorsEnd);
    }

    static List<String> authors(String line) {
        List<String> authorsList = new ArrayList<>();
        String currentAuthors = authorsRaw(line);
        if (currentAuthors == null) {
            return authorsList;
        }
        currentAuthors = currentAuthors.replace(" & ",", ");
        currentAuthors = currentAuthors.replace(" and ",", ");
        String[] authors = currentAuthors.split(",");

        for (int i = 0; i < authors.length; i++) {
            if (authors[i].isBlank()) {
                continue;
            } else if (authors[i].endsWith(" more")) {
                continue;
            }
            String author = authors[i].strip();
            authorsList.add(author);
        }

        return authorsList;
    }

    static String id(String line) {
        int nameEnd = line.indexOf("** ");
        int idStart = line.indexOf("[",nameEnd) + 1;
        int idEnd = line.indexOf("]");
        if (line.substring(idStart,idEnd).contains("https://www")) {
            return null;
        } else {
            return line.substring(idStart,idEnd);
        }
    }

    static String youtube(String line) {
        int ytStart = line.indexOf("](") + 2;
        int ytEnd = line.indexOf(")",ytStart);
        String ytURL = line.substring(ytStart,ytEnd);
        if (ytURL.isBlank()) {
            return null;
        } else { return ytURL; }
    }

    static String headingText(String text) {
        return text.replace("**", "").substring(1).strip();
    }
}

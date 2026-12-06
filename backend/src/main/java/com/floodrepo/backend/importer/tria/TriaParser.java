package com.floodrepo.backend.importer.tria;

import java.util.ArrayList;
import java.util.List;

/**
 * turns the text of the tria difficulty list into parsed entries
 * test using /backend/resources/fixtures/tria/List.md
 * parses into: Map Rank, Difficulty Name, Difficulty #, Name, Author(s), ID, and YT Video
 * potentially missing fields, ID would return null and author would also return null, as well as YT video
 */



public class TriaParser {
    public static ArrayList<String> parse(String inFile) {
        List<String> lines = inFile.lines().toList();
        ArrayList<String> parsedText = new ArrayList<>();
        for (int i = 0; i < lines.size(); i++) {
            String currentLine = lines.get(i).strip();
            if (currentLine.isBlank()) {
                continue;
            }
            if (isMapLine(currentLine)) {
                parsedText.add(currentLine);
            }
        }
        return parsedText;
    }

    private static boolean isMapLine(String line) {
        int dot = line.indexOf(".");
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
}

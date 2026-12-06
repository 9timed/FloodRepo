package com.floodrepo.backend.importer.tria;

/**
 * step 1 driver: downloads List.md and prints what TriaParser found
 *
 * step 2+ after everything is set up, make a Spring @Scheduled job that skips the run when the upstream hasn't changed, if it has changed update the db
 */
public class TriaImporter {

    static final String LIST_URL =
            "https://raw.githubusercontent.com/Ethan76167/TRIA.OS-Difficulty-List/main/List.md";

    public static void main(String[] args) {
        // TODO: download LIST_URL, hand the text to TriaParser, print the results (and the lines that failed to parse).
    }
}

package com.floodrepo.backend.importer.tria;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * runs without a database just used for testing tbh
 */
class TriaParserTest {

    // loads a file from src/test/resources
    static String loadFixture(String path) throws IOException {
        try (InputStream in = TriaParserTest.class.getResourceAsStream(path)) {
            assertNotNull(in, "fixture not found: " + path);
            return new String(in.readAllBytes(), StandardCharsets.UTF_8);
        }
    }

    @Test
    void fixtureLoads() throws IOException {
        String text = loadFixture("/fixtures/tria/List.md");
        assertTrue(text.contains("> **Eternal**"));
    }

    @Test
    void findMapLines() throws IOException {
        String text = loadFixture("/fixtures/tria/List.md");
        List<String> parsedText = TriaParser.parse(text);
        assertEquals(197, parsedText.size());
    }

    @Test
    void headingTest() throws IOException {
        assertEquals("Eternal", TriaParser.headingText("> **Eternal**"));
    }
}

package com.floodrepo.backend.importer.tria;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

/**
 * testing functions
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

    @Test
    void rankTest() throws IOException {
        assertEquals(12, TriaParser.rank("12. `7.31` **ULTRADESPAIR (Legacy)** by aubreylinaa [iymqc] [[https://www.youtube.com/watch?v=gTQYTIUEV-k](https://www.youtube.com/watch?v=gTQYTIUEV-k)]"));
    }

    @Test
    void ratingTest() throws IOException {
        assertEquals(7.31, TriaParser.rating("12. `7.31` **ULTRADESPAIR (Legacy)** by aubreylinaa [iymqc] [[https://www.youtube.com/watch?v=gTQYTIUEV-k](https://www.youtube.com/watch?v=gTQYTIUEV-k)]"));
    }

    @Test
    void nameTest() throws IOException {
        assertEquals("ULTRADESPAIR (Legacy)",TriaParser.name("12. `7.31` **ULTRADESPAIR (Legacy)** by aubreylinaa [iymqc] [[https://www.youtube.com/watch?v=gTQYTIUEV-k](https://www.youtube.com/watch?v=gTQYTIUEV-k)]"));
    }

    @Test
    void authorsRawTest() throws IOException {
        assertEquals("box_3948, tabk123, fransis119, Milkchoco0621, Zap_lve & 40+ more",TriaParser.authorsRaw("8. `7.38` **Rooms III** by box_3948, tabk123, fransis119, Milkchoco0621, Zap_lve & 40+ more [jvrpx] [[https://www.youtube.com/watch?v=GmD6nNxg2Vs](https://www.youtube.com/watch?v=GmD6nNxg2Vs)]"));
    }

    @Test
    void authorsTest() throws IOException {
        List<String> authorsList = new ArrayList<>();
        authorsList.add("aubreylinaa");
        assertEquals(authorsList, TriaParser.authors("12. `7.31` **ULTRADESPAIR (Legacy)** by aubreylinaa [iymqc] [[https://www.youtube.com/watch?v=gTQYTIUEV-k](https://www.youtube.com/watch?v=gTQYTIUEV-k)]"));
        List<String> secondAuthorsList = new ArrayList<>();
        secondAuthorsList.add("box_3948"); secondAuthorsList.add("tabk123"); secondAuthorsList.add("fransis119"); secondAuthorsList.add("Milkchoco0621"); secondAuthorsList.add("Zap_lve");
        assertEquals(secondAuthorsList, TriaParser.authors("8. `7.38` **Rooms III** by box_3948, tabk123, fransis119, Milkchoco0621, Zap_lve & 40+ more [jvrpx] [[https://www.youtube.com/watch?v=GmD6nNxg2Vs](https://www.youtube.com/watch?v=GmD6nNxg2Vs)]"));
        List<String> thirdAuthorsList = new ArrayList<>();
        thirdAuthorsList.add("Syfline"); thirdAuthorsList.add("Rohanmishrr"); thirdAuthorsList.add("Aaronplays");
        assertEquals(thirdAuthorsList, TriaParser.authors("1. `7.56` **the wiggle i worship** by Syfline, Rohanmishrr and Aaronplays [lojib] [[https://www.youtube.com/watch?v=hZNzBxjVsyU](https://www.youtube.com/watch?v=hZNzBxjVsyU)]"));
    }

    @Test
    void idTest() throws IOException {
        assertEquals("iymqc",TriaParser.id("12. `7.31` **ULTRADESPAIR (Legacy)** by aubreylinaa [iymqc] [[https://www.youtube.com/watch?v=gTQYTIUEV-k](https://www.youtube.com/watch?v=gTQYTIUEV-k)]"));
        assertEquals(null, TriaParser.id("22. `7.09` **The Hill's Facility** by ppooh123 [[https://www.youtube.com/watch?v=FdFcibf2JFg](https://www.youtube.com/watch?v=FdFcibf2JFg)]"));
        assertEquals("qjxza",TriaParser.id("107. `6.403` **The Gateway [LEGACY]** by aqua2power [qjxza] [[https://www.youtube.com/watch?v=XLXTJgtQGFM](https://www.youtube.com/watch?v=XLXTJgtQGFM)]"));
    }

    @Test
    void ytTest() throws IOException {
        assertEquals("https://www.youtube.com/watch?v=gTQYTIUEV-k", TriaParser.youtube("12. `7.31` **ULTRADESPAIR (Legacy)** by aubreylinaa [iymqc] [[https://www.youtube.com/watch?v=gTQYTIUEV-k](https://www.youtube.com/watch?v=gTQYTIUEV-k)]"));
        assertEquals("https://www.youtube.com/watch?v=eZCeZ1poRUY", TriaParser.youtube("192. `6.013` **Portalic Escape | Frozen Legacy** [qfawq] [[https://www.youtube.com/watch?v=eZCeZ1poRUY](https://www.youtube.com/watch?v=eZCeZ1poRUY)]"));
    }
}

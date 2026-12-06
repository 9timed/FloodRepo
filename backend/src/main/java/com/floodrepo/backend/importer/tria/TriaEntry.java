package com.floodrepo.backend.importer.tria;

import java.math.BigDecimal;
import java.util.List;

/**
 * store a record of parsed info
 * reminder that:
 * parses into: Map Rank, Difficulty Name, Difficulty Rating, Name, Author(s), ID, and YT Video
 * potentially missing fields, ID would return null and author would also return null, as well as YT video
 */

public record TriaEntry(int rank, TriaDifficulty difficulty, BigDecimal rating, String name,
                    List<String> authors, String id, String videoUrl, boolean broken) {

}


package com.floodrepo.backend.importer.generic;

import java.util.List;

public record PerGameMapInfo<T extends GameType>(MapDifficulty<T> difficulty, List<String> additionalAuthors) {
}

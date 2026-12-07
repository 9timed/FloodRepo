package com.floodrepo.backend.importer.generic;

import org.hibernate.type.MapType;

import java.util.Map;

public interface MapDifficulty<T extends GameType> {

    enum Tria implements MapDifficulty<GameType.Tria> {
        EASY,
        NORMAL,
        HARD,
        INSANE,
        EXTREME,
        DIVINE,
        ETERNAL;
    }
}

package com.floodrepo.backend.importer.generic;

import java.io.IOException;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

public class MapInfo {

    private List<String> authors;

    private String name;

    private Map<Class<? extends GameType>, PerGameMapInfo<? extends GameType >> perGameMapInfo;

    public MapInfo() {
        var perGameMapInfo = new HashMap<Class<? extends GameType>, PerGameMapInfo<? extends GameType>>();
        perGameMapInfo.put(GameType.Tria.class, new PerGameMapInfo<>(MapDifficulty.Tria.EASY, List.of())); // example of putting a map under map info specifying it is tria

    }

    public static MapInfo parseTriaEntry(String line) {
        // ...
        return null;
    }

    public static List<MapInfo> parseTriaFile(Path source) throws IOException {
        if (source.toString().endsWith(".???")) {
            // throw an exception (if needed?)
        }
        Scanner sc = new Scanner(source);
        // ...
        return List.of();
    }

}

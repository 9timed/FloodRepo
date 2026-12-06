package com.floodrepo.backend.importer.tria;

public enum TriaDifficulty {

    EASY("Easy"),
    NORMAL("Normal"),
    HARD("Hard"),
    INSANE("Insane"),
    EXTREME("Extreme"),
    DIVINE("Divine"),
    ETERNAL("Eternal");

    private final String label;

    TriaDifficulty(String label) {
        this.label = label;
    }

    public static TriaDifficulty fromLabel(String val) {
        for (TriaDifficulty diff : TriaDifficulty.values()) {
            if (diff.label.equalsIgnoreCase(val)) {
                return diff;
            }
        }
        return null;
    }
}


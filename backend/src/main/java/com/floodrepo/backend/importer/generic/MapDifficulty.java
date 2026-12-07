package com.floodrepo.backend.importer.generic;

public interface MapDifficulty<T extends GameType> {

    String getName();

    enum Tria implements MapDifficulty<GameType.Tria> {
        EASY("Easy"),
        NORMAL("Normal"),
        HARD("Hard"),
        INSANE("Insane"),
        EXTREME("Extreme"),
        DIVINE("Divine"),
        ETERNAL("Eternal");

        private final String label;

        Tria(String label) {
            this.label = label;
        }

        public String getName() {
            return label;
        }

    }

    enum FE2 implements MapDifficulty<GameType.FE2> {
        EASY("Easy"),
        NORMAL("Normal"),
        HARD("Hard"),
        INSANE("Insane"),
        CRAZY("Crazy"),
        CRAZY_PLUS("Crazy+"),
        EXTREME("Extreme"),
        LEGENDARY("Legendary"),
        ETHEREAL("Ethereal"),
        INFINITE("Infinite"),
        LIMIT("Limit");

        private final String label;

        FE2(String label) {
            this.label = label;
        }

        public String getName() {
            return label;
        }
    }
}

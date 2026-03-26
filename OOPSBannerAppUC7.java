public class OOPSBannerAppUC7 {

    public static void main(String[] args) {

        CharacterPatternMap oPattern = new CharacterPatternMap('O', new String[]{
                " OOOOO ",
                "O     O",
                "O     O",
                "O     O",
                "O     O",
                "O     O",
                " OOOOO "
        });

        CharacterPatternMap pPattern = new CharacterPatternMap('P', new String[]{
                " PPPPP ",
                "P    P ",
                "P    P ",
                "PPPPP  ",
                "P      ",
                "P      ",
                "P      "
        });

        CharacterPatternMap sPattern = new CharacterPatternMap('S', new String[]{
                " SSSSS ",
                "S      ",
                "S      ",
                " SSSSS ",
                "      S",
                "      S",
                " SSSSS "
        });

        String word = "OOPS";

        CharacterPatternMap[] patterns = {oPattern, pPattern, sPattern};

        for (int row = 0; row < 7; row++) {
            StringBuilder line = new StringBuilder();

            for (char ch : word.toCharArray()) {
                for (CharacterPatternMap cp : patterns) {
                    if (cp.getCharacter() == ch) {
                        line.append(cp.getPattern()[row]).append("  ");
                    }
                }
            }

            System.out.println(line);
        }
    }

    static class CharacterPatternMap {

        private final char character;
        private final String[] pattern;

        public CharacterPatternMap(char character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }

        public char getCharacter() {
            return character;
        }

        public String[] getPattern() {
            return pattern;
        }
    }
}
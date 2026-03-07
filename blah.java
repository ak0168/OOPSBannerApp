public class blah {

    // Inner class to store character and its pattern
    static class CharacterPatternMap {
        Character character;
        String[] pattern;

        // Constructor
        public CharacterPatternMap(Character ch, String[] pat) {
            character = ch;
            pattern = pat;
        }

        // Getter for character
        public Character getCharacter() {
            return character;
        }

        // Getter for pattern
        public String[] getPattern() {
            return pattern;
        }
    }

    // Create pattern mappings
    public static CharacterPatternMap[] createCharacterPatternMaps() {

        CharacterPatternMap[] charMaps = new CharacterPatternMap[4];

        charMaps[0] = new CharacterPatternMap('O', new String[]{
                "   ***   ",
                " **   ** ",
                "**     **",
                "**     **",
                "**     **",
                " **   ** ",
                "   ***   "
        });

        charMaps[1] = new CharacterPatternMap('P', new String[]{
                "******   ",
                "**    ** ",
                "**     **",
                "**    ** ",
                "*******  ",
                "**       ",
                "**       "
        });

        charMaps[2] = new CharacterPatternMap('S', new String[]{
                "   ****  ",
                "***    **",
                "   **    ",
                "     **  ",
                "       **",
                "**    ** ",
                "  ****   "
        });

        // Space pattern
        charMaps[3] = new CharacterPatternMap(' ', new String[]{
                "         ",
                "         ",
                "         ",
                "         ",
                "         ",
                "         ",
                "         "
        });

        return charMaps;
    }

    // Retrieve pattern for a character
    public static String[] getCharacterPattern(char ch, CharacterPatternMap[] charMaps) {

        for (CharacterPatternMap map : charMaps) {
            if (map.getCharacter() == ch) {
                return map.getPattern();
            }
        }

        // If character not found, return space pattern
        return getCharacterPattern(' ', charMaps);
    }

    // Print the banner message
    public static void printMessage(String message, CharacterPatternMap[] charMaps) {

        int height = 7; // number of rows in each character pattern

        for (int i = 0; i < height; i++) {

            for (int j = 0; j < message.length(); j++) {

                char ch = message.charAt(j);

                String[] pattern = getCharacterPattern(ch, charMaps);

                System.out.print(pattern[i] + " ");
            }

            System.out.println();
        }
    }

    // Main method
    public static void main(String[] args) {

        CharacterPatternMap[] charMaps = createCharacterPatternMaps();

        String message = "OOPS";

        printMessage(message, charMaps);
    }
}
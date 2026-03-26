import java.util.HashMap;
import java.util.Map;

public class OOPSBannerAppUC8 {

    public static void main(String[] args) {

        Map<Character, String[]> patternMap = buildPatternMap();

        renderBanner("OOPS", patternMap);
    }

    public static Map<Character, String[]> buildPatternMap() {

        Map<Character, String[]> map = new HashMap<>();

        map.put('O', new String[]{
                " OOOOO ",
                "O     O",
                "O     O",
                "O     O",
                "O     O",
                "O     O",
                " OOOOO "
        });

        map.put('P', new String[]{
                " PPPPP ",
                "P    P ",
                "P    P ",
                "PPPPP  ",
                "P      ",
                "P      ",
                "P      "
        });

        map.put('S', new String[]{
                " SSSSS ",
                "S      ",
                "S      ",
                " SSSSS ",
                "      S",
                "      S",
                " SSSSS "
        });

        return map;
    }

    public static void renderBanner(String word, Map<Character, String[]> patternMap) {

        for (int row = 0; row < 7; row++) {

            StringBuilder line = new StringBuilder();

            for (char ch : word.toCharArray()) {

                String[] pattern = patternMap.get(ch);

                if (pattern != null) {
                    line.append(pattern[row]).append("  ");
                } else {
                    line.append("       ").append("  "); 
                }
            }

            System.out.println(line);
        }
    }
}

public class OOPSBannerUC6 {

    public static void main(String[] args) {

        String[] banner = {
            buildLine(0),
            buildLine(1),
            buildLine(2),
            buildLine(3),
            buildLine(4),
            buildLine(5),
            buildLine(6)
        };

        for (String line : banner) {
            System.out.println(line);
        }
    }

    public static String buildLine(int row) {
        return String.join("  ",
                getOPattern(row),
                getOPattern(row),
                getPPattern(row),
                getSPattern(row)
        );
    }

    public static String getOPattern(int row) {
        switch (row) {
            case 0:
            case 6:
                return " OOOOO ";
            default:
                return "O     O";
        }
    }

    public static String getPPattern(int row) {
        switch (row) {
            case 0:
                return " PPPPP ";
            case 1:
            case 2:
                return "P    P ";
            case 3:
                return "PPPPP  ";
            default:
                return "P      ";
        }
    }

    public static String getSPattern(int row) {
        switch (row) {
            case 0:
            case 3:
            case 6:
                return " SSSSS ";
            case 1:
            case 2:
                return "S      ";
            default:
                return "      S";
        }
    }
}
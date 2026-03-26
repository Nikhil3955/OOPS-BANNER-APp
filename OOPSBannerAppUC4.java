public class OOPSBannerAppUC4 {
    public static void main(String[] args) {

        String[] banner = new String[7];

        banner[0] = String.join("  ",
                " OOOOO ", " OOOOO ", " PPPPP ", " SSSSS ");
        banner[1] = String.join("  ",
                "O     O", "O     O", "P    P ", "S     ");
        banner[2] = String.join("  ",
                "O     O", "O     O", "P    P ", "S     ");
        banner[3] = String.join("  ",
                "O     O", "O     O", "PPPPP  ", " SSSSS ");
        banner[4] = String.join("  ",
                "O     O", "O     O", "P      ", "      S");
        banner[5] = String.join("  ",
                "O     O", "O     O", "P      ", "      S");
        banner[6] = String.join("  ",
                " OOOOO ", " OOOOO ", "P      ", " SSSSS ");

        for (String line : banner) {
            System.out.println(line);
        }
    }
}
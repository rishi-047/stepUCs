/**
 * OOPSBannerApp renders the word "OOPS" as a banner
 * using inline array initialization and String.join().
 *
 * @author Rishi
 * @version 1.0
 */
public class OOPSBannerApp {

    public static void main(String[] args) {

        String[] bannerLines = {
                String.join("  ", "  *****  ", "  *****  ", "*******  ", " ****** "),
                String.join("  ", " *     * ", " *     * ", "*      * ", "*      *"),
                String.join("  ", "*       *", "*       *", "*      * ", "*       "),
                String.join("  ", "*       *", "*       *", "*******  ", " ****** "),
                String.join("  ", "*       *", "*       *", "*        ", "       *"),
                String.join("  ", " *     * ", " *     * ", "*        ", "*      *"),
                String.join("  ", "  *****  ", "  *****  ", "*        ", " ****** ")
        };

        for (String line : bannerLines) {
            System.out.println(line);
        }
    }
}
public class FX {

    // =====================================================
    // CLEAR SCREEN AND RESET CURSOR PROPERLY
    // =====================================================
    public static void clear() {
        System.out.print("\033[2J\033[H");
        System.out.flush();
    }

    // =====================================================
    // SLOW PRINT LINE BY LINE (NO INTERRUPT REQUIRED)
    // =====================================================
    public static void slow(String text) {
        safeSleep(20);   // small delay before printing
        for (char c : text.toCharArray()) {
            System.out.print(c);
            safeSleep(3);  // speed of animation
        }
        System.out.println();
    }

    // =====================================================
    // CENTERED SLOW PRINT
    // =====================================================
    public static void slowCenter(String text) {
        String centered = centerText(text);
        slow(centered);
    }

    // Helper to center manually
    private static String centerText(String text) {
        try {
            int width = TerminalHelper.getTerminalWidth();
            int padding = Math.max(0, (width - text.length()) / 2);
            return " ".repeat(padding) + text;
        } catch (Exception e) {
            return text;
        }
    }

    // =====================================================
    // DIVIDER
    // =====================================================
    public static void divider() {
        System.out.println("----------------------------------------------------");
    }

    // =====================================================
    // LOADING BAR
    // =====================================================
    public static void loadingBar() {
        String bar = "[==========]";
        for (int i = 0; i < bar.length(); i++) {
            System.out.print(bar.charAt(i));
            safeSleep(60);
        }
        System.out.println();
    }

    // =====================================================
    // SAFE SLEEP — never throws InterruptedException
    // =====================================================
    private static void safeSleep(long ms) {
        try {
            Thread.sleep(ms);
        } catch (Exception e) {
            // Ignore -> Makes FX methods 100% safe
        }
    }
}

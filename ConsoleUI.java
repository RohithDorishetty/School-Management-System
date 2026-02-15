import java.io.IOException;
import java.util.Scanner;

public class ConsoleUI {

    private static Scanner sc = new Scanner(System.in);

    // Dynamically get terminal width
    public static int getTerminalWidth() {
        try {
            Process p = Runtime.getRuntime().exec(new String[]{"sh", "-c", "tput cols"});
            byte[] out = p.getInputStream().readAllBytes();
            return Integer.parseInt(new String(out).trim());
        } catch (Exception e) {
            return 80; // fallback
        }
    }

    // Centered printing with dynamic width
    public static void center(String text, String color) {
        int width = getTerminalWidth();
        int pad = (width - text.length()) / 2;

        if (pad < 0) pad = 0;

        System.out.println(" ".repeat(pad) + color + text + Theme.RESET);
    }

    // Centered Input
    public static String inputCenter(String text) {
        center(text, Theme.CYAN);

        int width = getTerminalWidth();
        String prompt = ">> ";

        int pad = (width - prompt.length()) / 2;

        if (pad < 0) pad = 0;

        System.out.print(" ".repeat(pad) + Theme.GREEN + prompt + Theme.RESET);

        return sc.nextLine();
    }

    // Vertical gap
    public static void gap(int lines) {
        for (int i = 0; i < lines; i++) System.out.println();
    }
}

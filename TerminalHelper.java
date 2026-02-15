import java.io.IOException;

public class TerminalHelper {

    

    public static int getTerminalWidth() {
        try {
            Process p = Runtime.getRuntime().exec(new String[]{"sh", "-c", "tput cols"});
            byte[] data = p.getInputStream().readAllBytes();
            String out = new String(data).trim();
            return Integer.parseInt(out);
        } catch (Exception e) {
            return 800; // fallback width
        }
    }
    public static int getTerminalHeight() {
    try {
        Process p = Runtime.getRuntime().exec(new String[]{"sh", "-c", "tput lines"});
        byte[] out = p.getInputStream().readAllBytes();
        return Integer.parseInt(new String(out).trim());
    } catch (Exception e) {
        return 100;
    }
}

}


import java.util.ArrayList;

public class User {

    private String name;
    private String email;
    private String username;
    private String password;

    // Attendance
    private int totalAttendance = 0;
    private ArrayList<String> attendanceDates = new ArrayList<>();

    // Study time tracking
    private int studyHours = 0;

    // ============================================================
    // CONSTRUCTOR
    // ============================================================
    public User(String name, String email, String username, String password) {
        this.name = name;
        this.email = email;
        this.username = username;
        this.password = password;
    }

    // ============================================================
    // ATTENDANCE FUNCTIONS
    // ============================================================
    public void markAttendance(String date) {
        attendanceDates.add(date);
        totalAttendance++;
    }

    public int getTotalAttendance() {
        return totalAttendance;
    }

    public ArrayList<String> getAttendanceDates() {
        return attendanceDates;
    }

    // ============================================================
    // STUDY HOURS
    // ============================================================
    public void addStudyHours(int hours) {
        if (hours > 0) {
            studyHours += hours;
        }else {
    FX.slow(Theme.RED + "[ INVALID HOURS ENTERED ]" + Theme.RESET);

}
    }

    public int getStudyHours() {
        return studyHours;
    }

    // ============================================================
    // GETTERS
    // ============================================================
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getUsername() { return username; }
    public String getPassword() { return password; }

    // ============================================================
    // SCI-FI USER DETAILS DISPLAY
    // ============================================================
    public void showUserDetails() {
        FX.clear();
        ConsoleUI.gap(2);

        ConsoleUI.center("[ USER PROFILE DATA ]", Theme.CYAN);
        FX.divider();
        ConsoleUI.gap(1);

        ConsoleUI.center("NAME        : " + name, Theme.BLUE);
        ConsoleUI.center("EMAIL       : " + email, Theme.BLUE);
        ConsoleUI.center("USERNAME    : " + username, Theme.BLUE);

        ConsoleUI.center("ATTENDANCE  : " + totalAttendance + " days", Theme.GREEN);
        ConsoleUI.center("STUDY HOURS : " + studyHours + " hrs", Theme.GREEN);

        ConsoleUI.gap(1);
        FX.divider();
        ConsoleUI.inputCenter("PRESS ENTER TO CONTINUE");
    }
}

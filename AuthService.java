import java.util.ArrayList;
import java.util.Scanner;

public class AuthService {

    private ArrayList<User> users = new ArrayList<>();
    private ArrayList<Staff> staffList = new ArrayList<>();
    private Scanner sc = new Scanner(System.in);

    // ===============================
    //  ADD DEFAULT STAFF
    // ===============================
    public void addDefaultStaff() {
        staffList.add(new Staff("Admin", "admin", "9192"));
        staffList.add(new Staff("Teacher", "Rohith", "1212"));
    }

    // ===============================
    //  REGISTER NEW USER
    // ===============================
    public User registerUser() {
        try {
            FX.clear();
            ConsoleUI.center("[ USER REGISTRATION ]", Theme.CYAN);
            FX.divider();

            String name = ConsoleUI.inputCenter("ENTER FULL NAME");
            String email = ConsoleUI.inputCenter("ENTER EMAIL");
            String username = ConsoleUI.inputCenter("CREATE USERNAME");
            String password = ConsoleUI.inputCenter("CREATE PASSWORD");

            User newUser = new User(name, email, username, password);
            users.add(newUser);

            FX.slow(Theme.GREEN + "[ REGISTRATION SUCCESSFUL ]" + Theme.RESET);
            Thread.sleep(700);
            return newUser;

        } catch (Exception e) { return null; }
    }

    // ===============================
    //  USER LOGIN (SCI-FI UI)
    // ===============================
    public User loginUser() {
    while (true) {
        try {
            FX.clear();
            ConsoleUI.gap(2);
            ConsoleUI.center("[ USER LOGIN ]", Theme.CYAN);
            FX.divider();

            // USERNAME
            String uname = ConsoleUI.inputCenter("ENTER USERNAME");

            // Check if username exists
            User found = null;
            for (User u : users) {
                if (u.getUsername().equals(uname)) {
                    found = u;
                    break;
                }
            }

            // USERNAME NOT FOUND
            if (found == null) {
                FX.slow(Theme.YELLOW + "[ USER NOT FOUND ]" + Theme.RESET);
                ConsoleUI.gap(1);

                ConsoleUI.center("1) TRY AGAIN", Theme.BLUE);
                ConsoleUI.center("2) REGISTER NEW ACCOUNT", Theme.BLUE);
                ConsoleUI.center("3) EXIT LOGIN", Theme.BLUE);

                int op = Integer.parseInt(ConsoleUI.inputCenter("CHOOSE OPTION"));
                if (op == 1) continue;
                if (op == 2) return null;  // caller will send user to registration
                return null;               // exit login
            }

            // PASSWORD
            String pass = ConsoleUI.inputCenter("ENTER PASSWORD");

            if (!found.getPassword().equals(pass)) {
                FX.slow(Theme.RED + "[ INCORRECT PASSWORD ]" + Theme.RESET);
                ConsoleUI.gap(1);

                ConsoleUI.center("1) TRY AGAIN", Theme.BLUE);
                ConsoleUI.center("2) EXIT LOGIN", Theme.BLUE);

                int op = Integer.parseInt(ConsoleUI.inputCenter("CHOOSE OPTION"));
                if (op == 1) continue;
                return null;
            }

            // LOGIN SUCCESSFUL
            FX.slow(Theme.GREEN + "[ ACCESS GRANTED ]" + Theme.RESET);
            Thread.sleep(800);
            return found;

        } catch (Exception e) {}
    }
}


    // ===============================
    //  STAFF LOGIN (SCI-FI UI)
    // ===============================
    public Staff staffLogin() {
    while (true) {
        try {
            FX.clear();
            ConsoleUI.gap(2);
            ConsoleUI.center("[ STAFF LOGIN ]", Theme.CYAN);
            FX.divider();

            String uname = ConsoleUI.inputCenter("ENTER STAFF USERNAME");

            // find staff
            Staff found = null;
            for (Staff s : staffList) {
                if (s.getStaffUser().equals(uname)) {
                    found = s;
                    break;
                }
            }

            // Username not found
            if (found == null) {
                FX.slow(Theme.YELLOW + "[ STAFF NOT FOUND ]" + Theme.RESET);

                ConsoleUI.center("1) TRY AGAIN", Theme.BLUE);
                ConsoleUI.center("2) BACK TO MAIN MENU", Theme.BLUE);

                int op = Integer.parseInt(ConsoleUI.inputCenter("CHOOSE OPTION"));
                if (op == 1) continue;
                return null;  // exit staff login
            }

            // Password check
            String pass = ConsoleUI.inputCenter("ENTER STAFF PASSWORD");

            if (!found.getStaffPass().equals(pass)) {
                FX.slow(Theme.RED + "[ INCORRECT PASSWORD ]" + Theme.RESET);

                ConsoleUI.center("1) TRY AGAIN", Theme.BLUE);
                ConsoleUI.center("2) BACK TO MAIN MENU", Theme.BLUE);

                int op = Integer.parseInt(ConsoleUI.inputCenter("CHOOSE OPTION"));
                if (op == 1) continue;
                return null;
            }

            // Success
            FX.slow(Theme.GREEN + "[ STAFF ACCESS GRANTED ]" + Theme.RESET);
            Thread.sleep(800);
            return found;

        } catch (Exception e) {}
    }
}


    // ===============================
    //  GET USERS LIST
    // ===============================
    public ArrayList<User> getUsers() {
        return users;
    }
}

import java.util.ArrayList;
import java.util.Scanner;

public class SchoolManagementSystem {

    public static void main(String[] args) {

        try {
            IntroAnimation.showIntro();
        } catch (Exception e) {}

        Scanner sc = new Scanner(System.in);
        AuthService auth = new AuthService();
        PaymentService paymentService = new PaymentService();
        Dashboard dashboard = new Dashboard();

        auth.addDefaultStaff(); 

        ArrayList<Course> courses = new ArrayList<>();
        courses.add(new Course(1, "Java Full Stack", 5000, "3 Months"));
        courses.add(new Course(2, "Python Data Science", 7000, "4 Months"));
        courses.add(new Course(3, "Web Development", 4000, "3 Months"));

        ArrayList<Payment> payments = new ArrayList<>();

        while (true) {
            try {
                FX.clear();
                ConsoleUI.gap(2);
                ConsoleUI.center("[ SYSTEM CONTROL PANEL ]", Theme.CYAN);
                FX.divider();
                ConsoleUI.gap(1);

                ConsoleUI.center("1) USER LOGIN", Theme.BLUE);
                ConsoleUI.center("2) REGISTER NEW USER", Theme.BLUE);
                ConsoleUI.center("3) STAFF LOGIN", Theme.BLUE);
                ConsoleUI.center("4) EXIT SYSTEM", Theme.BLUE);
                ConsoleUI.gap(1);

                String choiceStr = ConsoleUI.inputCenter("ENTER YOUR CHOICE");
                int choice = Integer.parseInt(choiceStr);

                // ================================
                // 1) EXISTING USER LOGIN
                // ================================
                if (choice == 1) {

                    User loginUser = auth.loginUser();
                    if (loginUser == null) continue;

                    Payment payment = null;
                    for (Payment pay : payments) {
                        if (pay.getUser() == loginUser) {
                            payment = pay;
                            break;
                        }
                    }

                    if (payment != null && payment.getRemainingAmount() > 0) {
                        FX.clear();
                        ConsoleUI.gap(2);
                        ConsoleUI.center("[ PENDING PAYMENT DETECTED ]", Theme.YELLOW);
                        FX.divider();
                        ConsoleUI.center("Remaining Amount: ₹" + payment.getRemainingAmount(), Theme.CYAN);
                        ConsoleUI.gap(1);

                        ConsoleUI.center("1) PAY REMAINING", Theme.BLUE);
                        ConsoleUI.center("2) GO TO DASHBOARD", Theme.BLUE);

                        String optStr = ConsoleUI.inputCenter("ENTER OPTION");
                        int opt = Integer.parseInt(optStr);

                        if (opt == 1) paymentService.payRemaining(payment);
                    }

                    dashboard.showDashboard(loginUser, payment);
                }

                // ================================
                // 2) NEW USER REGISTRATION
                // ================================
                else if (choice == 2) {

                    User newUser = auth.registerUser();

                    FX.clear();
                    ConsoleUI.gap(2);
                    ConsoleUI.center("[ COURSE SELECTION ]", Theme.CYAN);
                    FX.divider();
                    ConsoleUI.gap(1);

                    for (Course c : courses) {
                        ConsoleUI.center(c.getCourseId() + ") " + c.getCourseName()
                            + " - ₹" + c.getPrice() + " (" + c.getDuration() + ")", Theme.BLUE);
                    }

                    int id = Integer.parseInt(ConsoleUI.inputCenter("SELECT COURSE ID"));

                    Course selected = null;
                    for (Course c : courses) {
                        if (c.getCourseId() == id) {
                            selected = c;
                            break;
                        }
                    }

                    if (selected == null) {
                        FX.slow(Theme.RED + "[ INVALID COURSE ID ]" + Theme.RESET);
                        Thread.sleep(800);
                        continue;
                    }

                    Payment p = paymentService.startPayment(newUser, selected);
                    payments.add(p);

                    dashboard.showDashboard(newUser, p);
                }

                // ================================
                // 3) STAFF LOGIN
                // ================================
                else if (choice == 3) {

                    Staff st = auth.staffLogin();
                    if (st == null) continue;

                    StaffDashboard sd = new StaffDashboard();
                    sd.showStaffPanel(auth.getUsers(), payments);
                }

                // ================================
                // 4) EXIT
                // ================================
                else if (choice == 4) {
                    FX.clear();
                    ConsoleUI.gap(3);
                    ConsoleUI.center("[ SHUTTING DOWN SYSTEM... ]", Theme.PURPLE);
                    FX.loadingBar();
                    ConsoleUI.center("GOODBYE!", Theme.CYAN);
                    break;
                }

                else {
                    FX.slow(Theme.RED + "[ INVALID CHOICE ]" + Theme.RESET);
                    Thread.sleep(500);
                }

            } catch (Exception e) {
    FX.slow(Theme.RED + "[ INVALID HOURS ENTERED ]" + Theme.RESET);

}
        }

        sc.close();
    }
}

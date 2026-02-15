import java.util.ArrayList;
import java.util.Scanner;

public class StaffDashboard {

    Scanner sc = new Scanner(System.in);

    public void showStaffPanel(ArrayList<User> users, ArrayList<Payment> payments) {
        while (true) {
            try {
                FX.clear();
                ConsoleUI.gap(2);
                ConsoleUI.center("[ STAFF CONTROL PANEL ]", Theme.CYAN);
                FX.divider();
                ConsoleUI.gap(1);

                ConsoleUI.center("1) VIEW ALL STUDENTS", Theme.BLUE);
                ConsoleUI.center("2) VIEW STUDENTS WITH PENDING FEES", Theme.BLUE);
                ConsoleUI.center("3) VIEW COMPLETED PAYMENTS", Theme.BLUE);
                ConsoleUI.center("4) SEARCH STUDENT", Theme.BLUE);
                ConsoleUI.center("5) BACK", Theme.BLUE);
                ConsoleUI.gap(1);

                int choice = Integer.parseInt(ConsoleUI.inputCenter("ENTER OPTION"));

                switch (choice) {
                    case 1:
                        viewAllStudents(users, payments);
                        break;

                    case 2:
                        viewPendingFees(users, payments);
                        break;

                    case 3:
                        viewCompletedPayments(users, payments);
                        break;

                    case 4:
                        searchStudent(users, payments);
                        break;

                    case 5:
                        return;

                    default:
                        FX.slow(Theme.RED + "[ INVALID OPTION ]" + Theme.RESET);
                        Thread.sleep(500);
                }
            } catch (Exception e) {
    FX.slow(Theme.RED + "[ INVALID HOURS ENTERED ]" + Theme.RESET);

}
        }
    }

    private Payment getUserPayment(User user, ArrayList<Payment> payments) {
        for (Payment p : payments) {
            if (p.getUser() == user)
                return p;
        }
        return null;
    }

    // ==========================================================
    // VIEW ALL STUDENTS (SCI-FI UI)
    // ==========================================================
    private void viewAllStudents(ArrayList<User> users, ArrayList<Payment> payments) {
        FX.clear();
        ConsoleUI.gap(2);
        ConsoleUI.center("[ ALL STUDENTS ]", Theme.CYAN);
        FX.divider();
        ConsoleUI.gap(1);

        for (User u : users) {
            ConsoleUI.center("NAME: " + u.getName(), Theme.BLUE);
            ConsoleUI.center("EMAIL: " + u.getEmail(), Theme.BLUE);
            ConsoleUI.center("USERNAME: " + u.getUsername(), Theme.BLUE);

            Payment p = getUserPayment(u, payments);
            if (p != null) {
                ConsoleUI.center("COURSE: " + p.getCourse().getCourseName(), Theme.PURPLE);
                ConsoleUI.center("PAID: ₹" + p.getAmountPaid(), Theme.GREEN);
                ConsoleUI.center("REMAINING: ₹" + p.getRemainingAmount(), Theme.YELLOW);
            }

            FX.divider();
        }

        ConsoleUI.inputCenter("PRESS ENTER TO RETURN");
    }

    // ==========================================================
    // VIEW STUDENTS WITH PENDING FEES
    // ==========================================================
    private void viewPendingFees(ArrayList<User> users, ArrayList<Payment> payments) {
        FX.clear();
        ConsoleUI.gap(2);
        ConsoleUI.center("[ STUDENTS WITH PENDING FEES ]", Theme.CYAN);
        FX.divider();
        ConsoleUI.gap(1);

        boolean found = false;

        for (User u : users) {
            Payment p = getUserPayment(u, payments);

            if (p != null && p.getRemainingAmount() > 0) {
                found = true;

                ConsoleUI.center("NAME: " + u.getName(), Theme.BLUE);
                ConsoleUI.center("USERNAME: " + u.getUsername(), Theme.BLUE);
                ConsoleUI.center("REMAINING FEES: ₹" + p.getRemainingAmount(), Theme.YELLOW);
                FX.divider();
            }
        }

        if (!found) {
            ConsoleUI.center("[ NO PENDING FEES FOUND ]", Theme.GREEN);
        }

        ConsoleUI.inputCenter("PRESS ENTER TO RETURN");
    }

    // ==========================================================
    // VIEW STUDENTS WHO COMPLETED PAYMENT
    // ==========================================================
    private void viewCompletedPayments(ArrayList<User> users, ArrayList<Payment> payments) {
        FX.clear();
        ConsoleUI.gap(2);
        ConsoleUI.center("[ PAYMENT COMPLETED STUDENTS ]", Theme.CYAN);
        FX.divider();
        ConsoleUI.gap(1);

        boolean found = false;

        for (User u : users) {
            Payment p = getUserPayment(u, payments);

            if (p != null && p.getRemainingAmount() == 0) {
                found = true;

                ConsoleUI.center("NAME: " + u.getName(), Theme.BLUE);
                ConsoleUI.center("USERNAME: " + u.getUsername(), Theme.BLUE);
                ConsoleUI.center("STATUS: PAYMENT COMPLETE ✔", Theme.GREEN);
                FX.divider();
            }
        }

        if (!found) {
            ConsoleUI.center("[ NO COMPLETED PAYMENTS FOUND ]", Theme.YELLOW);
        }

        ConsoleUI.inputCenter("PRESS ENTER TO RETURN");
    }

    // ==========================================================
    // SEARCH STUDENT
    // ==========================================================
    private void searchStudent(ArrayList<User> users, ArrayList<Payment> payments) {

        FX.clear();
        ConsoleUI.gap(2);
        ConsoleUI.center("[ SEARCH STUDENT ]", Theme.CYAN);
        FX.divider();
        ConsoleUI.gap(1);

        String search = ConsoleUI.inputCenter("ENTER USERNAME");

        for (User u : users) {
            if (u.getUsername().equals(search)) {
                ConsoleUI.center("[ STUDENT FOUND ]", Theme.GREEN);
                FX.divider();

                ConsoleUI.center("NAME: " + u.getName(), Theme.BLUE);
                ConsoleUI.center("EMAIL: " + u.getEmail(), Theme.BLUE);
                ConsoleUI.center("USERNAME: " + u.getUsername(), Theme.BLUE);

                Payment p = getUserPayment(u, payments);
                if (p != null) {
                    ConsoleUI.center("COURSE: " + p.getCourse().getCourseName(), Theme.PURPLE);
                    ConsoleUI.center("PAID: ₹" + p.getAmountPaid(), Theme.GREEN);
                    ConsoleUI.center("REMAINING: ₹" + p.getRemainingAmount(), Theme.YELLOW);
                }

                ConsoleUI.inputCenter("PRESS ENTER TO RETURN");
                return;
            }
        }

        ConsoleUI.center("[ NO STUDENT FOUND ]", Theme.RED);
        ConsoleUI.inputCenter("PRESS ENTER TO RETURN");
    }
}

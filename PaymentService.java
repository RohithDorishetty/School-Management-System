import java.util.Scanner;

public class PaymentService {

    private Scanner sc = new Scanner(System.in);

    // ===================================================
    // START PAYMENT (with payment modes)
    // ===================================================
    public Payment startPayment(User user, Course course) {
        Payment payment = new Payment(user, course);

        FX.clear();
        ConsoleUI.center("--- PAYMENT SECTION ---", Theme.CYAN);
        ConsoleUI.gap(1);

        ConsoleUI.center("Course: " + course.getCourseName(), Theme.BLUE);
        ConsoleUI.center("Total Price: ₹" + course.getPrice(), Theme.BLUE);
        ConsoleUI.gap(2);

        while (payment.getRemainingAmount() > 0) {

            ConsoleUI.center("SELECT PAYMENT MODE", Theme.PURPLE);
            ConsoleUI.center("1) UPI", Theme.CYAN);
            ConsoleUI.center("2) Net Banking", Theme.CYAN);
            ConsoleUI.center("3) Card (Debit/Credit)", Theme.CYAN);
            ConsoleUI.center("4) Demand Draft (DD)", Theme.CYAN);
            ConsoleUI.center("5) Cash", Theme.CYAN);

            int mode = Integer.parseInt(ConsoleUI.inputCenter("Choose Option"));

            String modeName = switch (mode) {
                case 1 -> "UPI";
                case 2 -> "Net Banking";
                case 3 -> "Card";
                case 4 -> "Demand Draft (DD)";
                case 5 -> "Cash";
                default -> "Unknown";
            };

            ConsoleUI.center("You selected: " + modeName, Theme.GREEN);
            ConsoleUI.gap(1);

            double amt = Double.parseDouble(ConsoleUI.inputCenter("Enter Amount: ₹"));

            try {
                payment.makePaymentAnimated(amt, modeName);
            } catch (Exception e) {}

            if (payment.getRemainingAmount() > 0) {
                ConsoleUI.center("Remaining: ₹" + payment.getRemainingAmount(), Theme.YELLOW);
                ConsoleUI.center("You can pay remaining later.", Theme.CYAN);
                break;
            }
        }
        try {
    FX.slow(Theme.GREEN + "[ PAYMENT PROCESS COMPLETED ]" + Theme.RESET);
} catch (Exception e) {}

        
        return payment;
    }

    // ===================================================
    // PAY REMAINING AMOUNT
    // ===================================================
    public void payRemaining(Payment payment) {

        FX.clear();
        ConsoleUI.center("--- PAY REMAINING AMOUNT ---", Theme.CYAN);
        ConsoleUI.gap(1);

        ConsoleUI.center("Remaining: ₹" + payment.getRemainingAmount(), Theme.YELLOW);
        ConsoleUI.gap(1);

        ConsoleUI.center("SELECT PAYMENT MODE", Theme.PURPLE);
        ConsoleUI.center("1) UPI", Theme.CYAN);
        ConsoleUI.center("2) Net Banking", Theme.CYAN);
        ConsoleUI.center("3) Card", Theme.CYAN);
        ConsoleUI.center("4) Demand Draft (DD)", Theme.CYAN);
        ConsoleUI.center("5) Cash", Theme.CYAN);

        int mode = Integer.parseInt(ConsoleUI.inputCenter("Choose Option"));

        String modeName = switch (mode) {
            case 1 -> "UPI";
            case 2 -> "Net Banking";
            case 3 -> "Card";
            case 4 -> "Demand Draft (DD)";
            case 5 -> "Cash";
            default -> "Unknown";
        };

        double amt = Double.parseDouble(ConsoleUI.inputCenter("Enter Amount: ₹"));

        try {
            payment.makePaymentAnimated(amt, modeName);
        } catch (Exception e) {}
    }

}

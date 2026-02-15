public class Payment {

    private User user;
    private Course course;
    private double amountPaid;
    private double remainingAmount;

    public Payment(User user, Course course) {
        this.user = user;
        this.course = course;
        this.amountPaid = 0;
        this.remainingAmount = course.getPrice();
    }

    public void makePaymentAnimated(double amt, String mode) throws InterruptedException {

        if (amt <= 0) {
            FX.slow(Theme.RED + "[ INVALID AMOUNT ]" + Theme.RESET);
            return;
        }

        if (amt > remainingAmount) {
            FX.slow(Theme.YELLOW + "[ AMOUNT EXCEEDS REMAINING — ADJUSTED ]" + Theme.RESET);
            amt = remainingAmount;
        }

        amountPaid += amt;
        remainingAmount -= amt;

        FX.slow(Theme.CYAN + "[ PAYMENT MODE: " + mode.toUpperCase() + " ]" + Theme.RESET);
        FX.slow(Theme.GREEN + "[ PAYMENT SUCCESSFUL ]" + Theme.RESET);

        ConsoleUI.center("PAID NOW : ₹" + amt, Theme.GREEN);
        ConsoleUI.center("TOTAL    : ₹" + amountPaid, Theme.BLUE);
        ConsoleUI.center("LEFT     : ₹" + remainingAmount, Theme.YELLOW);

        FX.divider();
    }

    @Deprecated
    public void makePayment(double amt) {
        try {
            makePaymentAnimated(amt, "UNKNOWN");
        } catch (Exception e) {}
    }

    public Course getCourse() {
        return course;
    }

    public User getUser() {
        return user;
    }

    public double getRemainingAmount() {
        return remainingAmount;
    }

    public double getAmountPaid() {
        return amountPaid;
    }
}

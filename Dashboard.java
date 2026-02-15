public class Dashboard {

    public void showDashboard(User user, Payment payment) {
        try {
            FX.clear();
            ConsoleUI.gap(2);

            // Title
            ConsoleUI.center("[ STUDENT COMMAND CENTER ]", Theme.CYAN);
            FX.divider();
            ConsoleUI.gap(1);

            // USER DETAILS
            ConsoleUI.center("NAME      : " + user.getName(), Theme.BLUE);
            ConsoleUI.center("EMAIL     : " + user.getEmail(), Theme.BLUE);
            ConsoleUI.center("USERNAME  : " + user.getUsername(), Theme.BLUE);

            ConsoleUI.gap(1);

            // ATTENDANCE (future feature placeholder)
            ConsoleUI.center("TOTAL ATTENDANCE : " + user.getTotalAttendance() + " days", Theme.GREEN);

            // STUDY HOURS
            ConsoleUI.center("STUDY HOURS      : " + user.getStudyHours() + " hrs", Theme.GREEN);

            ConsoleUI.gap(1);

            // PAYMENT DETAILS
            if (payment != null) {
                ConsoleUI.center("COURSE     : " + payment.getCourse().getCourseName(), Theme.PURPLE);
                ConsoleUI.center("PAID AMOUNT: ₹" + payment.getAmountPaid(), Theme.GREEN);
                ConsoleUI.center("REMAINING  : ₹" + payment.getRemainingAmount(), Theme.YELLOW);

                if (payment.getRemainingAmount() > 0) {
                    ConsoleUI.gap(1);
                    ConsoleUI.center("[ PENDING PAYMENT DETECTED ]", Theme.YELLOW);
                } else {
                    ConsoleUI.gap(1);
                    ConsoleUI.center("[ PAYMENT COMPLETE ]", Theme.GREEN);
                }
            }

            ConsoleUI.gap(2);
            ConsoleUI.center("PRESS ENTER TO RETURN", Theme.CYAN);
            ConsoleUI.inputCenter("");

        } catch (Exception e) {}
    }
}

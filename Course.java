public class Course {

    private int courseId;
    private String courseName;
    private double price;
    private String duration;

    public Course(int courseId, String courseName, double price, String duration) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.price = price;
        this.duration = duration;
    }

    public int getCourseId() {
        return courseId;
    }

    public String getCourseName() {
        return courseName;
    }

    public double getPrice() {
        return price;
    }

    public String getDuration() {
        return duration;
    }

    // ============================================================
    // SCI-FI COURSE DETAILS DISPLAY
    // ============================================================
    public void showDetails() {
        ConsoleUI.center("COURSE ID : " + courseId, Theme.BLUE);
        ConsoleUI.center("NAME      : " + courseName, Theme.PURPLE);
        ConsoleUI.center("PRICE     : ₹" + price, Theme.GREEN);
        ConsoleUI.center("DURATION  : " + duration, Theme.CYAN);
        FX.divider();
    }
}

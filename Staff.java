public class Staff {
    private String staffName;
    private String staffUser;
    private String staffPass;

    public Staff(String name, String username, String password) {
        this.staffName = name;
        this.staffUser = username;
        this.staffPass = password;
    }

    public String getStaffName() {
        return staffName;
    }

    public String getStaffUser() {
        return staffUser;
    }

    public String getStaffPass() {
        return staffPass;
    }
}

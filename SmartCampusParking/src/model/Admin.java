package model;

public class Admin {

    private String adminId;
    private String username;
    private String password;

    // Constructor
    public Admin(String adminId, String username, String password) {
        this.adminId = adminId;
        this.username = username;
        this.password = password;
    }

    // Getter methods
    public String getAdminId() {
        return adminId;
    }

    public String getUsername() {
        return username;
    }

    // Login method
    public boolean login(String enteredUsername, String enteredPassword) {

        if (this.username.equals(enteredUsername) &&
            this.password.equals(enteredPassword)) {

            return true;
        }

        return false;
    }

    // Display admin details
    public void displayAdminDetails() {
        System.out.println("\n========== ADMIN DETAILS ==========");
        System.out.println("Admin ID: " + adminId);
        System.out.println("Username: " + username);
        System.out.println("===================================");
    }
}
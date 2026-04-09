import java.util.*;

public class UserService {

    private List<User> users = new ArrayList<>();
    private User loggedInUser = null;

    // ✅ Register
    public void register(String username, String password, String email) {

        for (User u : users) {
            if (u.getUsername().equals(username)) {
                System.out.println(" Username already exists!");
                return;
            }
        }

        users.add(new User(username, password, email));
        System.out.println("✅ Registration Successful!");
    }

    // ✅ Login
    public boolean login(String username, String password) {

        for (User u : users) {
            if (u.getUsername().equals(username) &&
                u.getPassword().equals(password)) {

                loggedInUser = u;
                System.out.println(" Login Successful!");
                return true;
            }
        }

        System.out.println(" Invalid Credentials!");
        return false;
    }

    // ✅ View Profile
    public void viewProfile() {

        if (loggedInUser == null) {
            System.out.println(" Please login first!");
            return;
        }

        System.out.println("\n===== USER PROFILE =====");
        System.out.println("Username: " + loggedInUser.getUsername());
        System.out.println("Email: " + loggedInUser.getEmail());
    }

    // ✅ Show All Users
    public void showAllUsers() {

        if (users.isEmpty()) {
            System.out.println(" No users registered!");
            return;
        }

        System.out.println("\n===== REGISTERED USERS =====");

        for (User u : users) {
            System.out.println("Username: " + u.getUsername() +
              " | Email: " + u.getEmail());
        }
    }
    public List<User> getAllUsers() {
    return users;
}

    public User getLoggedInUser() {
        return loggedInUser;
    }
}
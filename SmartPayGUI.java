import javax.swing.*;
import java.awt.*;

public class SmartPayGUI {

    private JFrame frame;
    private JTextArea outputArea;

    private UserService userService;
    private BankAccount account;

    public SmartPayGUI() {

        userService = new UserService();
        account = new BankAccount("ACC123");

        frame = new JFrame("SmartPay System");
        frame.setSize(600, 550);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        JLabel title = new JLabel("💳 SmartPay System", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setOpaque(true);
        title.setBackground(new Color(30, 144, 255));
        title.setForeground(Color.WHITE);
        title.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        outputArea = new JTextArea();
        outputArea.setEditable(false);
        outputArea.setFont(new Font("Consolas", Font.PLAIN, 14));
        JScrollPane scroll = new JScrollPane(outputArea);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 3, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JButton registerBtn = createButton("Register");
        JButton loginBtn = createButton("Login");
        JButton profileBtn = createButton("View Profile");
        JButton depositBtn = createButton("Deposit");
        JButton balanceBtn = createButton("Check Balance");
        JButton usersBtn = createButton("Show Users");
        JButton clearBtn = createButton("Clear Output");

        panel.add(registerBtn);
        panel.add(loginBtn);
        panel.add(profileBtn);
        panel.add(depositBtn);
        panel.add(balanceBtn);
        panel.add(usersBtn);
        panel.add(clearBtn);

        registerBtn.addActionListener(e -> {
            String username = JOptionPane.showInputDialog(frame, "Enter Username");
            String password = JOptionPane.showInputDialog(frame, "Enter Password");
            String email = JOptionPane.showInputDialog(frame, "Enter Email");

            userService.register(username, password, email);
            outputArea.append(" Registered: " + username + "\n");
        });

        loginBtn.addActionListener(e -> {
            String username = JOptionPane.showInputDialog(frame, "Enter Username");
            String password = JOptionPane.showInputDialog(frame, "Enter Password");

            if (userService.login(username, password)) {
                outputArea.append(" Login Successful\n");
            } else {
                outputArea.append(" Login Failed\n");
            }
        });


        profileBtn.addActionListener(e -> {
            User u = userService.getLoggedInUser();

            if (u == null) {
                outputArea.append(" Login first!\n");
            } else {
                outputArea.append("\n=== PROFILE ===\n");
                outputArea.append("Username: " + u.getUsername() + "\n");
                outputArea.append("Email: " + u.getEmail() + "\n");
            }
        });

        depositBtn.addActionListener(e -> {
            if (userService.getLoggedInUser() == null) {
                outputArea.append(" Login first!\n");
                return;
            }

            String amtStr = JOptionPane.showInputDialog(frame, "Enter Amount");
            double amt = Double.parseDouble(amtStr);

            account.deposit(amt);
            outputArea.append(" Deposited: " + amt + "\n");
        });

        balanceBtn.addActionListener(e -> {
            if (userService.getLoggedInUser() == null) {
                outputArea.append(" Login first!\n");
                return;
            }

            outputArea.append(" Balance: " + account.getBalance() + "\n");
        });

        usersBtn.addActionListener(e -> {
            outputArea.append("\n=== REGISTERED USERS ===\n");

            for (User u : userService.getAllUsers()) {
                outputArea.append(" " + u.getUsername() +
                        " | " + u.getEmail() + "\n");
            }
        });

        clearBtn.addActionListener(e -> {
            outputArea.setText("");
        });

        frame.add(title, BorderLayout.NORTH);
        frame.add(panel, BorderLayout.WEST);
        frame.add(scroll, BorderLayout.CENTER);

        frame.setVisible(true);
    }

    private JButton createButton(String text) {
        JButton btn = new JButton(text);
        btn.setFocusPainted(false);
        btn.setBackground(new Color(240, 248, 255));
        btn.setFont(new Font("Arial", Font.BOLD, 13));
        return btn;
    }

    public static void main(String[] args) {
        new SmartPayGUI();
    }
}
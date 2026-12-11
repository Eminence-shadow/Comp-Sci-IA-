import java.awt.*;
import javax.swing.*; 

public class App {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Competition Organizer");
        frame.setSize(800,600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        CardLayout cardLayout = new CardLayout();
        JPanel containerPanel = new JPanel(cardLayout);

        JPanel loginTest = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(6, 8, 6, 8);

        // Row 0: Title across 2 columns
        JLabel titleLabel = new JLabel("Competition Organizer Login");
        titleLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
        gbc.gridx = 0;
        gbc.gridy = 0;
        gbc.gridwidth = 2;
        gbc.anchor = GridBagConstraints.CENTER;
        loginTest.add(titleLabel, gbc);

        // Reset span and set left alignment for form rows
        gbc.gridwidth = 1;
        gbc.anchor = GridBagConstraints.WEST;

        // Row 1: Username
        JTextField usernameField = new JTextField(15);
        gbc.gridx = 0;
        gbc.gridy = 1;
        gbc.weightx = 0.0;
        gbc.fill = GridBagConstraints.NONE;
        loginTest.add(new JLabel("Username:"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 1;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        loginTest.add(usernameField, gbc);

        // Row 2: Password
        JPasswordField passwordField = new JPasswordField(15);
        gbc.gridx = 0;
        gbc.gridy = 2;
        gbc.weightx = 0.0;
        gbc.fill = GridBagConstraints.NONE;
        loginTest.add(new JLabel("Password:"), gbc);

        gbc.gridx = 1;
        gbc.gridy = 2;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        loginTest.add(passwordField, gbc);

        // Row 3: Login button across 2 columns
        JButton loginBtn = new JButton("View Dashboard");
        gbc.gridx = 0;
        gbc.gridy = 3;
        gbc.gridwidth = 2;
        gbc.weightx = 1.0;
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.insets = new Insets(12, 8, 0, 8);
        loginTest.add(loginBtn, gbc);

        JPanel homePage = new JPanel();
        homePage.add(new JLabel("Competition Dashboard"));
        JButton goToScheduleBtn = new JButton("View Schdule");
        homePage.add(goToScheduleBtn);

        JPanel schedulePage = new JPanel();
        schedulePage.add(new JLabel("Competition Schedule"));
        JButton backBtn = new JButton("Back to Home");
        schedulePage.add(backBtn);

        containerPanel.add(loginTest, "LOGIN");
        containerPanel.add(homePage, "HOME");
        containerPanel.add(schedulePage, "SCHEDULE");

        loginBtn.addActionListener(e -> cardLayout.show(containerPanel, "HOME"));
        goToScheduleBtn.addActionListener(e -> cardLayout.show(containerPanel, "SCHEDULE"));
        backBtn.addActionListener(e -> cardLayout.show(containerPanel, "HOME"));

        frame.add(containerPanel);
        frame.setVisible(true);
    }
}

import java.awt.*;
import javax.swing.*; 

public class App {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Competition Organizer");
        frame.setSize(800,600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        //my try

        CardLayout cardLayout = new CardLayout();
        JPanel containerPanel = new JPanel(cardLayout);

        //Login Card
        JPanel loginTest = new JPanel();
        loginTest.add(new JLabel("Login Page"));
        JTextField usernameField = new JTextField(20);
        JPasswordField passwordField = new JPasswordField(20);
        loginTest.add(new JLabel("Username:"));
        loginTest.add(usernameField);
        loginTest.add(new JLabel("Password:"));
        loginTest.add(passwordField);
        JButton loginBtn = new JButton("View Dashboard");
        loginTest.add(loginBtn);

        /* JPanel homePage = new JPanel();
        homePage.add(new JLabel("Competition Dashboard"));
        JButton goToScheduleBtn = new JButton("View Schdule");
        homePage.add(goToScheduleBtn); */

        //Dashboard Card
        JPanel dashboardPage = new JPanel();
        dashboardPage.add(new JLabel("Competition Dashboard"));
        JButton goToScheduleBtn = new JButton("View Schedule");
        dashboardPage.add(goToScheduleBtn);
        JButton backToLoginBtn = new JButton("Back to Login");
        dashboardPage.add(backToLoginBtn);

        //Schedule Card
        JPanel schedulePage = new JPanel();
        schedulePage.add(new JLabel("Competition Schedule"));
        JButton backBtn = new JButton("Back to Dashboard");
        schedulePage.add(backBtn);

        //Assignes each card a unique name
        containerPanel.add(loginTest, "LOGIN");
        //containerPanel.add(homePage, "HOME");
        containerPanel.add(dashboardPage, "DASHBOARD");
        containerPanel.add(schedulePage, "SCHEDULE");
        
        //Assigns each button an action listener to switch between cards
        loginBtn.addActionListener(e -> cardLayout.show(containerPanel, "DASHBOARD"));
        goToScheduleBtn.addActionListener(e -> cardLayout.show(containerPanel, "SCHEDULE"));
        backBtn.addActionListener(e -> cardLayout.show(containerPanel, "DASHBOARD"));
        backToLoginBtn.addActionListener(e -> cardLayout.show(containerPanel, "LOGIN"));

        //Other essentials
        frame.add(containerPanel);
        frame.setVisible(true);
    }
}

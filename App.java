import java.awt.*;
import javax.swing.*; 

public class App {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Competition Organizer");
        frame.setSize(800,600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        CardLayout cardLayout = new CardLayout();
        JPanel containerPanel = new JPanel(cardLayout);

        JPanel homePage = new JPanel();
        homePage.add(new JLabel("Competition Dashboard"));
        JButton goToScheduleBtn = new JButton("View Schdule");
        homePage.add(goToScheduleBtn);

        JPanel schedulePage = new JPanel();
        schedulePage.add(new JLabel("Competition Schedule"));
        JButton backBtn = new JButton("Back to Home");
        schedulePage.add(backBtn);

        containerPanel.add(homePage, "HOME");
        containerPanel.add(schedulePage, "SCHEDULE");

        goToScheduleBtn.addActionListener(e -> cardLayout.show(containerPanel, "SCHEDULE"));
        backBtn.addActionListener(e -> cardLayout.show(containerPanel, "HOME"));

        frame.add(containerPanel);
        frame.setVisible(true);
    }
}

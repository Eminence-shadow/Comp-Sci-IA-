import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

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

        //JPanel homePage = new JPanel();
        //homePage.add(new JLabel("Competition Dashboard"));
        //JButton goToScheduleBtn = new JButton("View Schdule");
        //homePage.add(goToScheduleBtn);

        //Dashboard Card
        JPanel dashboardPage = new JPanel(new BorderLayout(10, 10));
        dashboardPage.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        //Title and Logout Button
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.add(new JLabel("Competition Dashboard"), BorderLayout.WEST);

        JButton logoutBtn = new JButton("Logout");
        logoutBtn.addActionListener(e -> System.exit(0));
        topBar.add(logoutBtn, BorderLayout.EAST);
        dashboardPage.add(topBar, BorderLayout.NORTH);

        //Sidebar: Key buttons
        JPanel sidebar = new JPanel(new GridLayout(0, 1, 6, 6));
        JButton dashboardBtn = new JButton("Dashboard");
        JButton goToScheduleBtn = new JButton("View Schedule");
        JButton reportBtn = new JButton("Generate Report");
        JButton notificationsBtn = new JButton("Notifications");

        sidebar.add(dashboardBtn);
        sidebar.add(goToScheduleBtn);
        sidebar.add(reportBtn);
        sidebar.add(notificationsBtn);
        dashboardPage.add(sidebar, BorderLayout.WEST);

        //Center Area: top action buttons and competition table
        JPanel centerPanel = new JPanel(new BorderLayout(8, 8));
        
        JPanel topActions = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 0));
        JButton sortBtn = new JButton("Sort Competitions by Date");
        JButton filterBtn = new JButton("Filter Competitions");
        JButton manageBtn = new JButton("Manage Competitions (Admin Only)");

        topActions.add(sortBtn);
        topActions.add(filterBtn);
        topActions.add(manageBtn);
        centerPanel.add(topActions, BorderLayout.NORTH);

        String[] columns = {"Competition Name", "Deadline", "Status"};
        DefaultTableModel tableModel = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tableModel.addRow(new Object[]{"FIU Competition", "2026-10-20", "Open"});
        tableModel.addRow(new Object[]{"FIU Competition", "2026-10-20", "Open"});
        tableModel.addRow(new Object[]{"FIU Competition", "2026-10-20", "Open"});

        JTable competitionsTable = new JTable(tableModel);
        centerPanel.add(new JScrollPane(competitionsTable), BorderLayout.CENTER);
        dashboardPage.add(centerPanel, BorderLayout.CENTER);



        JPanel schedulePage = new JPanel();
        schedulePage.add(new JLabel("Competition Schedule"));
        //JButton backBtn = new JButton("Back to Home");
        //schedulePage.add(backBtn);

        //MANAGEMENT PAGE
        JPanel managePage = new JPanel(new BorderLayout(10, 10));
        //managePage.add(new JLabel("Competition Management"));
        managePage.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        //Top Title
        JPanel topManage = new JPanel(new BorderLayout());
        topManage.add(new JLabel("Competition Management"), BorderLayout.CENTER);
        managePage.add(topManage, BorderLayout.NORTH);

        //Side Bar with add, delete and return btns.
        JPanel sideManage = new JPanel(new GridLayout(0, 1, 6, 6));
        JButton addBtn = new JButton("Add Competition");
        JButton deleteBtn = new JButton("Delete Competition");
        JButton returnToDashboardBtn = new JButton("Return to Dashboard");
        sideManage.add(addBtn);
        sideManage.add(deleteBtn);
        sideManage.add(returnToDashboardBtn);
        managePage.add(sideManage, BorderLayout.WEST);

        //Center Panel 
        JPanel centerManage = new JPanel(new BorderLayout(8, 8));

        //Search bar
        JPanel searchBar = new JPanel(new BorderLayout(6, 0));
        JTextField searchField = new JTextField();
        JButton searchBtn = new JButton("Search");
        searchBar.add(new JLabel("Search Competitions: "), BorderLayout.WEST);
        searchBar.add(searchField, BorderLayout.CENTER);
        searchBar.add(searchBtn, BorderLayout.EAST);
        
        centerManage.add(searchBar, BorderLayout.NORTH);

        //Competition list below
        DefaultListModel<String> listModel = new DefaultListModel<>();
        listModel.addElement("FIU Competition");
        listModel.addElement("Competition 2");
        listModel.addElement("Competition 3");
        
        JList<String> competitionList = new JList<>(listModel);
        competitionList.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        centerManage.add(new JScrollPane(competitionList), BorderLayout.CENTER);

        managePage.add(centerManage, BorderLayout.CENTER);

        containerPanel.add(loginTest, "LOGIN");
        //containerPanel.add(homePage, "HOME");
        containerPanel.add(dashboardPage, "DASHBOARD");
        containerPanel.add(schedulePage, "SCHEDULE");
        containerPanel.add(managePage, "MANAGE");

        //loginBtn.addActionListener(e -> cardLayout.show(containerPanel, "DASHBOARD"));
        goToScheduleBtn.addActionListener(e -> cardLayout.show(containerPanel, "SCHEDULE"));
        //backBtn.addActionListener(e -> cardLayout.show(containerPanel, "HOME"));
        manageBtn.addActionListener(e -> cardLayout.show(containerPanel, "MANAGE"));
        returnToDashboardBtn.addActionListener(e -> cardLayout.show(containerPanel, "DASHBOARD"));

        loginBtn.addActionListener(e -> {
            String enteredUser = usernameField.getText();
            char[] passwordChars = passwordField.getPassword();
            String enteredPass = new String(passwordChars);

            java.util.Arrays.fill(passwordChars, '\0');
            if (Login.authenticate(enteredUser, enteredPass)) {
                passwordField.setText("");
                cardLayout.show(containerPanel, "DASHBOARD");
            } 
            else {
                JOptionPane.showMessageDialog(
                    frame, "Invalid username or password.", "Login Failed", 
                    JOptionPane.ERROR_MESSAGE
                );
            }

        });
        frame.add(containerPanel);
        frame.setVisible(true);
    }
}


import java.awt.*;
import java.awt.geom.*;
import java.io.*;
import javax.swing.*;

public class MainGUI {

    private static final Color RED = new Color(190, 20, 45);
    private static final Color DARK_RED = new Color(115, 0, 25);
    private static final Color PINK = new Color(255, 240, 243);
    private static final Color WHITE = Color.WHITE;

    private static JFrame frame;
    private static CardLayout cardLayout;
    private static JPanel mainPanel;
    private static String loggedInEmail = "";

    public static void main(String[] args) {
        SwingUtilities.invokeLater(MainGUI::createApplication);
    }

    // MAIN APPLICATION
    private static void createApplication() {

        frame = new JFrame("Blood Donor Finder System");
        frame.setSize(1100, 720);
        frame.setMinimumSize(new Dimension(900, 600));
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        mainPanel = new JPanel(cardLayout);

        mainPanel.add(createLoginPage(), "LOGIN");
        mainPanel.add(createSignupPage(), "SIGNUP");

        frame.add(mainPanel);

        // Exactly 25 animated blood drops
        BloodRainOverlay rain = new BloodRainOverlay();
        frame.setGlassPane(rain);

        // Rain visible only on Login page
        rain.setVisible(true);

        frame.setVisible(true);
        cardLayout.show(mainPanel, "LOGIN");
    }

    // LOGIN PAGE
    private static JPanel createLoginPage() {

        JPanel page = new JPanel(new GridLayout(1, 2));
        page.setBackground(WHITE);

        JPanel left = createBloodRainPanel();
        left.setBorder(BorderFactory.createEmptyBorder(80, 45, 50, 45));

        JLabel heart = new JLabel("♥");
        heart.setFont(new Font("Arial", Font.BOLD, 95));
        heart.setForeground(WHITE);
        heart.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel brand = new JLabel("BLOOD DONOR");
        brand.setFont(new Font("Arial", Font.BOLD, 30));
        brand.setForeground(WHITE);
        brand.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel brand2 = new JLabel("FINDER SYSTEM");
        brand2.setFont(new Font("Arial", Font.BOLD, 23));
        brand2.setForeground(WHITE);
        brand2.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel slogan = new JLabel(
            "<html><center>Donate Blood.<br>Save Lives.</center></html>"
        );
        slogan.setFont(new Font("Arial", Font.PLAIN, 23));
        slogan.setForeground(new Color(255, 210, 220));
        slogan.setAlignmentX(Component.CENTER_ALIGNMENT);

        left.add(Box.createVerticalGlue());
        left.add(heart);
        left.add(Box.createVerticalStrut(15));
        left.add(brand);
        left.add(brand2);
        left.add(Box.createVerticalStrut(35));
        left.add(slogan);
        left.add(Box.createVerticalGlue());

        JPanel right = new JPanel();
        right.setBackground(WHITE);
        right.setLayout(new BoxLayout(right, BoxLayout.Y_AXIS));
        right.setBorder(BorderFactory.createEmptyBorder(75, 65, 60, 65));

        JLabel welcome = new JLabel("Welcome Back!");
        welcome.setFont(new Font("Arial", Font.BOLD, 34));
        welcome.setForeground(DARK_RED);
        welcome.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel("Login to your account");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 16));
        subtitle.setForeground(Color.GRAY);
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel emailLabel = createLabel("Email Address");
        JTextField emailField = createTextField();

        JLabel passwordLabel = createLabel("Password");
        JPasswordField passwordField = createPasswordField();

        JButton loginButton = createPrimaryButton("LOGIN");
        JButton signupButton = createLinkButton(
            "Don't have an account? Sign Up"
        );
        JButton forgotButton = createLinkButton("Forgot Password?");

        right.add(Box.createVerticalGlue());
        right.add(welcome);
        right.add(Box.createVerticalStrut(10));
        right.add(subtitle);
        right.add(Box.createVerticalStrut(40));
        right.add(emailLabel);
        right.add(Box.createVerticalStrut(8));
        right.add(emailField);
        right.add(Box.createVerticalStrut(22));
        right.add(passwordLabel);
        right.add(Box.createVerticalStrut(8));
        right.add(passwordField);
        right.add(Box.createVerticalStrut(12));
        right.add(forgotButton);
        right.add(Box.createVerticalStrut(25));
        right.add(loginButton);
        right.add(Box.createVerticalStrut(20));
        right.add(signupButton);
        right.add(Box.createVerticalGlue());

        loginButton.addActionListener(e -> {

            String email = emailField.getText().trim();
            String password = new String(passwordField.getPassword());

            if (email.isEmpty() || password.isEmpty()) {
                showMessage("Please enter email and password!");
                return;
            }

            if (DonorFile.checkLogin(email, password)) {

                loggedInEmail = email;
                showMessage("Login Successful!");

                Component[] components = mainPanel.getComponents();

                for (Component component : components) {
                    if ("DASHBOARD".equals(component.getName())) {
                        mainPanel.remove(component);
                        break;
                    }
                }

                JPanel dashboard = createDashboard();
                dashboard.setName("DASHBOARD");
                mainPanel.add(dashboard, "DASHBOARD");

                frame.getGlassPane().setVisible(false);
                cardLayout.show(mainPanel, "DASHBOARD");
                mainPanel.revalidate();
                mainPanel.repaint();

            } else {
                showMessage("Invalid Email or Password!");
            }
        });

        // Signup page: stop animated rain
        signupButton.addActionListener(e -> {
            frame.getGlassPane().setVisible(false);
            cardLayout.show(mainPanel, "SIGNUP");
        });

        forgotButton.addActionListener(e -> showForgotPassword());

        page.add(left);
        page.add(right);

        return page;
    }

    // SIGN UP PAGE
    private static JPanel createSignupPage() {

        JPanel page = new JPanel(new GridLayout(1, 2));

        JPanel left = createBloodRainPanel();
        left.setBorder(BorderFactory.createEmptyBorder(70, 40, 50, 40));

        JLabel heart = new JLabel("♥");
        heart.setFont(new Font("Arial", Font.BOLD, 90));
        heart.setForeground(WHITE);
        heart.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel title = new JLabel("JOIN OUR COMMUNITY");
        title.setFont(new Font("Arial", Font.BOLD, 25));
        title.setForeground(WHITE);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel message = new JLabel(
            "<html><center>Create an account<br>" +
            "and become a life saver.</center></html>"
        );
        message.setFont(new Font("Arial", Font.PLAIN, 20));
        message.setForeground(new Color(255, 210, 220));
        message.setAlignmentX(Component.CENTER_ALIGNMENT);

        left.add(Box.createVerticalGlue());
        left.add(heart);
        left.add(Box.createVerticalStrut(25));
        left.add(title);
        left.add(Box.createVerticalStrut(25));
        left.add(message);
        left.add(Box.createVerticalGlue());

        JPanel right = new JPanel();
        right.setBackground(WHITE);
        right.setLayout(new BoxLayout(right, BoxLayout.Y_AXIS));
        right.setBorder(BorderFactory.createEmptyBorder(35, 65, 30, 65));

        JLabel heading = new JLabel("Create Account");
        heading.setFont(new Font("Arial", Font.BOLD, 32));
        heading.setForeground(DARK_RED);
        heading.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel("Register to get started");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 15));
        subtitle.setForeground(Color.GRAY);
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JTextField nameField = createTextField();
        JTextField emailField = createTextField();
        JTextField phoneField = createTextField();
        JPasswordField passwordField = createPasswordField();
        JPasswordField confirmField = createPasswordField();

        JButton registerButton = createPrimaryButton("CREATE ACCOUNT");
        JButton backButton = createLinkButton(
            "Already have an account? Login"
        );

        right.add(Box.createVerticalGlue());
        right.add(heading);
        right.add(Box.createVerticalStrut(5));
        right.add(subtitle);
        right.add(Box.createVerticalStrut(20));

        addField(right, "Full Name", nameField);
        addField(right, "Email Address", emailField);
        addField(right, "Phone Number", phoneField);
        addField(right, "Password", passwordField);
        addField(right, "Confirm Password", confirmField);

        right.add(Box.createVerticalStrut(15));
        right.add(registerButton);
        right.add(Box.createVerticalStrut(12));
        right.add(backButton);
        right.add(Box.createVerticalGlue());

        registerButton.addActionListener(e -> {

            String name = nameField.getText().trim();
            String email = emailField.getText().trim();
            String phone = phoneField.getText().trim();

            String password =
                new String(passwordField.getPassword());

            String confirm =
                new String(confirmField.getPassword());

            if (name.isEmpty() || email.isEmpty()
                    || phone.isEmpty() || password.isEmpty()
                    || confirm.isEmpty()) {
                showMessage("All fields are required!");
                return;
            }

            if (!email.contains("@") || !email.contains(".")) {
                showMessage("Invalid Email Address!");
                return;
            }

            if (!validPhone(phone)) {
                showMessage("Invalid Phone Number!");
                return;
            }

            if (!PasswordValidator.isValid(password)) {
                showMessage(
                    "Password must contain uppercase, lowercase, number and symbol!"
                );
                return;
            }

            if (!password.equals(confirm)) {
                showMessage("Password does not match!");
                return;
            }

            DonorFile.saveDonor(name, email, phone, password);

            showMessage("Account Created Successfully! Please Login.");

            // Return to Login and show the 25 drops
            frame.getGlassPane().setVisible(true);
            cardLayout.show(mainPanel, "LOGIN");
        });

        // Back to Login: show animated rain again
        backButton.addActionListener(e -> {
            frame.getGlassPane().setVisible(true);
            cardLayout.show(mainPanel, "LOGIN");
        });

        page.add(left);
        page.add(right);

        return page;
    }

    // DASHBOARD
    private static JPanel createDashboard() {

        JPanel page = new JPanel(new BorderLayout());
        page.setBackground(PINK);

        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(230, 0));
        sidebar.setBackground(DARK_RED);
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(BorderFactory.createEmptyBorder(35, 20, 25, 20));

        JLabel logo = new JLabel("♥");
        logo.setFont(new Font("Arial", Font.BOLD, 65));
        logo.setForeground(WHITE);
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel name = new JLabel("BLOOD DONOR");
        name.setFont(new Font("Arial", Font.BOLD, 20));
        name.setForeground(WHITE);
        name.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel system = new JLabel("FINDER SYSTEM");
        system.setFont(new Font("Arial", Font.BOLD, 16));
        system.setForeground(WHITE);
        system.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel slogan = new JLabel(
            "<html><center>Donate Blood<br>Save Lives</center></html>"
        );
        slogan.setFont(new Font("Arial", Font.BOLD, 19));
        slogan.setForeground(WHITE);
        slogan.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel user = new JLabel("Logged In");
        user.setFont(new Font("Arial", Font.PLAIN, 14));
        user.setForeground(new Color(255, 210, 220));
        user.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton logout = createSidebarButton("LOGOUT");

        sidebar.add(logo);
        sidebar.add(Box.createVerticalStrut(15));
        sidebar.add(name);
        sidebar.add(system);
        sidebar.add(Box.createVerticalStrut(60));
        sidebar.add(slogan);
        sidebar.add(Box.createVerticalStrut(25));
        sidebar.add(user);
        sidebar.add(Box.createVerticalGlue());
        sidebar.add(logout);

        JPanel content = new JPanel(new BorderLayout(20, 20));
        content.setBackground(PINK);
        content.setBorder(BorderFactory.createEmptyBorder(30, 35, 30, 35));

        JPanel headingPanel = new JPanel();
        headingPanel.setLayout(new BoxLayout(headingPanel, BoxLayout.Y_AXIS));
        headingPanel.setBackground(PINK);

        JLabel heading = new JLabel("Dashboard");
        heading.setFont(new Font("Arial", Font.BOLD, 32));
        heading.setForeground(DARK_RED);

        JLabel welcome = new JLabel(
            "Welcome! Choose a service to continue."
        );
        welcome.setFont(new Font("Arial", Font.PLAIN, 16));
        welcome.setForeground(Color.DARK_GRAY);

        headingPanel.add(heading);
        headingPanel.add(Box.createVerticalStrut(8));
        headingPanel.add(welcome);

        JPanel cards = new JPanel(new GridLayout(3, 2, 20, 20));
        cards.setBackground(PINK);

        addFeature(cards, "Donor Registration",
            "Register a new blood donor", () -> donorRegistration());

        addFeature(cards, "View Donor List",
            "See all registered donors", () -> viewDonors());

        addFeature(cards, "Search Donor",
            "Find donors by blood group", () -> searchDonors());

        addFeature(cards, "Blood Request",
            "Submit a blood request", () -> bloodRequest());

        addFeature(cards, "Update Availability",
            "Change donor availability", () -> updateAvailability());

        addFeature(cards, "My Account",
            "View your login information",
            () -> showMessage("Logged in email: " + loggedInEmail));

        content.add(headingPanel, BorderLayout.NORTH);
        content.add(cards, BorderLayout.CENTER);

        JLabel footer = new JLabel(
            "Blood Donor Finder System  |  Every Drop Matters"
        );
        footer.setFont(new Font("Arial", Font.PLAIN, 13));
        footer.setForeground(DARK_RED);
        footer.setHorizontalAlignment(SwingConstants.CENTER);

        content.add(footer, BorderLayout.SOUTH);

        logout.addActionListener(e -> {

            int answer = JOptionPane.showConfirmDialog(
                frame,
                "Are you sure you want to logout?",
                "Logout",
                JOptionPane.YES_NO_OPTION
            );

            if (answer == JOptionPane.YES_OPTION) {
                loggedInEmail = "";

                // Return to Login and show the 25 drops
                frame.getGlassPane().setVisible(true);
                cardLayout.show(mainPanel, "LOGIN");
            }
        });

        page.add(sidebar, BorderLayout.WEST);
        page.add(content, BorderLayout.CENTER);

        return page;
    }

    // COLORFUL FEATURE CARDS
    private static void addFeature(
            JPanel panel, String title, String description, Runnable action) {

        Color cardColor;
        Color titleColor;

        switch (title) {
            case "Donor Registration":
                cardColor = new Color(252, 228, 236);
                titleColor = new Color(194, 24, 91);
                break;
            case "View Donor List":
                cardColor = new Color(227, 242, 253);
                titleColor = new Color(21, 101, 192);
                break;
            case "Search Donor":
                cardColor = new Color(232, 245, 233);
                titleColor = new Color(46, 125, 50);
                break;
            case "Blood Request":
                cardColor = new Color(255, 243, 224);
                titleColor = new Color(230, 81, 0);
                break;
            case "Update Availability":
                cardColor = new Color(237, 231, 246);
                titleColor = new Color(106, 27, 154);
                break;
            default:
                cardColor = new Color(224, 247, 250);
                titleColor = new Color(0, 131, 143);
        }

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(cardColor);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(titleColor, 2),
            BorderFactory.createEmptyBorder(22, 22, 22, 22)
        ));

        JLabel titleLabel = new JLabel("♥  " + title);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 19));
        titleLabel.setForeground(titleColor);

        JLabel descriptionLabel = new JLabel(description);
        descriptionLabel.setFont(new Font("Arial", Font.PLAIN, 13));
        descriptionLabel.setForeground(new Color(70, 70, 70));

        JButton openButton = createPrimaryButton("OPEN");
        openButton.setBackground(titleColor);
        openButton.setMaximumSize(new Dimension(150, 40));
        openButton.setAlignmentX(Component.LEFT_ALIGNMENT);
        openButton.addActionListener(e -> action.run());

        card.add(titleLabel);
        card.add(Box.createVerticalStrut(12));
        card.add(descriptionLabel);
        card.add(Box.createVerticalGlue());
        card.add(openButton);

        panel.add(card);
    }

    // DONOR REGISTRATION
    private static void donorRegistration() {

        JTextField name = new JTextField();
        JTextField phone = new JTextField();
        JTextField location = new JTextField();

        String[] groups = {
            "A+", "A-", "B+", "B-",
            "AB+", "AB-", "O+", "O-"
        };

        JComboBox<String> blood = new JComboBox<>(groups);

        String[] statuses = {"Available", "Not Available"};
        JComboBox<String> status = new JComboBox<>(statuses);

        Object[] fields = {
            "Donor Name:", name,
            "Blood Group:", blood,
            "Phone:", phone,
            "Location:", location,
            "Availability:", status
        };

        Object[] dialogOptions = {"SAVE DONOR", "BACK TO DASHBOARD"};
        int result = JOptionPane.showOptionDialog(
            frame, fields, "Donor Registration",
            JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE,
            null, dialogOptions, dialogOptions[0]
        );

        if (result == JOptionPane.OK_OPTION) {

            if (name.getText().trim().isEmpty()
                    || phone.getText().trim().isEmpty()
                    || location.getText().trim().isEmpty()) {
                showMessage("All fields are required!");
                return;
            }

            if (!validPhone(phone.getText().trim())) {
                showMessage("Invalid Phone Number!");
                return;
            }

            DonorFile.saveDonorDetails(
                name.getText().trim(),
                (String) blood.getSelectedItem(),
                phone.getText().trim(),
                location.getText().trim(),
                (String) status.getSelectedItem()
            );

            showMessage("Donor Registration Successful!");
        }
    }

    // VIEW DONORS
    private static void viewDonors() {
        String result = captureOutput(DonorFile::showDonors);
        showText(result, "Donor List");
    }

    // SEARCH DONORS
    private static void searchDonors() {

        String[] groups = {
            "A+", "A-", "B+", "B-",
            "AB+", "AB-", "O+", "O-"
        };

        JComboBox<String> blood = new JComboBox<>(groups);

        Object[] dialogOptions = {"SEARCH", "BACK TO DASHBOARD"};
        int option = JOptionPane.showOptionDialog(
            frame, blood, "Select Blood Group",
            JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE,
            null, dialogOptions, dialogOptions[0]
        );

        if (option == JOptionPane.OK_OPTION) {

            String group = (String) blood.getSelectedItem();

            String result = captureOutput(
                () -> DonorFile.searchDonor(group)
            );

            showText(result, "Search Results");
        }
    }

    // BLOOD REQUEST
    private static void bloodRequest() {

        JTextField name = new JTextField();
        JTextField phone = new JTextField();
        JTextField location = new JTextField();

        String[] groups = {
            "A+", "A-", "B+", "B-",
            "AB+", "AB-", "O+", "O-"
        };

        JComboBox<String> blood = new JComboBox<>(groups);

        Object[] fields = {
            "Patient Name:", name,
            "Required Blood Group:", blood,
            "Phone:", phone,
            "Location:", location
        };

        Object[] dialogOptions = {"SUBMIT REQUEST", "BACK TO DASHBOARD"};
        int option = JOptionPane.showOptionDialog(
            frame, fields, "Blood Request",
            JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE,
            null, dialogOptions, dialogOptions[0]
        );

        if (option == JOptionPane.OK_OPTION) {

            if (name.getText().trim().isEmpty()
                    || phone.getText().trim().isEmpty()
                    || location.getText().trim().isEmpty()) {
                showMessage("All fields are required!");
                return;
            }

            if (!validPhone(phone.getText().trim())) {
                showMessage("Invalid Phone Number!");
                return;
            }

            DonorFile.saveBloodRequest(
                name.getText().trim(),
                (String) blood.getSelectedItem(),
                phone.getText().trim(),
                location.getText().trim()
            );

            showMessage("Blood Request Submitted Successfully!");
        }
    }

    // UPDATE AVAILABILITY
    private static void updateAvailability() {

        JTextField phone = new JTextField();

        String[] statuses = {"Available", "Not Available"};
        JComboBox<String> status = new JComboBox<>(statuses);

        Object[] fields = {
            "Donor Phone Number:", phone,
            "Availability:", status
        };

        Object[] dialogOptions = {"UPDATE", "BACK TO DASHBOARD"};
        int option = JOptionPane.showOptionDialog(
            frame, fields, "Update Availability",
            JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE,
            null, dialogOptions, dialogOptions[0]
        );

        if (option == JOptionPane.OK_OPTION) {

            if (!validPhone(phone.getText().trim())) {
                showMessage("Invalid Phone Number!");
                return;
            }

            String result = captureOutput(
                () -> DonorAvailability.saveAvailability(
                    phone.getText().trim(),
                    (String) status.getSelectedItem()
                )
            );

            showMessage(result);
        }
    }

    // FORGOT PASSWORD
    private static void showForgotPassword() {

        JTextField email = new JTextField();
        JPasswordField password = new JPasswordField();
        JPasswordField confirm = new JPasswordField();

        Object[] fields = {
            "Registered Email:", email,
            "New Password:", password,
            "Confirm Password:", confirm
        };

        Object[] dialogOptions = {"UPDATE PASSWORD", "BACK TO LOGIN"};
        int option = JOptionPane.showOptionDialog(
            frame, fields, "Forgot Password",
            JOptionPane.DEFAULT_OPTION, JOptionPane.PLAIN_MESSAGE,
            null, dialogOptions, dialogOptions[0]
        );

        if (option == JOptionPane.OK_OPTION) {

            String mail = email.getText().trim();
            String pass = new String(password.getPassword());
            String confirmPass = new String(confirm.getPassword());

            if (mail.isEmpty() || pass.isEmpty()
                    || confirmPass.isEmpty()) {
                showMessage("All fields are required!");
                return;
            }

            if (!PasswordValidator.isValid(pass)) {
                showMessage(
                    "Password must contain uppercase, lowercase, number and symbol!"
                );
                return;
            }

            if (!pass.equals(confirmPass)) {
                showMessage("Password does not match!");
                return;
            }

            if (DonorFile.updatePassword(mail, pass)) {
                showMessage("Password Updated Successfully!");
            } else {
                showMessage("Email Not Found!");
            }
        }
    }

    // LEFT PANEL: JAVA-DRAWN MEDICAL BACKGROUND
    private static JPanel createBloodRainPanel() {

        JPanel panel = new MedicalBackgroundPanel();

        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        return panel;
    }

    // MEDICAL BACKGROUND DRAWING
    private static class MedicalBackgroundPanel extends JPanel {

        MedicalBackgroundPanel() {
            setOpaque(true);
            setBackground(DARK_RED);
        }

        @Override
        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            int w = getWidth();
            int h = getHeight();

            g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
            );

            GradientPaint background = new GradientPaint(
                0, 0, new Color(35, 0, 8),
                w, h, new Color(145, 0, 28)
            );

            g2.setPaint(background);
            g2.fillRect(0, 0, w, h);

            // Soft glowing circles
            for (int i = 0; i < 18; i++) {

                int x = (i * 79) % Math.max(w, 1);
                int y = (i * 113) % Math.max(h, 1);

                g2.setColor(new Color(255, 30, 55, 22));
                g2.fillOval(x, y, 65, 65);
            }

            drawHuman(g2, w, h);
            drawBloodVessels(g2, w, h);
            drawMedicalHeart(g2, w, h);
            drawRedBloodCells(g2, w, h);
            drawHeartbeat(g2, w, h);
            drawMedicalDrops(g2, w, h);

            g2.dispose();
        }

        // HUMAN BODY SILHOUETTE
        private void drawHuman(Graphics2D g, int w, int h) {

            int cx = w / 2;
            int top = h / 8;

            g.setColor(new Color(255, 120, 145, 48));
            g.fillOval(cx - 35, top - 55, 70, 80);

            Path2D body = new Path2D.Double();

            body.moveTo(cx - 28, top + 15);

            body.curveTo(
                cx - 100, top + 20,
                cx - 145, top + 75,
                cx - 135, top + 155
            );

            body.curveTo(
                cx - 125, top + 250,
                cx - 100, top + 330,
                cx - 85, top + 390
            );

            body.lineTo(cx + 85, top + 390);

            body.curveTo(
                cx + 100, top + 330,
                cx + 125, top + 250,
                cx + 135, top + 155
            );

            body.curveTo(
                cx + 145, top + 75,
                cx + 100, top + 20,
                cx + 28, top + 15
            );

            body.closePath();

            g.setColor(new Color(255, 80, 110, 30));
            g.fill(body);

            g.setColor(new Color(255, 110, 140, 90));
            g.setStroke(new BasicStroke(2));
            g.draw(body);
        }

        // RED AND BLUE BLOOD VESSELS
        private void drawBloodVessels(Graphics2D g, int w, int h) {

            int cx = w / 2;
            int cy = h / 2 - 25;

            g.setStroke(new BasicStroke(
                5,
                BasicStroke.CAP_ROUND,
                BasicStroke.JOIN_ROUND
            ));

            // Blue veins
            g.setColor(new Color(45, 125, 255, 190));

            g.drawLine(cx, cy, cx - 65, cy - 100);
            g.drawLine(cx - 65, cy - 100, cx - 125, cy - 140);
            g.drawLine(cx - 65, cy - 100, cx - 135, cy - 65);

            g.drawLine(cx, cy, cx + 65, cy - 100);
            g.drawLine(cx + 65, cy - 100, cx + 125, cy - 140);
            g.drawLine(cx + 65, cy - 100, cx + 135, cy - 65);

            g.drawLine(cx, cy + 35, cx - 55, cy + 155);
            g.drawLine(cx, cy + 35, cx + 55, cy + 155);

            // Red arteries
            g.setColor(new Color(255, 55, 75, 220));

            g.drawLine(cx, cy, cx - 90, cy - 65);
            g.drawLine(cx - 90, cy - 65, cx - 145, cy - 25);
            g.drawLine(cx - 90, cy - 65, cx - 130, cy - 115);

            g.drawLine(cx, cy, cx + 90, cy - 65);
            g.drawLine(cx + 90, cy - 65, cx + 145, cy - 25);
            g.drawLine(cx + 90, cy - 65, cx + 130, cy - 115);

            g.drawLine(cx, cy + 30, cx, cy + 180);

            // Small branches
            g.setStroke(new BasicStroke(2));

            for (int i = 0; i < 5; i++) {

                int offset = i * 20;

                g.drawLine(
                    cx - 80 - offset,
                    cy - 65 + offset,
                    cx - 125 - offset,
                    cy - 25 + offset
                );

                g.drawLine(
                    cx + 80 + offset,
                    cy - 65 + offset,
                    cx + 125 + offset,
                    cy - 25 + offset
                );
            }
        }

        // HEART
        private void drawMedicalHeart(Graphics2D g, int w, int h) {

            int cx = w / 2;
            int cy = h / 2 - 30;

            Path2D heart = new Path2D.Double();

            heart.moveTo(cx, cy + 48);

            heart.curveTo(
                cx - 115, cy - 10,
                cx - 75, cy - 100,
                cx, cy - 55
            );

            heart.curveTo(
                cx + 75, cy - 100,
                cx + 115, cy - 10,
                cx, cy + 48
            );

            heart.closePath();

            g.setColor(new Color(255, 0, 40, 65));
            g.fill(heart);

            g.setStroke(new BasicStroke(3));
            g.setColor(new Color(255, 110, 130, 220));
            g.draw(heart);

            g.setColor(new Color(255, 200, 210, 170));
            g.setStroke(new BasicStroke(2));

            g.drawArc(
                cx - 55, cy - 65,
                55, 55,
                25, 115
            );
        }

        // RED BLOOD CELLS
        private void drawRedBloodCells(Graphics2D g, int w, int h) {

            int[][] cells = {
                {35, 100},
                {w - 85, 140},
                {65, h - 145},
                {w - 105, h - 120},
                {w / 4, h / 3},
                {w * 3 / 4, h / 2}
            };

            for (int[] cell : cells) {

                int x = cell[0];
                int y = cell[1];

                g.setColor(new Color(255, 35, 60, 190));
                g.fillOval(x, y, 36, 22);

                g.setColor(new Color(255, 170, 180, 210));
                g.setStroke(new BasicStroke(2));
                g.drawOval(x, y, 36, 22);

                g.setColor(new Color(100, 0, 20, 160));
                g.fillOval(x + 11, y + 7, 14, 8);
            }
        }

        // ECG HEARTBEAT LINE
        private void drawHeartbeat(Graphics2D g, int w, int h) {

            int y = h * 2 / 3;

            Path2D ecg = new Path2D.Double();

            ecg.moveTo(0, y);
            ecg.lineTo(w / 4, y);
            ecg.lineTo(w / 3, y - 18);
            ecg.lineTo(w / 3 + 12, y + 30);
            ecg.lineTo(w / 3 + 25, y - 65);
            ecg.lineTo(w / 3 + 40, y + 10);
            ecg.lineTo(w / 2, y);
            ecg.lineTo(w, y);

            g.setColor(new Color(255, 70, 95, 210));
            g.setStroke(new BasicStroke(3));
            g.draw(ecg);
        }

        // DECORATIVE STATIC BLOOD DROPS
        private void drawMedicalDrops(Graphics2D g, int w, int h) {

            int[][] drops = {
                {w / 5, h / 5},
                {w * 4 / 5, h / 4},
                {w / 6, h * 4 / 5},
                {w * 5 / 6, h * 3 / 4}
            };

            for (int[] point : drops) {

                int x = point[0];
                int y = point[1];

                Path2D drop = new Path2D.Double();

                drop.moveTo(x + 12, y);

                drop.curveTo(
                    x - 5, y + 25,
                    x - 5, y + 40,
                    x + 12, y + 40
                );

                drop.curveTo(
                    x + 29, y + 40,
                    x + 29, y + 25,
                    x + 12, y
                );

                drop.closePath();

                g.setColor(new Color(255, 25, 55, 155));
                g.fill(drop);

                g.setColor(new Color(255, 180, 190, 180));
                g.draw(drop);
            }
        }
    }

    // FULL-WINDOW BLOOD RAIN ANIMATION
    private static class BloodRainOverlay extends JComponent {

        // Exactly 25 drops
        private final int[] x = new int[25];
        private final int[] y = new int[25];
        private final int[] speed = new int[25];
        private final int[] size = new int[25];

        public BloodRainOverlay() {

            setOpaque(false);

            for (int i = 0; i < x.length; i++) {
                x[i] = (int) (Math.random() * 1100);
                y[i] = (int) (Math.random() * 720);
                speed[i] = 2 + (int) (Math.random() * 5);
                size[i] = 8 + (int) (Math.random() * 12);
            }

            Timer timer = new Timer(35, e -> {

                // Do not animate when Login page is hidden
                if (!isVisible()) {
                    return;
                }

                for (int i = 0; i < y.length; i++) {

                    y[i] += speed[i];

                    if (y[i] > getHeight() + size[i]) {
                        y[i] = -size[i];
                        x[i] = (int) (Math.random()
                            * Math.max(getWidth(), 1));
                    }
                }

                repaint();
            });

            timer.start();
        }

        // Allow clicks to reach buttons underneath
        @Override
        public boolean contains(int x, int y) {
            return false;
        }

        @Override
        protected void paintComponent(Graphics g) {

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
            );

            for (int i = 0; i < x.length; i++) {

                int s = size[i];

                Path2D drop = new Path2D.Double();

                drop.moveTo(x[i] + s / 2.0, y[i]);

                drop.curveTo(
                    x[i] + s * 0.2, y[i] + s * 0.6,
                    x[i] - s * 0.2, y[i] + s,
                    x[i] + s / 2.0, y[i] + s
                );

                drop.curveTo(
                    x[i] + s * 1.2, y[i] + s,
                    x[i] + s * 0.8, y[i] + s * 0.6,
                    x[i] + s / 2.0, y[i]
                );

                drop.closePath();

                g2.setColor(new Color(255, 30, 65, 170));
                g2.fill(drop);
            }

            g2.dispose();
        }
    }

    // DESIGN HELPERS
    private static JLabel createLabel(String text) {

        JLabel label = new JLabel(text);
        label.setFont(new Font("Arial", Font.BOLD, 14));
        label.setForeground(DARK_RED);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);

        return label;
    }

    private static JTextField createTextField() {

        JTextField field = new JTextField();
        field.setFont(new Font("Arial", Font.PLAIN, 15));
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 43));
        field.setPreferredSize(new Dimension(300, 43));

        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(
                new Color(220, 190, 195)
            ),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));

        field.setAlignmentX(Component.LEFT_ALIGNMENT);

        return field;
    }

    private static JPasswordField createPasswordField() {

        JPasswordField field = new JPasswordField();
        field.setFont(new Font("Arial", Font.PLAIN, 15));
        field.setMaximumSize(new Dimension(Integer.MAX_VALUE, 43));
        field.setPreferredSize(new Dimension(300, 43));

        field.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(
                new Color(220, 190, 195)
            ),
            BorderFactory.createEmptyBorder(8, 10, 8, 10)
        ));

        field.setAlignmentX(Component.LEFT_ALIGNMENT);

        return field;
    }

    private static JButton createPrimaryButton(String text) {

        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 15));
        button.setForeground(WHITE);
        button.setBackground(RED);
        button.setFocusPainted(false);
        button.setOpaque(true);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 48));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setBorder(
            BorderFactory.createEmptyBorder(12, 15, 12, 15)
        );

        return button;
    }

    private static JButton createLinkButton(String text) {

        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setForeground(RED);
        button.setBackground(WHITE);
        button.setBorderPainted(false);
        button.setFocusPainted(false);
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    private static JButton createSidebarButton(String text) {

        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setForeground(DARK_RED);
        button.setBackground(WHITE);
        button.setFocusPainted(false);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setMaximumSize(new Dimension(180, 45));
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    private static void addField(
            JPanel panel, String labelText, JComponent field) {

        JLabel label = createLabel(labelText);

        panel.add(label);
        panel.add(Box.createVerticalStrut(5));
        panel.add(field);
        panel.add(Box.createVerticalStrut(10));
    }

    // PHONE VALIDATION
    private static boolean validPhone(String phone) {

        return phone.length() == 11
            && phone.startsWith("01")
            && phone.matches("[0-9]+");
    }

    // MESSAGE
    private static void showMessage(String message) {
        JOptionPane.showMessageDialog(frame, message);
    }

    // CAPTURE CONSOLE OUTPUT
    private static String captureOutput(Runnable task) {

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        PrintStream oldOutput = System.out;

        try {
            System.setOut(new PrintStream(output));
            task.run();
        } finally {
            System.setOut(oldOutput);
        }

        return output.toString();
    }

    // COLORFUL SEARCH RESULTS AND DONOR LIST WINDOW
    private static void showText(String result, String title) {

        Color darkRed = new Color(115, 0, 25);
        Color red = new Color(190, 20, 45);
        Color lightPink = new Color(255, 240, 243);
        Color green = new Color(46, 125, 50);

        JDialog dialog = new JDialog(frame, title, true);
        dialog.setSize(650, 500);
        dialog.setMinimumSize(new Dimension(550, 420));
        dialog.setLocationRelativeTo(frame);
        dialog.setLayout(new BorderLayout(0, 0));

        // HEADER
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(darkRed);
        header.setBorder(BorderFactory.createEmptyBorder(18, 25, 18, 25));

        JLabel heading = new JLabel("♥  " + title.toUpperCase());
        heading.setFont(new Font("Arial", Font.BOLD, 23));
        heading.setForeground(Color.WHITE);

        JLabel subheading = new JLabel("Blood Donor Finder System");
        subheading.setFont(new Font("Arial", Font.PLAIN, 12));
        subheading.setForeground(new Color(255, 210, 220));

        JPanel headerText = new JPanel();
        headerText.setOpaque(false);
        headerText.setLayout(new BoxLayout(headerText, BoxLayout.Y_AXIS));
        headerText.add(heading);
        headerText.add(Box.createVerticalStrut(5));
        headerText.add(subheading);
        header.add(headerText, BorderLayout.WEST);

        // RESULT AREA
        JPanel center = new JPanel(new BorderLayout());
        center.setBackground(lightPink);
        center.setBorder(BorderFactory.createEmptyBorder(22, 25, 22, 25));

        JTextPane area = new JTextPane();
        area.setEditable(false);
        area.setBackground(Color.WHITE);
        area.setFont(new Font("Arial", Font.PLAIN, 16));
        area.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(240, 190, 200), 1),
            BorderFactory.createEmptyBorder(20, 22, 20, 22)
        ));

        javax.swing.text.StyledDocument doc = area.getStyledDocument();

        javax.swing.text.SimpleAttributeSet normal =
            new javax.swing.text.SimpleAttributeSet();
        javax.swing.text.StyleConstants.setFontFamily(normal, "Arial");
        javax.swing.text.StyleConstants.setFontSize(normal, 16);
        javax.swing.text.StyleConstants.setForeground(normal, Color.DARK_GRAY);

        javax.swing.text.SimpleAttributeSet success =
            new javax.swing.text.SimpleAttributeSet();
        javax.swing.text.StyleConstants.setFontFamily(success, "Arial");
        javax.swing.text.StyleConstants.setFontSize(success, 21);
        javax.swing.text.StyleConstants.setBold(success, true);
        javax.swing.text.StyleConstants.setForeground(success, green);

        javax.swing.text.SimpleAttributeSet label =
            new javax.swing.text.SimpleAttributeSet();
        javax.swing.text.StyleConstants.setFontFamily(label, "Arial");
        javax.swing.text.StyleConstants.setFontSize(label, 16);
        javax.swing.text.StyleConstants.setBold(label, true);
        javax.swing.text.StyleConstants.setForeground(label, red);

        javax.swing.text.SimpleAttributeSet value =
            new javax.swing.text.SimpleAttributeSet();
        javax.swing.text.StyleConstants.setFontFamily(value, "Arial");
        javax.swing.text.StyleConstants.setFontSize(value, 16);
        javax.swing.text.StyleConstants.setForeground(value, darkRed);

        if (result == null || result.trim().isEmpty()) {
            result = "No records found.";
        }

        String[] lines = result.split("\\r?\\n");

        try {
            for (String line : lines) {
                String trimmed = line.trim();

                if (trimmed.isEmpty()) {
                    doc.insertString(doc.getLength(), "\n", normal);
                    continue;
                }

                String lower = trimmed.toLowerCase();

                if (lower.contains("donor found")
                        || lower.contains("no records")
                        || lower.contains("no donor")
                        || lower.contains("successfully")) {
                    doc.insertString(
                        doc.getLength(), "♥  " + trimmed + "\n\n", success
                    );
                } else if (trimmed.contains(":")) {
                    String[] parts = trimmed.split(":", 2);
                    doc.insertString(
                        doc.getLength(), parts[0].trim() + "  :  ", label
                    );
                    if (parts.length > 1) {
                        doc.insertString(
                            doc.getLength(), parts[1].trim() + "\n", value
                        );
                    } else {
                        doc.insertString(doc.getLength(), "\n", value);
                    }
                } else {
                    doc.insertString(doc.getLength(), trimmed + "\n", normal);
                }
            }
        } catch (javax.swing.text.BadLocationException ex) {
            ex.printStackTrace();
        }

        JScrollPane scroll = new JScrollPane(area);
        scroll.setBorder(BorderFactory.createEmptyBorder());
        scroll.getViewport().setBackground(Color.WHITE);
        center.add(scroll, BorderLayout.CENTER);

        // BACK BUTTON
        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.setBackground(lightPink);
        bottom.setBorder(BorderFactory.createEmptyBorder(5, 20, 18, 20));

        JButton backButton = new JButton("←  BACK TO DASHBOARD");
        backButton.setFont(new Font("Arial", Font.BOLD, 14));
        backButton.setForeground(Color.WHITE);
        backButton.setBackground(red);
        backButton.setFocusPainted(false);
        backButton.setBorderPainted(false);
        backButton.setOpaque(true);
        backButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backButton.setPreferredSize(new Dimension(220, 45));
        backButton.addActionListener(e -> dialog.dispose());

        bottom.add(backButton);

        dialog.add(header, BorderLayout.NORTH);
        dialog.add(center, BorderLayout.CENTER);
        dialog.add(bottom, BorderLayout.SOUTH);
        dialog.setLocationRelativeTo(frame);
        dialog.setVisible(true);
    }
}

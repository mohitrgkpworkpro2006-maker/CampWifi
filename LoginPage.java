import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.event.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;

public class LoginPage extends JFrame {

    // Color Palette Definitions
    private static final Color COLOR_BG = Color.decode("#1A1A2E");
    private static final Color COLOR_CARD = Color.decode("#143763");
    private static final Color COLOR_ACCENT = Color.decode("#EF3B5B");
    private static final Color COLOR_TEXT_LIGHT = Color.decode("#E8EBF1");
    private static final Color COLOR_INPUT_BG = new Color(26, 26, 46, 180);
    private static final Color COLOR_MUTED_TEXT = new Color(232, 235, 241, 140);
    private static final Color COLOR_SUCCESS = new Color(46, 204, 113);

    // Left-side hero artwork
    private static final String BACKGROUND_IMAGE_PATH = "Actual2.jpg";
    private BufferedImage backgroundImage;

    // Dynamic UI Components
    private boolean isAdminMode = false;
    private JButton btnUserTab;
    private JButton btnAdminTab;
    private JLabel lblTitle;
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JButton btnSubmit;
    private JLabel lblStatusMessage;

    public LoginPage() {
        initUI();
    }

    private void initUI() {
        setTitle("Campus Wi-Fi & Deadzone Mapper - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        backgroundImage = loadBackgroundImage();

        // Main Split Layout: hero image (left 60%) + login card (right 40%)
        JPanel rootPanel = new JPanel(new GridBagLayout());
        rootPanel.setBackground(COLOR_BG);

        // Left column - artwork filling the whole side
        ImagePanel imagePanel = new ImagePanel(backgroundImage);
        imagePanel.setPreferredSize(new Dimension(0, 0));
        imagePanel.setMinimumSize(new Dimension(0, 0));

        // Right column - host panel that centers the login card
        JPanel formHost = new JPanel(new GridBagLayout());
        formHost.setBackground(COLOR_BG);
        formHost.setBorder(new EmptyBorder(0, 0, 0, 30));
        formHost.setPreferredSize(new Dimension(0, 0));
        formHost.setMinimumSize(new Dimension(0, 0));

        // Project title magnified above the login form
        JLabel lblProjectTitle = new JLabel("Campus Wi-Fi & Deadzone Mapper", SwingConstants.CENTER);
        lblProjectTitle.setFont(new Font("Segoe UI", Font.BOLD, 40));
        lblProjectTitle.setForeground(COLOR_TEXT_LIGHT);
        lblProjectTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel formBox = new JPanel();
        formBox.setLayout(new BoxLayout(formBox, BoxLayout.Y_AXIS));
        formBox.setOpaque(false);
        formBox.add(lblProjectTitle);
        formBox.add(Box.createRigidArea(new Dimension(0, 35)));
        formBox.add(buildLoginCard());

        GridBagConstraints formGbc = new GridBagConstraints();
        formGbc.gridx = 0;
        formGbc.gridy = 0;
        formGbc.weightx = 1.0;
        formGbc.weighty = 0.0;
        formGbc.fill = GridBagConstraints.NONE;
        formGbc.anchor = GridBagConstraints.CENTER;
        formGbc.insets = new Insets(20, 20, 20, 20);
        formHost.add(formBox, formGbc);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.gridy = 0;
        gbc.weighty = 1.0;
        gbc.fill = GridBagConstraints.BOTH;

        gbc.gridx = 0;
        gbc.weightx = 0.6;
        rootPanel.add(imagePanel, gbc);

        gbc.gridx = 1;
        gbc.weightx = 0.4;
        rootPanel.add(formHost, gbc);

        add(rootPanel);
    }

    private JPanel buildLoginCard() {
        // Center Card Panel
        JPanel cardPanel = new JPanel();
        cardPanel.setLayout(new BoxLayout(cardPanel, BoxLayout.Y_AXIS));
        cardPanel.setBackground(COLOR_CARD);
        cardPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(Color.WHITE, 2),
                new EmptyBorder(44, 52, 44, 52)));
        cardPanel.setPreferredSize(new Dimension(460, 620));
        cardPanel.setMaximumSize(new Dimension(460, 620));
        cardPanel.setMinimumSize(new Dimension(460, 620));
        cardPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        // 1. Header & Title Section
        lblTitle = new JLabel("USER LOGIN", SwingConstants.CENTER);
        lblTitle.setFont(new Font("Segoe UI", Font.BOLD, 28));
        lblTitle.setForeground(COLOR_TEXT_LIGHT);
        lblTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        lblTitle.setMaximumSize(new Dimension(400, 40));

        // 2. Mode Selector Tabs
        JPanel tabContainer = new JPanel(new GridLayout(1, 2, 10, 0));
        tabContainer.setOpaque(false);
        tabContainer.setMaximumSize(new Dimension(400, 54));

        btnUserTab = createTabButton("User Login", true);
        btnAdminTab = createTabButton("Admin Login", false);

        btnUserTab.addActionListener(e -> setLoginMode(false));
        btnAdminTab.addActionListener(e -> setLoginMode(true));

        tabContainer.add(btnUserTab);
        tabContainer.add(btnAdminTab);

        // 3. Input Form Controls
        JLabel lblUser = createFieldLabel("Username");
        txtUsername = createCustomTextField();

        JLabel lblPass = createFieldLabel("Password");
        txtPassword = createCustomPasswordField();

        // 4. Inline Status / Error Message Label
        lblStatusMessage = new JLabel(" ", SwingConstants.CENTER);
        lblStatusMessage.setFont(new Font("Segoe UI", Font.BOLD, 15));
        lblStatusMessage.setForeground(COLOR_ACCENT);
        lblStatusMessage.setAlignmentX(Component.CENTER_ALIGNMENT);
        lblStatusMessage.setMaximumSize(new Dimension(400, 26));

        // 5. Action / Submit Button
        btnSubmit = new JButton("SIGN IN");
        btnSubmit.setFont(new Font("Segoe UI", Font.BOLD, 18));
        btnSubmit.setForeground(Color.WHITE);
        btnSubmit.setBackground(COLOR_ACCENT);
        btnSubmit.setFocusPainted(false);
        btnSubmit.setBorderPainted(false);
        btnSubmit.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnSubmit.setMaximumSize(new Dimension(400, 58));
        btnSubmit.setAlignmentX(Component.CENTER_ALIGNMENT);

        // Hover Effect
        btnSubmit.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btnSubmit.setBackground(COLOR_ACCENT.brighter());
            }

            @Override
            public void mouseExited(MouseEvent e) {
                btnSubmit.setBackground(COLOR_ACCENT);
            }
        });

        btnSubmit.addActionListener(e -> handleLogin());

        // Assembly
        cardPanel.add(tabContainer);
        cardPanel.add(Box.createRigidArea(new Dimension(0, 30)));
        cardPanel.add(lblTitle);
        cardPanel.add(Box.createRigidArea(new Dimension(0, 30)));
        cardPanel.add(lblUser);
        cardPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        cardPanel.add(txtUsername);
        cardPanel.add(Box.createRigidArea(new Dimension(0, 22)));
        cardPanel.add(lblPass);
        cardPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        cardPanel.add(txtPassword);
        cardPanel.add(Box.createRigidArea(new Dimension(0, 16)));
        cardPanel.add(lblStatusMessage);
        cardPanel.add(Box.createRigidArea(new Dimension(0, 22)));
        cardPanel.add(btnSubmit);

        return cardPanel;
    }

    private BufferedImage loadBackgroundImage() {
        // Prefer the loose file (run.sh launches from the project directory),
        // then fall back to the classpath, then give up gracefully.
        try {
            File file = new File(BACKGROUND_IMAGE_PATH);
            if (file.isFile()) {
                return ImageIO.read(file);
            }
        } catch (IOException ex) {
            // fall through to classpath
        }

        try {
            java.net.URL resource = LoginPage.class.getResource("/" + BACKGROUND_IMAGE_PATH);
            if (resource != null) {
                return ImageIO.read(resource);
            }
        } catch (IOException ex) {
            // ignore, use solid background
        }

        return null;
    }

    // Paints the hero artwork scaled to cover the whole panel (aspect preserved).
    private static class ImagePanel extends JPanel {
        private final BufferedImage image;

        ImagePanel(BufferedImage image) {
            this.image = image;
            setOpaque(true);
            setBackground(COLOR_BG);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (image == null || getWidth() <= 0 || getHeight() <= 0) {
                return;
            }

            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_INTERPOLATION,
                    RenderingHints.VALUE_INTERPOLATION_BILINEAR);
            g2.setRenderingHint(RenderingHints.KEY_RENDERING,
                    RenderingHints.VALUE_RENDER_QUALITY);

            int panelW = getWidth();
            int panelH = getHeight();
            double scale = Math.max((double) panelW / image.getWidth(),
                    (double) panelH / image.getHeight());

            int drawW = (int) Math.ceil(image.getWidth() * scale);
            int drawH = (int) Math.ceil(image.getHeight() * scale);
            int x = (panelW - drawW) / 2;
            int y = (panelH - drawH) / 2;

            g2.drawImage(image, x, y, drawW, drawH, null);
            g2.dispose();
        }
    }

    private void setLoginMode(boolean isAdmin) {
        this.isAdminMode = isAdmin;
        txtUsername.setText("");
        txtPassword.setText("");
        clearStatusMessage();

        if (isAdmin) {
            lblTitle.setText("ADMIN LOGIN");
            btnAdminTab.setBackground(COLOR_ACCENT);
            btnAdminTab.setForeground(Color.WHITE);
            btnUserTab.setBackground(COLOR_INPUT_BG);
            btnUserTab.setForeground(COLOR_MUTED_TEXT);
        } else {
            lblTitle.setText("USER LOGIN");
            btnUserTab.setBackground(COLOR_ACCENT);
            btnUserTab.setForeground(Color.WHITE);
            btnAdminTab.setBackground(COLOR_INPUT_BG);
            btnAdminTab.setForeground(COLOR_MUTED_TEXT);
        }
    }

    private JButton createTabButton(String text, boolean active) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 15));
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        if (active) {
            btn.setBackground(COLOR_ACCENT);
            btn.setForeground(Color.WHITE);
        } else {
            btn.setBackground(COLOR_INPUT_BG);
            btn.setForeground(COLOR_MUTED_TEXT);
        }
        return btn;
    }

    private JLabel createFieldLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("Segoe UI", Font.BOLD, 15));
        label.setForeground(COLOR_TEXT_LIGHT);
        label.setAlignmentX(Component.CENTER_ALIGNMENT);
        label.setMaximumSize(new Dimension(400, 26));
        return label;
    }

    private JTextField createCustomTextField() {
        JTextField field = new JTextField();
        styleInputField(field);
        return field;
    }

    private JPasswordField createCustomPasswordField() {
        JPasswordField field = new JPasswordField();
        styleInputField(field);
        return field;
    }

    private void styleInputField(JTextField field) {
        field.setMaximumSize(new Dimension(400, 52));
        field.setBackground(COLOR_INPUT_BG);
        field.setForeground(COLOR_TEXT_LIGHT);
        field.setCaretColor(COLOR_TEXT_LIGHT);
        field.setFont(new Font("Segoe UI", Font.PLAIN, 16));
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COLOR_MUTED_TEXT, 1),
                BorderFactory.createEmptyBorder(8, 14, 8, 14)
        ));
    }

    private void handleLogin() {
        String enteredUser = txtUsername.getText().trim();
        String enteredPass = new String(txtPassword.getPassword()).trim();

        if (enteredUser.isEmpty() || enteredPass.isEmpty()) {
            showInlineMessage("Please enter username & password.", false);
            return;
        }

        // Live JDBC MySQL Authentication
        boolean isValid = DatabaseManager.validateLogin(enteredUser, enteredPass, isAdminMode);

        if (isValid) {
            showInlineMessage("Login verified and successful!", true);

            // Delay slightly or transition directly to HomePage
            Timer timer = new Timer(500, e -> {
                this.dispose(); // Close Login Window
                HomePage homePage = new HomePage(enteredUser, isAdminMode);
                homePage.setVisible(true);
            });
            timer.setRepeats(false);
            timer.start();

        } else {
            String roleText = isAdminMode ? "Admin" : "User";
            showInlineMessage("Invalid " + roleText + " Credentials!", false);
        }
    }

    private void showInlineMessage(String message, boolean isSuccess) {
        lblStatusMessage.setText(message);
        lblStatusMessage.setForeground(isSuccess ? COLOR_SUCCESS : COLOR_ACCENT);
    }

    private void clearStatusMessage() {
        lblStatusMessage.setText(" ");
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            LoginPage loginPage = new LoginPage();
            loginPage.setVisible(true);
        });
    }
}
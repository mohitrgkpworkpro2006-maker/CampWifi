import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;

public class HomePage extends JFrame {

    // Color Palette Definitions
    private static final Color COLOR_BG = Color.decode("#1A1A2E");
    private static final Color COLOR_CARD = Color.decode("#143763");
    private static final Color COLOR_ACCENT = Color.decode("#EF3B5B");
    private static final Color COLOR_TEXT_LIGHT = Color.decode("#E8EBF1");
    private static final Color COLOR_INPUT_BG = new Color(26, 26, 46, 180);
    private static final Color COLOR_MUTED_TEXT = new Color(232, 235, 241, 140);
    private static final Color COLOR_SUCCESS = new Color(46, 204, 113);

    // Enlarged Fonts
    private static final Font FONT_HEADER_TITLE = new Font(Font.SANS_SERIF, Font.BOLD, 34);
    private static final Font FONT_CARD_TITLE = new Font(Font.SANS_SERIF, Font.BOLD, 24);
    private static final Font FONT_SUBTITLE = new Font(Font.SANS_SERIF, Font.ITALIC, 16);
    private static final Font FONT_LABEL = new Font(Font.SANS_SERIF, Font.BOLD, 18);
    private static final Font FONT_INPUT = new Font(Font.SANS_SERIF, Font.PLAIN, 18);
    private static final Font FONT_BUTTON = new Font(Font.SANS_SERIF, Font.BOLD, 20);
    private static final Font FONT_TABLE_HEADER = new Font(Font.SANS_SERIF, Font.BOLD, 18);
    private static final Font FONT_TABLE_CELL = new Font(Font.SANS_SERIF, Font.PLAIN, 17);

    // Session Variables
    private String currentUsername = "Student User";
    private boolean isAdmin = false;

    // Coverage Lookup Form Controls
    private JRadioButton radioLookupBlockA;
    private JRadioButton radioLookupBlockB;
    private JComboBox<String> comboLookupLocation;
    private JComboBox<String> comboLookupSim;
    private JLabel lblLookupResult;

    // Community Hotspot Form Controls
    private JTextField txtHotspotLocation;
    private JRadioButton radioReportBlockA;
    private JRadioButton radioReportBlockB;
    private JComboBox<String> comboHotspotFloor;
    private JComboBox<String> comboHotspotSim;
    private JComboBox<String> comboReportType;
    private JLabel lblHotspotStatus;

    // Admin Table Controls
    private JTable adminReportsTable;
    private DefaultTableModel adminReportsModel;
    private JLabel lblAdminStatus;

    public HomePage() {
        this("username", false);
    }

    public HomePage(String username, boolean isAdmin) {
        this.currentUsername = username;
        this.isAdmin = isAdmin;
        initUI();
    }

    private void initUI() {
        setTitle("Campus Wi-Fi & Deadzone Mapper - Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        // Main Vertical Stack Container
        JPanel mainPanel = new JPanel(new BorderLayout(0, 25));
        mainPanel.setBackground(COLOR_BG);
        mainPanel.setBorder(new EmptyBorder(30, 40, 35, 40));

        // 1. Top Navigation Bar
        mainPanel.add(createHeaderPanel(), BorderLayout.NORTH);

        // 2. Central Content Stack
        JPanel contentStack = new JPanel();
        contentStack.setLayout(new BoxLayout(contentStack, BoxLayout.Y_AXIS));
        contentStack.setOpaque(false);

        // High-Connectivity Hubs Table
        JPanel hubsPanel = createHubsTablePanel();
        hubsPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        contentStack.add(hubsPanel);
        contentStack.add(Box.createRigidArea(new Dimension(0, 25)));

        // User Tools (Lookup + Submission)
        JPanel toolsPanel = createBottomToolsPanel();
        toolsPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
        contentStack.add(toolsPanel);

        // Admin Management Panel (Rendered only if logged in as Admin)
        if (isAdmin) {
            contentStack.add(Box.createRigidArea(new Dimension(0, 25)));
            JPanel adminPanel = createAdminManagementPanel();
            adminPanel.setAlignmentX(Component.CENTER_ALIGNMENT);
            contentStack.add(adminPanel);
        }

        JScrollPane mainScrollPane = new JScrollPane(contentStack);
        mainScrollPane.setOpaque(false);
        mainScrollPane.getViewport().setOpaque(false);
        mainScrollPane.setBorder(BorderFactory.createEmptyBorder());
        mainScrollPane.getVerticalScrollBar().setUnitIncrement(16);

        mainPanel.add(mainScrollPane, BorderLayout.CENTER);

        add(mainPanel);
    }

    private JPanel createHeaderPanel() {
        JPanel header = new JPanel(new BorderLayout());
        header.setOpaque(false);

        JLabel lblTitle = new JLabel("CAMPUS WI-FI & DEADZONE MAPPER");
        lblTitle.setFont(FONT_HEADER_TITLE);
        lblTitle.setForeground(COLOR_TEXT_LIGHT);

        JPanel rightHeader = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 0));
        rightHeader.setOpaque(false);

        String roleText = isAdmin ? "Administrator" : "Student";
        JLabel lblUser = new JLabel("Logged in as: " + currentUsername + " (" + roleText + ")");
        lblUser.setFont(new Font(Font.SANS_SERIF, Font.PLAIN, 18));
        lblUser.setForeground(COLOR_MUTED_TEXT);

        JButton btnLogout = new JButton("Logout");
        btnLogout.setFont(FONT_BUTTON);
        btnLogout.setForeground(Color.WHITE);
        btnLogout.setBackground(COLOR_ACCENT);
        btnLogout.setFocusPainted(false);
        btnLogout.setBorderPainted(false);
        btnLogout.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btnLogout.setPreferredSize(new Dimension(140, 48));

        btnLogout.addActionListener(e -> {
            int choice = JOptionPane.showConfirmDialog(this,
                    "Are you sure you want to log out?",
                    "Confirm Logout",
                    JOptionPane.YES_NO_OPTION);
            if (choice == JOptionPane.YES_OPTION) {
                this.dispose();
                new LoginPage().setVisible(true);
            }
        });

        rightHeader.add(lblUser);
        rightHeader.add(btnLogout);

        header.add(lblTitle, BorderLayout.WEST);
        header.add(rightHeader, BorderLayout.EAST);

        return header;
    }

    private JPanel createHubsTablePanel() {
        JPanel card = createCardPanel("Guaranteed High-Connectivity Campus Hubs");

        JLabel lblInfo = new JLabel("* Signal strength rated from 1/5 (Weak) to 5/5 (Excellent) based on average speed and stability.");
        lblInfo.setFont(FONT_SUBTITLE);
        lblInfo.setForeground(COLOR_MUTED_TEXT);
        lblInfo.setBorder(new EmptyBorder(0, 0, 15, 0));

        String[] columnNames = {"Location", "Vi Signal", "Airtel Signal", "Jio Signal", "BSNL Signal"};

        Object[][] data;
        try {
            data = DatabaseManager.getGuaranteedHubs();
        } catch (Exception e) {
            data = new Object[0][5];
        }

        DefaultTableModel model = new DefaultTableModel(data, columnNames) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        JTable table = new JTable(model);
        table.setBackground(COLOR_INPUT_BG);
        table.setForeground(COLOR_TEXT_LIGHT);
        table.setGridColor(COLOR_CARD);
        table.setRowHeight(58);
        table.setFont(FONT_TABLE_CELL);
        table.setSelectionBackground(COLOR_ACCENT);
        table.setSelectionForeground(Color.WHITE);

        JTableHeader header = table.getTableHeader();
        header.setBackground(COLOR_CARD.brighter());
        header.setForeground(COLOR_TEXT_LIGHT);
        header.setFont(FONT_TABLE_HEADER);
        header.setPreferredSize(new Dimension(0, 48));

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 0; i < table.getColumnCount(); i++) {
            table.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

        JScrollPane scrollPane = new JScrollPane(table);
        scrollPane.getViewport().setBackground(COLOR_CARD);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.setPreferredSize(new Dimension(0, 320));

        JPanel container = new JPanel(new BorderLayout());
        container.setOpaque(false);
        container.add(lblInfo, BorderLayout.NORTH);
        container.add(scrollPane, BorderLayout.CENTER);

        card.add(container, BorderLayout.CENTER);
        return card;
    }

    private JPanel createBottomToolsPanel() {
        JPanel container = new JPanel(new GridLayout(1, 2, 25, 0));
        container.setOpaque(false);

        // Tool 1: Refined Signal Lookup Panel
        JPanel lookupCard = createCardPanel("Find Best Signal Spot");
        JPanel lookupForm = new JPanel(new GridBagLayout());
        lookupForm.setOpaque(false);
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        radioLookupBlockA = new JRadioButton("Block A", true);
        radioLookupBlockB = new JRadioButton("Block B");
        styleRadioButton(radioLookupBlockA);
        styleRadioButton(radioLookupBlockB);

        ButtonGroup lookupGroup = new ButtonGroup();
        lookupGroup.add(radioLookupBlockA);
        lookupGroup.add(radioLookupBlockB);

        JPanel lookupRadioPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
        lookupRadioPanel.setOpaque(false);
        lookupRadioPanel.add(radioLookupBlockA);
        lookupRadioPanel.add(radioLookupBlockB);

        comboLookupLocation = new JComboBox<>();
        styleComboBox(comboLookupLocation);
        updateLookupLocations(true);

        radioLookupBlockA.addActionListener(e -> updateLookupLocations(true));
        radioLookupBlockB.addActionListener(e -> updateLookupLocations(false));

        String[] sims = {"Campus Wi-Fi", "Vi", "Airtel", "Jio", "BSNL"};
        comboLookupSim = new JComboBox<>(sims);
        styleComboBox(comboLookupSim);

        JButton btnLookup = new JButton("Check Coverage Spot");
        stylePrimaryButton(btnLookup);

        lblLookupResult = new JLabel("Select Block & Room to find optimal coverage.", SwingConstants.CENTER);
        lblLookupResult.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 18));
        lblLookupResult.setForeground(COLOR_TEXT_LIGHT);

        btnLookup.addActionListener(e -> {
            String selectedLocation = (String) comboLookupLocation.getSelectedItem();
            String selectedSim = (String) comboLookupSim.getSelectedItem();
            String optimalSpot = getOptimalSpotResult(selectedLocation);

            lblLookupResult.setText("Optimal Spot (" + selectedLocation + " - " + selectedSim + "): " + optimalSpot);
            lblLookupResult.setForeground(COLOR_SUCCESS);
        });

        gbc.gridx = 0; gbc.gridy = 0;
        lookupForm.add(createLabel("Select Block:"), gbc);
        gbc.gridx = 1;
        lookupForm.add(lookupRadioPanel, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        lookupForm.add(createLabel("Select Room:"), gbc);
        gbc.gridx = 1;
        lookupForm.add(comboLookupLocation, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        lookupForm.add(createLabel("Select Service:"), gbc);
        gbc.gridx = 1;
        lookupForm.add(comboLookupSim, gbc);

        gbc.gridx = 0; gbc.gridy = 3; gbc.gridwidth = 2;
        lookupForm.add(btnLookup, gbc);

        gbc.gridy = 4;
        lookupForm.add(lblLookupResult, gbc);

        lookupCard.add(lookupForm, BorderLayout.CENTER);

        // Tool 2: Community Submission
        JPanel communityCard = createCardPanel("Help the Community (Report Hotspot/Deadzone)");
        JPanel communityForm = new JPanel(new GridBagLayout());
        communityForm.setOpaque(false);

        txtHotspotLocation = new JTextField();
        styleTextField(txtHotspotLocation);

        radioReportBlockA = new JRadioButton("Block A", true);
        radioReportBlockB = new JRadioButton("Block B");
        styleRadioButton(radioReportBlockA);
        styleRadioButton(radioReportBlockB);

        ButtonGroup reportGroup = new ButtonGroup();
        reportGroup.add(radioReportBlockA);
        reportGroup.add(radioReportBlockB);

        JPanel reportRadioPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 0));
        reportRadioPanel.setOpaque(false);
        reportRadioPanel.add(radioReportBlockA);
        reportRadioPanel.add(radioReportBlockB);

        String[] floors = {"First Floor", "Second Floor", "Third Floor", "Fourth Floor"};
        comboHotspotFloor = new JComboBox<>(floors);
        styleComboBox(comboHotspotFloor);

        comboHotspotSim = new JComboBox<>(sims);
        styleComboBox(comboHotspotSim);

        String[] types = {"Hotspot", "Deadzone"};
        comboReportType = new JComboBox<>(types);
        styleComboBox(comboReportType);

        JButton btnSubmitHotspot = new JButton("Submit Location Data");
        stylePrimaryButton(btnSubmitHotspot);

        lblHotspotStatus = new JLabel(" ", SwingConstants.CENTER);
        lblHotspotStatus.setFont(new Font(Font.SANS_SERIF, Font.BOLD, 18));
        lblHotspotStatus.setForeground(COLOR_ACCENT);

        btnSubmitHotspot.addActionListener(e -> {
            String loc = txtHotspotLocation.getText().trim();
            if (loc.isEmpty()) {
                lblHotspotStatus.setText("Please enter a location name!");
                lblHotspotStatus.setForeground(COLOR_ACCENT);
                return;
            }

            String selBlock = radioReportBlockA.isSelected() ? "Block A" : "Block B";
            String selFloor = (String) comboHotspotFloor.getSelectedItem();
            String selSim = (String) comboHotspotSim.getSelectedItem();
            String selType = (String) comboReportType.getSelectedItem();

            boolean success = DatabaseManager.addCommunityHotspot(loc, selBlock, selFloor, selSim, selType, currentUsername);

            if (success) {
                lblHotspotStatus.setText("Submitted! Awaiting Admin Approval.");
                lblHotspotStatus.setForeground(COLOR_SUCCESS);
                txtHotspotLocation.setText("");
                if (isAdmin) {
                    refreshAdminReportsTable();
                }
            } else {
                lblHotspotStatus.setText("Database error: Could not save report.");
                lblHotspotStatus.setForeground(COLOR_ACCENT);
            }
        });

        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 1;
        communityForm.add(createLabel("Location:"), gbc);
        gbc.gridx = 1;
        communityForm.add(txtHotspotLocation, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        communityForm.add(createLabel("Block Number:"), gbc);
        gbc.gridx = 1;
        communityForm.add(reportRadioPanel, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        communityForm.add(createLabel("Floor Number:"), gbc);
        gbc.gridx = 1;
        communityForm.add(comboHotspotFloor, gbc);

        gbc.gridx = 0; gbc.gridy = 3;
        communityForm.add(createLabel("SIM / Service:"), gbc);
        gbc.gridx = 1;
        communityForm.add(comboHotspotSim, gbc);

        gbc.gridx = 0; gbc.gridy = 4;
        communityForm.add(createLabel("Report Type:"), gbc);
        gbc.gridx = 1;
        communityForm.add(comboReportType, gbc);

        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;
        communityForm.add(btnSubmitHotspot, gbc);

        gbc.gridy = 6;
        communityForm.add(lblHotspotStatus, gbc);

        communityCard.add(communityForm, BorderLayout.CENTER);

        container.add(lookupCard);
        container.add(communityCard);

        return container;
    }

    private void updateLookupLocations(boolean isBlockA) {
        comboLookupLocation.removeAllItems();
        String blockName = isBlockA ? "Block A" : "Block B";

        if (isBlockA) {
            comboLookupLocation.addItem("A 305");
            comboLookupLocation.addItem("A 207");
            comboLookupLocation.addItem("A 102");
            comboLookupLocation.addItem("A 005");
        } else {
            comboLookupLocation.addItem("B 305");
            comboLookupLocation.addItem("Senatus Hall");
            comboLookupLocation.addItem("B 103");
        }

        try {
            List<String> approvedSpots = DatabaseManager.getApprovedLocationsByBlock(blockName);
            for (String spot : approvedSpots) {
                comboLookupLocation.addItem(spot + " (User Reported)");
            }
        } catch (Exception e) {
            // Silently ignore DB connectivity drop
        }
    }

    private String getOptimalSpotResult(String location) {
        if (location == null) return "N/A";

        if (location.contains("(User Reported)")) {
            return "Community Verified Location [4/5 Signal]";
        }

        switch (location) {
            case "A 305":
                return "Near Pascal Hall [4/5 Signal]";
            case "A 207":
                return "Near Room A 200 [4/5 Signal]";
            case "A 102":
                return "Near Shannon Hall [5/5 Signal]";
            case "A 005":
                return "Near HOD room EEE [4/5 Signal]";
            case "B 305":
                return "Near A 300 [4/5 Signal]";
            case "Senatus Hall":
                return "Senatus Hall [5/5 Signal]";
            case "B 103":
                return "Near Registration Desk [4/5 Signal]";
            default:
                return "Corridor Center [3/5 Signal]";
        }
    }

    // --- Admin Management Section ---
    private JPanel createAdminManagementPanel() {
        JPanel card = createCardPanel("Admin Management: Community Hotspot Reports");

        String[] columnNames = {"Report ID", "Location Name", "Block", "Floor", "SIM / Service", "Type", "Status", "Submitted By", "Timestamp"};
        Object[][] data = fetchCommunityHotspotsData();

        adminReportsModel = new DefaultTableModel(data, columnNames) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        adminReportsTable = new JTable(adminReportsModel);
        adminReportsTable.setBackground(COLOR_INPUT_BG);
        adminReportsTable.setForeground(COLOR_TEXT_LIGHT);
        adminReportsTable.setGridColor(COLOR_CARD);
        adminReportsTable.setRowHeight(45);
        adminReportsTable.setFont(FONT_TABLE_CELL);
        adminReportsTable.setSelectionBackground(COLOR_ACCENT);
        adminReportsTable.setSelectionForeground(Color.WHITE);

        JTableHeader header = adminReportsTable.getTableHeader();
        header.setBackground(COLOR_CARD.brighter());
        header.setForeground(COLOR_TEXT_LIGHT);
        header.setFont(FONT_TABLE_HEADER);
        header.setPreferredSize(new Dimension(0, 42));

        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 0; i < adminReportsTable.getColumnCount(); i++) {
            adminReportsTable.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }

        JScrollPane scrollPane = new JScrollPane(adminReportsTable);
        scrollPane.getViewport().setBackground(COLOR_CARD);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.setPreferredSize(new Dimension(0, 220));

        JPanel actionBar = new JPanel(new FlowLayout(FlowLayout.RIGHT, 15, 10));
        actionBar.setOpaque(false);

        JButton btnApprove = new JButton("Approve Report");
        stylePrimaryButton(btnApprove);
        btnApprove.setPreferredSize(new Dimension(200, 45));

        JButton btnReject = new JButton("Reject / Delete");
        stylePrimaryButton(btnReject);
        btnReject.setPreferredSize(new Dimension(200, 45));

        JButton btnRefresh = new JButton("Refresh");
        stylePrimaryButton(btnRefresh);
        btnRefresh.setPreferredSize(new Dimension(140, 45));

        lblAdminStatus = new JLabel(" ", SwingConstants.LEFT);
        lblAdminStatus.setFont(FONT_LABEL);
        lblAdminStatus.setForeground(COLOR_SUCCESS);

        btnRefresh.addActionListener(e -> refreshAdminReportsTable());

        // Approve Action
        btnApprove.addActionListener(e -> {
            int selectedRow = adminReportsTable.getSelectedRow();
            if (selectedRow == -1) {
                lblAdminStatus.setText("Please select a report row to approve.");
                lblAdminStatus.setForeground(COLOR_ACCENT);
                return;
            }

            String currentStatus = adminReportsModel.getValueAt(selectedRow, 6).toString();
            if ("Approved".equalsIgnoreCase(currentStatus)) {
                lblAdminStatus.setText("Report is already approved!");
                lblAdminStatus.setForeground(COLOR_ACCENT);
                return;
            }

            int reportId = Integer.parseInt(adminReportsModel.getValueAt(selectedRow, 0).toString());
            boolean approved = DatabaseManager.approveCommunityHotspot(reportId);

            if (approved) {
                lblAdminStatus.setText("Report ID " + reportId + " approved & added to lookup!");
                lblAdminStatus.setForeground(COLOR_SUCCESS);
                refreshAdminReportsTable();
                updateLookupLocations(radioLookupBlockA.isSelected());
            } else {
                lblAdminStatus.setText("Failed to approve report ID " + reportId + ".");
                lblAdminStatus.setForeground(COLOR_ACCENT);
            }
        });

        // Reject / Delete Action (Works on both Pending AND Approved entries)
        btnReject.addActionListener(e -> {
            int selectedRow = adminReportsTable.getSelectedRow();
            if (selectedRow == -1) {
                lblAdminStatus.setText("Please select a report row to reject/delete.");
                lblAdminStatus.setForeground(COLOR_ACCENT);
                return;
            }

            int reportId = Integer.parseInt(adminReportsModel.getValueAt(selectedRow, 0).toString());
            boolean deleted = DatabaseManager.deleteCommunityHotspot(reportId);

            if (deleted) {
                lblAdminStatus.setText("Report ID " + reportId + " deleted successfully.");
                lblAdminStatus.setForeground(COLOR_SUCCESS);
                refreshAdminReportsTable();
                updateLookupLocations(radioLookupBlockA.isSelected()); // Synchronize room dropdown immediately
            } else {
                lblAdminStatus.setText("Failed to delete report ID " + reportId + ".");
                lblAdminStatus.setForeground(COLOR_ACCENT);
            }
        });

        actionBar.add(lblAdminStatus);
        actionBar.add(btnApprove);
        actionBar.add(btnReject);
        actionBar.add(btnRefresh);

        JPanel container = new JPanel(new BorderLayout(0, 10));
        container.setOpaque(false);
        container.add(scrollPane, BorderLayout.CENTER);
        container.add(actionBar, BorderLayout.SOUTH);

        card.add(container, BorderLayout.CENTER);
        return card;
    }

    private Object[][] fetchCommunityHotspotsData() {
        try {
            return DatabaseManager.getAllCommunityHotspots();
        } catch (Exception e) {
            return new Object[0][9];
        }
    }

    private void refreshAdminReportsTable() {
        if (adminReportsModel != null) {
            Object[][] data = fetchCommunityHotspotsData();
            adminReportsModel.setRowCount(0);
            for (Object[] row : data) {
                adminReportsModel.addRow(row);
            }
        }
    }

    private JPanel createCardPanel(String titleText) {
        JPanel card = new JPanel(new BorderLayout(0, 15));
        card.setBackground(COLOR_CARD);
        card.setBorder(new EmptyBorder(22, 28, 22, 28));

        JLabel title = new JLabel(titleText);
        title.setFont(FONT_CARD_TITLE);
        title.setForeground(COLOR_TEXT_LIGHT);
        card.add(title, BorderLayout.NORTH);

        return card;
    }

    private JLabel createLabel(String text) {
        JLabel label = new JLabel(text);
        label.setFont(FONT_LABEL);
        label.setForeground(COLOR_TEXT_LIGHT);
        return label;
    }

    private void styleRadioButton(JRadioButton radio) {
        radio.setFont(FONT_LABEL);
        radio.setForeground(COLOR_TEXT_LIGHT);
        radio.setBackground(COLOR_CARD);
        radio.setFocusPainted(false);
        radio.setCursor(new Cursor(Cursor.HAND_CURSOR));
    }

    private void styleTextField(JTextField field) {
        field.setPreferredSize(new Dimension(260, 48));
        field.setBackground(COLOR_INPUT_BG);
        field.setForeground(COLOR_TEXT_LIGHT);
        field.setCaretColor(COLOR_TEXT_LIGHT);
        field.setFont(FONT_INPUT);
        field.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(COLOR_MUTED_TEXT, 1),
                BorderFactory.createEmptyBorder(6, 12, 6, 12)
        ));
    }

    private void styleComboBox(JComboBox<String> box) {
        box.setPreferredSize(new Dimension(260, 48));
        box.setBackground(COLOR_INPUT_BG);
        box.setForeground(COLOR_TEXT_LIGHT);
        box.setFont(FONT_INPUT);
    }

    private void stylePrimaryButton(JButton btn) {
        btn.setFont(FONT_BUTTON);
        btn.setForeground(Color.WHITE);
        btn.setBackground(COLOR_ACCENT);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(260, 52));

        btn.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(COLOR_ACCENT.brighter());
            }

            @Override
            public void mouseExited(MouseEvent e) {
                btn.setBackground(COLOR_ACCENT);
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            HomePage homePage = new HomePage("username", false);
            homePage.setVisible(true);
        });
    }
}
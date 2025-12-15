package gui;

import smart_home.controller.GamingHubController;

import javax.swing.*;
import java.awt.*;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;

public class MainGUI extends JFrame {

    private final GamingHubController controller;

    private JTextArea logArea;
    private JComboBox<String> gameModeCombo;
    private JLabel statusLabel;
    private JPanel devicePanel;

    // Device cards and status labels
    private JPanel rgbCard, thermoCard, chairCard, soundCard, energyCard;
    private JLabel rgbStatus, thermoStatus, chairStatus, soundStatus, energyStatus;

    public MainGUI(GamingHubController controller) {
        this.controller = controller;
        setupGUI();
    }

    private void setupGUI() {
        setTitle("Gamer's Paradise Smart Home");
        setSize(1000, 750);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        getContentPane().setBackground(new Color(20, 20, 30));

        // ================= TOP =================
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(30, 30, 45));
        topPanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JLabel titleLabel = new JLabel("GAMER'S PARADISE SMART HOME", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Segoe UI", Font.BOLD, 28));
        titleLabel.setForeground(new Color(0, 200, 255));

        statusLabel = new JLabel("System Ready | 4 Devices Connected", SwingConstants.CENTER);
        statusLabel.setForeground(new Color(180, 255, 180));

        topPanel.add(titleLabel, BorderLayout.CENTER);
        topPanel.add(statusLabel, BorderLayout.SOUTH);
        add(topPanel, BorderLayout.NORTH);

        // ================= DEVICE CARDS =================
        devicePanel = new JPanel(new GridLayout(2, 3, 20, 20));
        devicePanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        devicePanel.setBackground(new Color(20, 20, 30));

        rgbCard = createDeviceCard("RGB Lights", "", new Color(255, 100, 100), rgbStatus = new JLabel());
        thermoCard = createDeviceCard("Thermostat", "️", new Color(100, 200, 255), thermoStatus = new JLabel());
        chairCard = createDeviceCard("Gaming Chair", "", new Color(255, 200, 100), chairStatus = new JLabel());
        soundCard = createDeviceCard("Sound System", "", new Color(100, 255, 150), soundStatus = new JLabel());

        // Energy Dashboard
        energyCard = createDeviceCard("Energy Dashboard", "⚡", new Color(255, 255, 100), energyStatus = new JLabel("Click to open"));
        energyCard.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                new EnergyDashboardGUI(controller.getDevices());
            }
        });

        add(devicePanel, BorderLayout.CENTER);

        // ================= CONTROLS =================
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        bottomPanel.setBackground(new Color(20, 20, 30));

        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 5));
        controlPanel.setBackground(new Color(30, 30, 45));

        JLabel modeLabel = new JLabel("Select Game Mode:");
        modeLabel.setForeground(Color.WHITE);
        modeLabel.setFont(new Font("Segoe UI", Font.BOLD, 14));
        controlPanel.add(modeLabel);

        // FIXED: Changed "TOURMENT" to "TOURNAMENT"
        String[] modes = { "FPS", "RPG", "RACING", "STREAMING", "TOURNAMENT"};
        gameModeCombo = new JComboBox<>(modes);
        gameModeCombo.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        controlPanel.add(gameModeCombo);

        JButton activateBtn = createStyledButton("ACTIVATE MODE", new Color(0, 150, 255));
        activateBtn.addActionListener(e -> activateGameMode());
        controlPanel.add(activateBtn);

        JButton healthBtn = createStyledButton("HEALTH CHECK", new Color(255, 100, 100));
        healthBtn.addActionListener(e -> showHealthCheck());
        controlPanel.add(healthBtn);

        bottomPanel.add(controlPanel, BorderLayout.NORTH);

        // ================= LOG AREA =================
        logArea = new JTextArea(8, 60);
        logArea.setEditable(false);
        logArea.setBackground(new Color(25, 25, 35));
        logArea.setForeground(Color.WHITE);
        logArea.setFont(new Font("Consolas", Font.PLAIN, 13));
        logArea.setBorder(BorderFactory.createTitledBorder(
                BorderFactory.createLineBorder(new Color(0, 200, 255)),
                "System Log",
                0, 0,
                new Font("Segoe UI", Font.BOLD, 14),
                Color.WHITE
        ));
        logArea.setText("=== SYSTEM LOG ===\n");

        bottomPanel.add(new JScrollPane(logArea), BorderLayout.CENTER);

        add(bottomPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    private JPanel createDeviceCard(String name, String emoji, Color color, JLabel status) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(new Color(40, 40, 55));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(color, 3),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));

        JLabel header = new JLabel(emoji + " " + name, SwingConstants.CENTER);
        header.setForeground(color);
        header.setFont(new Font("Segoe UI", Font.BOLD, 16));

        status.setText("Ready");
        status.setForeground(Color.LIGHT_GRAY);
        status.setHorizontalAlignment(SwingConstants.CENTER);

        card.add(header, BorderLayout.NORTH);
        card.add(status, BorderLayout.CENTER);

        card.setCursor(new Cursor(Cursor.HAND_CURSOR));
        devicePanel.add(card);
        return card;
    }

    private JButton createStyledButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setBorder(BorderFactory.createEmptyBorder(8, 15, 8, 15));
        return btn;
    }

    private void activateGameMode() {
        String mode = (String) gameModeCombo.getSelectedItem();
        controller.activateGameMode(mode);
        applyAtmosphere(mode);
        log("Activated game mode: " + mode);
    }

    private void applyAtmosphere(String mode) {
        Color rgbEffect;
        switch (mode.toUpperCase()) {  
            case "FPS":
                rgbEffect = new Color(180, 0, 0); 
                rgbStatus.setText("Red | Focus");
                thermoStatus.setText("18°C | Cool for Focus");
                chairStatus.setText("Aggressive Position");
                soundStatus.setText("Focus Audio");
                break;
            case "RPG":
                rgbEffect = new Color(0, 120, 255); 
                rgbStatus.setText("Blue | Immersive");
                thermoStatus.setText("20°C | Comfortable");
                chairStatus.setText("Relaxed Position");
                soundStatus.setText("Fantasy Ambient");
                break;
            case "RACING":
                rgbEffect = new Color(255, 140, 0); 
                rgbStatus.setText("Orange | Dynamic");
                thermoStatus.setText("19°C | Moderate");
                chairStatus.setText("Racing Position");
                soundStatus.setText("Fast Beats");
                break;
            case "TOURNAMENT":  
                rgbEffect = new Color(140, 0, 255); 
                rgbStatus.setText("Purple | Pro");
                thermoStatus.setText("20°C | Pro");
                chairStatus.setText("Performance Mode");
                soundStatus.setText("Hype Music");
                break;
            case "STREAMING":
                rgbEffect = new Color(220, 220, 220); 
                rgbStatus.setText("White | Studio");
                thermoStatus.setText("21°C | Warm for Comfort");
                chairStatus.setText("Streamer Pose");
                soundStatus.setText("Studio Sound");
                break;
            default:
                rgbEffect = new Color(255, 100, 100);
                rgbStatus.setText("Idle");
        }

        // Apply border effect to RGB card dynamically
        rgbCard.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(rgbEffect, 4),
                BorderFactory.createEmptyBorder(10, 10, 10, 10)
        ));
    }

    /* ================= HEALTH CHECK DIALOG ================= */
    private void showHealthCheck() {
        log("Health check triggered");
       
        // Create a health check dialog
        JDialog healthDialog = new JDialog(this, "Health & Wellness Check", true);
        healthDialog.setSize(600, 500);
        healthDialog.setLocationRelativeTo(this);
        healthDialog.setLayout(new BorderLayout());
        healthDialog.getContentPane().setBackground(new Color(245, 255, 245));
       
        // Header panel
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(100, 200, 255));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
       
        JLabel headerLabel = new JLabel(" GAMING HEALTH MONITOR");
        headerLabel.setFont(new Font("Segoe UI", Font.BOLD, 22));
        headerLabel.setForeground(Color.WHITE);
        headerPanel.add(headerLabel, BorderLayout.CENTER);
       
        JLabel sessionLabel = new JLabel("Session: 45 min");
        sessionLabel.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        sessionLabel.setForeground(Color.WHITE);
        headerPanel.add(sessionLabel, BorderLayout.EAST);
       
        // Content panel
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(new Color(245, 255, 245));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
       
        // Health tips
        String[] tips = {
            " POSTURE CHECK",
            "• Sit with back straight",
            "• Elbows at 90° angle",
            "• Feet flat on floor",
            "• Screen at eye level\n",
           
            " Eye Care",
            "• Follow 20-20-20 rule",
            "• Every 20 minutes",
            "• Look 20 feet away",
            "• For 20 seconds\n",
           
            " HYDRATION",
            "• Drink water regularly",
            "• Keep water nearby",
            "• Avoid sugary drinks\n",
           
            " MOVEMENT",
            "• Stand up every hour",
            "• Stretch for 5 minutes",
            "• Walk around room\n",
           
            " BREAKS",
            "• 5-10 min break every 60-90 min",
            "• Rest eyes completely",
            "• Hydrate during breaks"
        };
       
        for (String tip : tips) {
            JLabel tipLabel = new JLabel(tip);
            tipLabel.setFont(new Font("Segoe UI", tip.startsWith("•") ? Font.PLAIN : Font.BOLD, 13));
            tipLabel.setForeground(tip.startsWith("•") ? Color.DARK_GRAY : new Color(0, 100, 200));
            tipLabel.setAlignmentX(Component.LEFT_ALIGNMENT);
            tipLabel.setBorder(BorderFactory.createEmptyBorder(3, tip.startsWith("•") ? 20 : 0, 3, 0));
            contentPanel.add(tipLabel);
        }
       
        // Add scroll pane
        JScrollPane scrollPane = new JScrollPane(contentPanel);
        scrollPane.setBorder(null);
       
        // Button panel
        JPanel buttonPanel = new JPanel(new FlowLayout());
        buttonPanel.setBackground(new Color(245, 255, 245));
       
        JButton remindButton = new JButton(" Set Reminder (60 min)");
        remindButton.setBackground(new Color(100, 200, 100));
        remindButton.setForeground(Color.WHITE);
        remindButton.setFont(new Font("Segoe UI", Font.BOLD, 12));
        remindButton.addActionListener(e -> {
            log("Health reminder set for 60 minutes");
            JOptionPane.showMessageDialog(healthDialog,
                "Reminder set!\n\n" +
                "You'll be notified to take a break in 60 minutes.",
                "Reminder Set",
                JOptionPane.INFORMATION_MESSAGE);
        });
       
        JButton closeButton = new JButton("✓ Got It!");
        closeButton.setBackground(new Color(0, 150, 255));
        closeButton.setForeground(Color.WHITE);
        closeButton.setFont(new Font("Segoe UI", Font.BOLD, 12));
        closeButton.addActionListener(e -> healthDialog.dispose());
       
        buttonPanel.add(remindButton);
        buttonPanel.add(Box.createHorizontalStrut(20));
        buttonPanel.add(closeButton);
       
        // Add all components to dialog
        healthDialog.add(headerPanel, BorderLayout.NORTH);
        healthDialog.add(scrollPane, BorderLayout.CENTER);
        healthDialog.add(buttonPanel, BorderLayout.SOUTH);
       
        healthDialog.setVisible(true);
    }

    private void log(String msg) {
        logArea.append(msg + "\n");
        logArea.setCaretPosition(logArea.getDocument().getLength());
    }
}
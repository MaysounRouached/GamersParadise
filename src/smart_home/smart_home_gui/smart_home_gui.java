package smart_home.smart_home_gui;

import smart_home.controller.GamingHubController;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;


public class smart_home_gui extends JFrame {
    private GamingHubController controller;
    private JTextArea logArea;
    private JComboBox<String> gameModeCombo;
    private JLabel statusLabel;
   
    public smart_home_gui(GamingHubController controller) {
        this.controller = controller;
        setupGUI();
    }
   
    private void setupGUI() {
        // Main window setup
        setTitle("Gamer's Paradise Smart Home");
        setSize(900, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
       
        // ========== TOP PANEL - TITLE ==========
        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.setBackground(new Color(40, 40, 50));
       
        JLabel titleLabel = new JLabel(" Gamer's Paradise Smart Home", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));
        titleLabel.setForeground(Color.WHITE);
        titleLabel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        topPanel.add(titleLabel, BorderLayout.CENTER);
       
        add(topPanel, BorderLayout.NORTH);
       
        // ========== CENTER PANEL - CONTROLS ==========
        JPanel centerPanel = new JPanel();
        centerPanel.setLayout(new BoxLayout(centerPanel, BoxLayout.Y_AXIS));
        centerPanel.setBackground(new Color(50, 50, 60));
        centerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
       
        // Game Mode Section
        JPanel modePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        modePanel.setBackground(centerPanel.getBackground());
        modePanel.setAlignmentX(Component.LEFT_ALIGNMENT);
       
        JLabel modeLabel = new JLabel("Select Game Mode:");
        modeLabel.setFont(new Font("Arial", Font.BOLD, 16));
        modeLabel.setForeground(Color.WHITE);
        modePanel.add(modeLabel);
       
        String[] modes = {"FPS", "RPG", "RACING", "STRATEGY", "TOURNAMENT", "STREAMING"};
        gameModeCombo = new JComboBox<>(modes);
        gameModeCombo.setFont(new Font("Arial", Font.PLAIN, 14));
        gameModeCombo.setBackground(new Color(70, 70, 80));
        gameModeCombo.setForeground(Color.WHITE);
        modePanel.add(gameModeCombo);
       
        JButton activateBtn = createStyledButton("🎮 Activate Mode", new Color(0, 150, 255));
        activateBtn.addActionListener(e -> activateGameMode());
        modePanel.add(activateBtn);
       
        centerPanel.add(modePanel);
        centerPanel.add(Box.createVerticalStrut(20));
       
        // Quick Actions Section
        centerPanel.add(createSectionTitle("⚡ Quick Actions"));
       
        JPanel quickActionsPanel = new JPanel(new GridLayout(2, 3, 10, 10));
        quickActionsPanel.setBackground(centerPanel.getBackground());
        quickActionsPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
       
        quickActionsPanel.add(createActionButton("️ Sync with PC", new Color(100, 200, 100), e -> syncWithPC()));
        quickActionsPanel.add(createActionButton(" Tournament", new Color(255, 200, 0), e -> tournamentPreset()));
        quickActionsPanel.add(createActionButton(" Streaming", new Color(200, 100, 255), e -> streamingSetup()));
        quickActionsPanel.add(createActionButton(" Health Check", new Color(255, 100, 100), e -> healthReminder()));
        quickActionsPanel.add(createActionButton("Room Status", new Color(100, 255, 150), e -> displayRoomStatus()));
        quickActionsPanel.add(createActionButton("Energy Info", new Color(255, 255, 100), e -> showEnergyInfo()));
       
        centerPanel.add(quickActionsPanel);
        centerPanel.add(Box.createVerticalStrut(20));
       
        // Game Events Section
        centerPanel.add(createSectionTitle(" Game Events"));
       
        JPanel eventsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        eventsPanel.setBackground(centerPanel.getBackground());
        eventsPanel.setAlignmentX(Component.LEFT_ALIGNMENT);
       
        String[] events = {"VICTORY", "DEFEAT", "KILL", "ACHIEVEMENT", "HEADSHOT"};
        for (String event : events) {
            JButton eventBtn = createStyledButton(event, new Color(150, 100, 255));
            eventBtn.addActionListener(e -> addGameEvent(event));
            eventsPanel.add(eventBtn);
        }
       
        centerPanel.add(eventsPanel);
        centerPanel.add(Box.createVerticalStrut(20));
       
        // ========== LOG AREA ==========
        centerPanel.add(createSectionTitle("System Log"));
       
        logArea = new JTextArea(15, 60);
        logArea.setEditable(false);
        logArea.setBackground(new Color(30, 30, 40));
        logArea.setForeground(Color.WHITE);
        logArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        logArea.setText("=== GAMER'S PARADISE SMART HOME ===\n");
        logArea.append("System initialized successfully.\n");
        logArea.append("Ready for commands.\n\n");
       
        JScrollPane logScroll = new JScrollPane(logArea);
        logScroll.setAlignmentX(Component.LEFT_ALIGNMENT);
        centerPanel.add(logScroll);
       
        // ========== SCROLL PANE FOR CENTER ==========
        JScrollPane centerScroll = new JScrollPane(centerPanel);
        centerScroll.getVerticalScrollBar().setUnitIncrement(16);
        add(centerScroll, BorderLayout.CENTER);
       
        // ========== BOTTOM PANEL - STATUS ==========
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(new Color(40, 40, 50));
        bottomPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
       
        statusLabel = new JLabel("✅ System Ready | Connected to Controller", SwingConstants.LEFT);
        statusLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        statusLabel.setForeground(Color.GREEN);
       
        JLabel versionLabel = new JLabel("v1.0 | Gamer's Paradise", SwingConstants.RIGHT);
        versionLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        versionLabel.setForeground(Color.LIGHT_GRAY);
       
        bottomPanel.add(statusLabel, BorderLayout.WEST);
        bottomPanel.add(versionLabel, BorderLayout.EAST);
       
        add(bottomPanel, BorderLayout.SOUTH);
       
        // ========== MENU BAR ==========
        setupMenuBar();
       
        setVisible(true);
    }
   
    // ========== HELPER METHODS ==========
   
    private JLabel createSectionTitle(String title) {
        JLabel label = new JLabel(title);
        label.setFont(new Font("Arial", Font.BOLD, 18));
        label.setForeground(Color.WHITE);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        label.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        return label;
    }
   
    private JButton createStyledButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setBackground(color);
        button.setForeground(Color.BLACK);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        return button;
    }
   
    private JButton createActionButton(String text, Color color, ActionListener action) {
        JButton button = createStyledButton(text, color);
        button.addActionListener(action);
        return button;
    }
   
    private void setupMenuBar() {
        JMenuBar menuBar = new JMenuBar();
        menuBar.setBackground(new Color(60, 60, 70));
       
        // File Menu
        JMenu fileMenu = new JMenu("File");
        fileMenu.setForeground(Color.WHITE);
       
        JMenuItem exitItem = new JMenuItem("Exit");
        exitItem.addActionListener(e -> System.exit(0));
        fileMenu.add(exitItem);
       
        // View Menu
        JMenu viewMenu = new JMenu("View");
        viewMenu.setForeground(Color.WHITE);
       
        JMenuItem clearLogItem = new JMenuItem("Clear Log");
        clearLogItem.addActionListener(e -> clearLog());
        viewMenu.add(clearLogItem);
       
        JMenuItem refreshItem = new JMenuItem("Refresh");
        refreshItem.addActionListener(e -> refreshDisplay());
        viewMenu.add(refreshItem);
       
        // Help Menu
        JMenu helpMenu = new JMenu("Help");
        helpMenu.setForeground(Color.WHITE);
       
        JMenuItem aboutItem = new JMenuItem("About");
        aboutItem.addActionListener(e -> showAbout());
        helpMenu.add(aboutItem);
       
        JMenuItem helpItem = new JMenuItem("Help Guide");
        helpItem.addActionListener(e -> showHelp());
        helpMenu.add(helpItem);
       
        menuBar.add(fileMenu);
        menuBar.add(viewMenu);
        menuBar.add(helpMenu);
       
        setJMenuBar(menuBar);
    }
   
    // ========== ACTION METHODS ==========
   
    private void activateGameMode() {
        String mode = (String) gameModeCombo.getSelectedItem();
        if (mode != null) {
            logArea.append("\n[ACTION] Activating " + mode + " Mode...\n");
            if (controller != null) {
                controller.activateGameMode(mode);
                logArea.append("[SUCCESS] " + mode + " mode activated!\n");
                statusLabel.setText("Active: " + mode + " Mode | Gaming in progress");
            } else {
                logArea.append("[DEMO] Mode activation simulated\n");
            }
            scrollToBottom();
        }
    }
   
    private void syncWithPC() {
        logArea.append("\n[ACTION] Syncing with PC...\n");
        if (controller != null) {
            controller.syncWithPC();
            logArea.append("[SUCCESS] PC synchronization complete!\n");
        } else {
            logArea.append("[DEMO] PC sync simulated\n");
        }
        scrollToBottom();
    }
   
    private void tournamentPreset() {
        logArea.append("\n[ACTION] Activating Tournament Preset...\n");
        if (controller != null) {
            controller.tournamentPreset();
            logArea.append("[SUCCESS] Tournament mode activated!\n");
            statusLabel.setText("🏆 Tournament Mode Active | Competition Ready");
        } else {
            logArea.append("[DEMO] Tournament preset simulated\n");
        }
        scrollToBottom();
    }
   
    private void streamingSetup() {
        logArea.append("\n[ACTION] Setting up Streaming...\n");
        if (controller != null) {
            controller.streamingSetup();
            logArea.append("[SUCCESS] Streaming setup complete!\n");
            statusLabel.setText(" Streaming Mode | Go Live!");
        } else {
            logArea.append("[DEMO] Streaming setup simulated\n");
        }
        scrollToBottom();
    }
   
    private void healthReminder() {
        logArea.append("\n[ACTION] Running Health Check...\n");
        if (controller != null) {
            controller.healthReminder();
            logArea.append("[SUCCESS] Health reminders activated!\n");
        } else {
            logArea.append("[DEMO] Health check simulated\n");
            logArea.append(" Reminder: Take breaks every 60 minutes!\n");
            logArea.append(" Stay hydrated during long sessions!\n");
        }
        scrollToBottom();
    }
   
    private void displayRoomStatus() {
        logArea.append("\n[ACTION] Displaying Room Status...\n");
        if (controller != null) {
            controller.displayRoomStatus();
            logArea.append("[SUCCESS] Room status displayed!\n");
        } else {
            logArea.append("[DEMO] Room status simulated\n");
            logArea.append(" Status: All systems operational\n");
            logArea.append(" Power: Devices active\n");
            logArea.append("️ Temperature: Optimal\n");
        }
        scrollToBottom();
    }
   
    private void addGameEvent(String event) {
        logArea.append("\n[GAME] Event: " + event + "\n");
        if (controller != null) {
            controller.addGameEvent(event);
            logArea.append("[SYNC] Devices responding to " + event + "\n");
        } else {
            logArea.append("[DEMO] Game event simulated: " + event + "\n");
        }
        scrollToBottom();
    }
   
    private void showEnergyInfo() {
        logArea.append("\n[ACTION] Displaying Energy Information...\n");
        logArea.append(" Current Power Usage: 280W\n");
        logArea.append(" Estimated Cost: $0.34/hour\n");
        logArea.append(" Energy Efficiency: Good\n");
        logArea.append("Carbon Footprint: 140g CO₂/hour\n");
        scrollToBottom();
       
        // Show dialog with more info
        JOptionPane.showMessageDialog(this,
            "Energy Dashboard\n\n" +
            "Total Power: 280W\n" +
            "Hourly Cost: $0.34\n" +
            "Daily Usage: 2.8 kWh\n" +
            "Monthly Estimate: $25.00\n\n" +
            "Tips: Use gaming modes to optimize energy!",
            "Energy Information", JOptionPane.INFORMATION_MESSAGE);
    }
   
    private void clearLog() {
        logArea.setText("=== LOG CLEARED ===\n");
        logArea.append("System ready for new commands.\n\n");
        scrollToBottom();
    }
   
    private void refreshDisplay() {
        logArea.append("\n[SYSTEM] Display refreshed\n");
        scrollToBottom();
    }
   
    private void showAbout() {
        String aboutText = " Gamer's Paradise Smart Home\n" +
                          "Version: 1.0.0\n\n" +
                          "Developed for OOP Project\n" +
                          "Smart home system optimized for gamers\n\n" +
                          "Features:\n" +
                          "• Game mode automation\n" +
                          "• Health monitoring\n" +
                          "• Energy tracking\n" +
                          "• Device synchronization\n\n" +
                          " 2024 Gamer's Paradise Team";
       
        JOptionPane.showMessageDialog(this, aboutText, "About", JOptionPane.INFORMATION_MESSAGE);
    }
   
    private void showHelp() {
        String helpText = " Gamer's Paradise Help Guide\n\n" +
                         "1. Select a Game Mode from dropdown\n" +
                         "2. Click 'Activate Mode' to apply settings\n" +
                         "3. Use Quick Actions for common tasks\n" +
                         "4. Simulate game events with event buttons\n\n" +
                         "Game Modes:\n" +
                         "• FPS: Competitive shooter settings\n" +
                         "• RPG: Immersive role-playing settings\n" +
                         "• RACING: Dynamic racing settings\n" +
                         "• TOURNAMENT: Competition optimization\n" +
                         "• STREAMING: Live stream setup\n\n" +
                         "All actions are logged in the System Log.";
       
        JOptionPane.showMessageDialog(this, helpText, "Help Guide", JOptionPane.INFORMATION_MESSAGE);
    }
   
    private void scrollToBottom() {
        logArea.setCaretPosition(logArea.getDocument().getLength());
    }
   
    // Main method for standalone testing (optional)
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                // For testing without real controller
                new smart_home_gui(null);
            } catch (Exception e) {
                e.printStackTrace();
                JOptionPane.showMessageDialog(null,
                    "Error: " + e.getMessage(),
                    "GUI Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
package gui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class MobileAppSimulatorGUI extends JFrame {
    private JTextArea statusArea;
    private JComboBox<String> roomCombo;
    private JComboBox<String> deviceCombo;
    private JComboBox<String> actionCombo;
   
    public MobileAppSimulatorGUI() {
        setupMobileApp();
    }
   
    private void setupMobileApp() {
        setTitle(" Mobile Companion App - Gamer's Paradise");
        setSize(400, 700);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());
       
        // Simulate mobile app look
        getContentPane().setBackground(new Color(20, 20, 30));
       
        // Top bar (like mobile status bar)
        JPanel topBar = new JPanel(new BorderLayout());
        topBar.setBackground(Color.BLACK);
        topBar.setPreferredSize(new Dimension(400, 50));
       
        JLabel timeLabel = new JLabel("21:30", SwingConstants.CENTER);
        timeLabel.setFont(new Font("Arial", Font.BOLD, 18));
        timeLabel.setForeground(Color.WHITE);
        topBar.add(timeLabel, BorderLayout.CENTER);
       
        JLabel batteryLabel = new JLabel("85%", SwingConstants.RIGHT);
        batteryLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        batteryLabel.setForeground(Color.WHITE);
        batteryLabel.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 20));
        topBar.add(batteryLabel, BorderLayout.EAST);
       
        add(topBar, BorderLayout.NORTH);
       
        // Header
        JPanel headerPanel = new JPanel(new BorderLayout());
        headerPanel.setBackground(new Color(40, 40, 50));
        headerPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
       
        JLabel appTitle = new JLabel("Gamer's Paradise", SwingConstants.CENTER);
        appTitle.setFont(new Font("Arial", Font.BOLD, 28));
        appTitle.setForeground(new Color(0, 200, 255));
        headerPanel.add(appTitle, BorderLayout.CENTER);
       
        JLabel subTitle = new JLabel("Mobile Companion App", SwingConstants.CENTER);
        subTitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subTitle.setForeground(Color.LIGHT_GRAY);
        headerPanel.add(subTitle, BorderLayout.SOUTH);
       
        add(headerPanel, BorderLayout.NORTH);
       
        // Main content (scrollable)
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(new Color(30, 30, 40));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
       
        // Quick Actions
        contentPanel.add(createSectionTitle(" Quick Actions"));
        contentPanel.add(createQuickActionButton(" FPS Mode", new Color(255, 100, 100)));
        contentPanel.add(Box.createVerticalStrut(10));
        contentPanel.add(createQuickActionButton(" Tournament", new Color(255, 200, 0)));
        contentPanel.add(Box.createVerticalStrut(10));
        contentPanel.add(createQuickActionButton(" Sleep Mode", new Color(100, 200, 255)));
        contentPanel.add(Box.createVerticalStrut(10));
        contentPanel.add(createQuickActionButton(" All Off", new Color(100, 100, 100)));
       
        contentPanel.add(Box.createVerticalStrut(30));
       
        // Device Control
        contentPanel.add(createSectionTitle("Device Control"));
       
        // Room selection
        JPanel roomPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        roomPanel.setBackground(contentPanel.getBackground());
        roomPanel.add(new JLabel("Room:"));
        String[] rooms = {"Battle Station", "Living Room", "Bedroom", "All Rooms"};
        roomCombo = new JComboBox<>(rooms);
        roomCombo.setBackground(new Color(50, 50, 60));
        roomCombo.setForeground(Color.WHITE);
        roomPanel.add(roomCombo);
        contentPanel.add(roomPanel);
       
        // Device selection
        JPanel devicePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        devicePanel.setBackground(contentPanel.getBackground());
        devicePanel.add(new JLabel("Device:"));
        String[] devices = {"All Lights", "RGB Light", "Thermostat", "Gaming Chair", "Sound System"};
        deviceCombo = new JComboBox<>(devices);
        deviceCombo.setBackground(new Color(50, 50, 60));
        deviceCombo.setForeground(Color.WHITE);
        devicePanel.add(deviceCombo);
        contentPanel.add(devicePanel);
       
        // Action selection
        JPanel actionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        actionPanel.setBackground(contentPanel.getBackground());
        actionPanel.add(new JLabel("Action:"));
        String[] actions = {"Turn On", "Turn Off", "Toggle", "Set Mode", "Custom"};
        actionCombo = new JComboBox<>(actions);
        actionCombo.setBackground(new Color(50, 50, 60));
        actionCombo.setForeground(Color.WHITE);
        actionPanel.add(actionCombo);
        contentPanel.add(actionPanel);
       
        // Execute button
        JButton executeBtn = createMobileButton(" Execute Command", new Color(0, 200, 100));
        executeBtn.addActionListener(e -> executeCommand());
        contentPanel.add(Box.createVerticalStrut(10));
        contentPanel.add(executeBtn);
       
        contentPanel.add(Box.createVerticalStrut(30));
       
        // Status display
        contentPanel.add(createSectionTitle(" System Status"));
       
        statusArea = new JTextArea(8, 30);
        statusArea.setEditable(false);
        statusArea.setBackground(new Color(20, 20, 30));
        statusArea.setForeground(Color.GREEN);
        statusArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        statusArea.setText("System: Connected \nDevices: 3 Active\nPower: 280W\nMode: Casual\n\nLast Command: None");
        statusArea.setBorder(BorderFactory.createLineBorder(new Color(50, 50, 60), 2));
       
        JScrollPane statusScroll = new JScrollPane(statusArea);
        contentPanel.add(statusScroll);
       
        contentPanel.add(Box.createVerticalStrut(20));
       
        // Bottom buttons
        JPanel bottomPanel = new JPanel(new GridLayout(1, 3, 10, 0));
        bottomPanel.setBackground(contentPanel.getBackground());
       
        bottomPanel.add(createMobileButton(" Home", new Color(50, 150, 255)));
        bottomPanel.add(createMobileButton(" Energy", new Color(255, 200, 50)));
        bottomPanel.add(createMobileButton(" Profile", new Color(150, 100, 255)));
       
        contentPanel.add(bottomPanel);
       
        JScrollPane scrollPane = new JScrollPane(contentPanel);
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        add(scrollPane, BorderLayout.CENTER);
       
        // Bottom navigation (like mobile)
        JPanel navPanel = new JPanel(new GridLayout(1, 4, 0, 0));
        navPanel.setBackground(new Color(40, 40, 50));
        navPanel.setPreferredSize(new Dimension(400, 60));
       
        navPanel.add(createNavButton("", "Home", true));
        navPanel.add(createNavButton("", "Gaming", false));
        navPanel.add(createNavButton("", "Energy", false));
        navPanel.add(createNavButton("", "Settings", false));
       
        add(navPanel, BorderLayout.SOUTH);
       
        setVisible(true);
    }
   
    private JLabel createSectionTitle(String title) {
        JLabel label = new JLabel(title);
        label.setFont(new Font("Arial", Font.BOLD, 18));
        label.setForeground(Color.WHITE);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        label.setBorder(BorderFactory.createEmptyBorder(0, 0, 10, 0));
        return label;
    }
   
    private JButton createQuickActionButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 16));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
        button.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
       
        button.addActionListener(e -> {
            statusArea.append("\n\nAction: " + text + " Executed ");
            statusArea.setCaretPosition(statusArea.getDocument().getLength());
        });
       
        return button;
    }
   
    private JButton createMobileButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("Arial", Font.BOLD, 14));
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        button.setAlignmentX(Component.LEFT_ALIGNMENT);
       
        return button;
    }
   
    private JButton createNavButton(String icon, String label, boolean active) {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(40, 40, 50));
        panel.setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 0));
       
        JLabel iconLabel = new JLabel(icon, SwingConstants.CENTER);
        iconLabel.setFont(new Font("Arial", Font.PLAIN, 20));
        iconLabel.setForeground(active ? new Color(0, 200, 255) : Color.GRAY);
       
        JLabel textLabel = new JLabel(label, SwingConstants.CENTER);
        textLabel.setFont(new Font("Arial", Font.PLAIN, 10));
        textLabel.setForeground(active ? new Color(0, 200, 255) : Color.GRAY);
       
        panel.add(iconLabel);
        panel.add(textLabel);
       
        JButton button = new JButton();
        button.setLayout(new BorderLayout());
        button.add(panel, BorderLayout.CENTER);
        button.setBackground(new Color(40, 40, 50));
        button.setBorder(BorderFactory.createEmptyBorder());
        button.setFocusPainted(false);
       
        button.addActionListener(e -> {
            // In a real app, this would switch views
            statusArea.setText("Navigating to: " + label + "\n\nFeature simulated in demo");
        });
       
        return button;
    }
   
    private void executeCommand() {
        String room = (String) roomCombo.getSelectedItem();
        String device = (String) deviceCombo.getSelectedItem();
        String action = (String) actionCombo.getSelectedItem();
       
        String command = String.format("Command: %s %s in %s", action, device, room);
        statusArea.append("\n\n" + command + " - Sent ✓");
        statusArea.setCaretPosition(statusArea.getDocument().getLength());
       
        // Simulate response
        Timer timer = new Timer(1000, e -> {
            statusArea.append("\nResponse: Command executed successfully!");
            statusArea.setCaretPosition(statusArea.getDocument().getLength());
        });
        timer.setRepeats(false);
        timer.start();
    }
}

package gui;

import smart_home.devices.SmartDevice;

import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Calendar;

public class EnergyDashboardGUI extends JFrame {

    private JTextArea energyLog;
    private JLabel totalPowerLabel;
    private JLabel costLabel;
    private JLabel carbonLabel;
    private Timer refreshTimer;

    private ArrayList<SmartDevice> devices;

    public EnergyDashboardGUI(ArrayList<SmartDevice> devices) {
        this.devices = devices;
        setupDashboard();
    }

    private void setupDashboard() {
        setTitle(" Energy Dashboard - Gamer's Paradise");
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout());

        JLabel title = new JLabel(" ENERGY DASHBOARD", SwingConstants.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        add(title, BorderLayout.NORTH);

        JPanel metricsPanel = new JPanel(new GridLayout(1, 3, 15, 15));
        metricsPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        totalPowerLabel = createMetric(metricsPanel, "Total Power", "0 W");
        costLabel = createMetric(metricsPanel, "Estimated Cost", "$0.00");
        carbonLabel = createMetric(metricsPanel, "CO₂ Footprint", "0 g");

        add(metricsPanel, BorderLayout.CENTER);

        energyLog = new JTextArea();
        energyLog.setEditable(false);
        energyLog.setFont(new Font("Monospaced", Font.PLAIN, 12));
        energyLog.setText("=== ENERGY LOG ===\n");

        JScrollPane scroll = new JScrollPane(energyLog);
        scroll.setBorder(BorderFactory.createTitledBorder("Live Consumption Log"));
        add(scroll, BorderLayout.SOUTH);

        refreshTimer = new Timer(4000, e -> updateDashboard());
        refreshTimer.start();

        updateDashboard();
        setVisible(true);
    }

    private JLabel createMetric(JPanel panel, String title, String value) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBorder(BorderFactory.createTitledBorder(title));

        JLabel label = new JLabel(value, SwingConstants.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 22));

        card.add(label, BorderLayout.CENTER);
        panel.add(card);

        return label;
    }

    private void updateDashboard() {
        double totalPower = 0;
        int activeDevices = 0;

        for (SmartDevice device : devices) {
            if (device.isPoweredOn()) {
                activeDevices++;
                double devicePower = estimatePower(device);
                totalPower += devicePower;

                energyLog.append(
                        device.getDeviceName() + " → " +
                        String.format("%.1f W\n", devicePower)
                );
            }
        }

        totalPowerLabel.setText(String.format("%.1f W", totalPower));
        costLabel.setText(String.format("$%.3f", (totalPower / 1000) * 0.12));
        carbonLabel.setText(String.format("%.1f g", totalPower * 0.5));

        String time = String.format(
                "%tH:%tM:%tS",
                Calendar.getInstance(),
                Calendar.getInstance(),
                Calendar.getInstance()
        );

        energyLog.append(
                "[" + time + "] Total: " +
                String.format("%.1f W | Active devices: %d\n\n",
                        totalPower, activeDevices)
        );

        energyLog.setCaretPosition(energyLog.getDocument().getLength());
    }

    private double estimatePower(SmartDevice device) {
        String name = device.getDeviceName().toLowerCase();

        if (name.contains("light")) return 30 + Math.random() * 40;
        if (name.contains("thermostat")) return 120 + Math.random() * 80;
        if (name.contains("chair")) return 50 + Math.random() * 30;
        if (name.contains("pc")) return 90 + Math.random() * 60;

        return 25 + Math.random() * 25;
    }
}

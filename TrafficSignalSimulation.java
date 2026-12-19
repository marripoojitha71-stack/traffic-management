/*
import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;

public class TrafficSignalSimulation extends JFrame {

    private String activeDirection = "NORTH / SOUTH";
    private String phase = "GREEN";
    private int remaining = 10;
    private boolean running = true;
    private boolean emergencyActive = false;

    private JLabel signalLabel, timerLabel;
    private JLabel totalLabel, movingLabel, stoppedLabel;
    private JLabel densityLabel, directionLabel, emergencyLabel;
    private JTextArea activityLog;

    private RoadPanel road;
    private Timer signalTimer, animationTimer, spawnTimer;

    public TrafficSignalSimulation() {
        setTitle("Smart Traffic Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1250, 820);
        setMinimumSize(new Dimension(950, 650));
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        createHeader();
        createMainContent();
        createFooter();
        createTimers();

        updateLabels();
        logEvent("Smart Traffic Management System initialized.");
        logEvent("North / South signal is GREEN.");

        startSimulation();
    }

    private void createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(15, 23, 42));
        header.setBorder(new EmptyBorder(18, 24, 18, 24));

        JPanel left = new JPanel(new GridLayout(2, 1, 0, 5));
        left.setOpaque(false);

        JLabel title = new JLabel("SMART TRAFFIC MANAGEMENT");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 24));

        JLabel subtitle = new JLabel(
                "Four-Way Intersection | Live Traffic Simulation");
        subtitle.setForeground(new Color(203, 213, 225));
        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));

        left.add(title);
        left.add(subtitle);

        JPanel right = new JPanel(new GridLayout(2, 1, 0, 5));
        right.setOpaque(false);

        signalLabel = new JLabel("", SwingConstants.RIGHT);
        signalLabel.setFont(new Font("Arial", Font.BOLD, 15));

        timerLabel = new JLabel("", SwingConstants.RIGHT);
        timerLabel.setForeground(Color.WHITE);
        timerLabel.setFont(new Font("Arial", Font.BOLD, 21));

        right.add(signalLabel);
        right.add(timerLabel);

        header.add(left, BorderLayout.WEST);
        header.add(right, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);
    }

    private void createMainContent() {
        JPanel main = new JPanel(new BorderLayout(12, 12));
        main.setBackground(new Color(241, 245, 249));
        main.setBorder(new EmptyBorder(12, 12, 12, 12));

        road = new RoadPanel();

        JPanel roadContainer = new JPanel(new BorderLayout());
        roadContainer.setBackground(Color.WHITE);
        roadContainer.setBorder(BorderFactory.createTitledBorder(
                "LIVE INTERSECTION"));

        roadContainer.add(road, BorderLayout.CENTER);

        JPanel dashboard = createDashboard();

        main.add(roadContainer, BorderLayout.CENTER);
        main.add(dashboard, BorderLayout.EAST);

        add(main, BorderLayout.CENTER);
    }

    private JPanel createDashboard() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(241, 245, 249));
        panel.setPreferredSize(new Dimension(305, 500));

        JLabel heading = new JLabel("TRAFFIC OVERVIEW");
        heading.setFont(new Font("Arial", Font.BOLD, 17));
        heading.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(heading);
        panel.add(Box.createVerticalStrut(10));

        totalLabel = new JLabel("Total vehicles: 0");
        movingLabel = new JLabel("Moving vehicles: 0");
        stoppedLabel = new JLabel("Stopped vehicles: 0");
        densityLabel = new JLabel("Density: LOW");
        directionLabel = new JLabel("Green road: NORTH / SOUTH");
        emergencyLabel = new JLabel("Emergency: Inactive");

        panel.add(statCard("TOTAL VEHICLES", totalLabel,
                new Color(37, 99, 235)));
        panel.add(Box.createVerticalStrut(7));

        panel.add(statCard("MOVING VEHICLES", movingLabel,
                new Color(5, 150, 105)));
        panel.add(Box.createVerticalStrut(7));

        panel.add(statCard("STOPPED VEHICLES", stoppedLabel,
                new Color(220, 38, 38)));
        panel.add(Box.createVerticalStrut(7));

        panel.add(statCard("TRAFFIC DENSITY", densityLabel,
                new Color(124, 58, 237)));
        panel.add(Box.createVerticalStrut(7));

        panel.add(statCard("ACTIVE SIGNAL", directionLabel,
                new Color(8, 145, 178)));
        panel.add(Box.createVerticalStrut(7));

        panel.add(statCard("EMERGENCY STATUS", emergencyLabel,
                new Color(217, 119, 6)));
        panel.add(Box.createVerticalStrut(12));

        JLabel logHeading = new JLabel("LIVE ACTIVITY");
        logHeading.setFont(new Font("Arial", Font.BOLD, 14));
        logHeading.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(logHeading);
        panel.add(Box.createVerticalStrut(5));

        activityLog = new JTextArea(8, 24);
        activityLog.setEditable(false);
        activityLog.setLineWrap(true);
        activityLog.setWrapStyleWord(true);
        activityLog.setFont(new Font("Monospaced", Font.PLAIN, 11));
        activityLog.setBackground(new Color(15, 23, 42));
        activityLog.setForeground(new Color(187, 247, 208));
        activityLog.setMargin(new Insets(8, 8, 8, 8));

        JScrollPane scroll = new JScrollPane(activityLog);
        scroll.setPreferredSize(new Dimension(290, 150));
        scroll.setMaximumSize(new Dimension(310, 200));
        scroll.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(scroll);

        return panel;
    }

    private JPanel statCard(String title, JLabel value, Color accent) {
        JPanel card = new JPanel(new GridLayout(2, 1, 0, 3));
        card.setBackground(Color.WHITE);
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 4, 0, 0, accent),
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(226, 232, 240)),
                        new EmptyBorder(7, 9, 7, 7))));

        JLabel name = new JLabel(title);
        name.setForeground(new Color(100, 116, 139));
        name.setFont(new Font("Arial", Font.BOLD, 10));

        value.setFont(new Font("Arial", Font.BOLD, 13));
        value.setForeground(new Color(30, 41, 59));

        card.add(name);
        card.add(value);
        card.setPreferredSize(new Dimension(290, 57));
        card.setMaximumSize(new Dimension(310, 57));
        card.setAlignmentX(Component.LEFT_ALIGNMENT);

        return card;
    }

    private void createFooter() {
        JPanel footer = new JPanel(new FlowLayout(
                FlowLayout.CENTER, 12, 10));
        footer.setBackground(new Color(226, 232, 240));

        JButton start = makeButton("START / RESUME",
                new Color(37, 99, 235));
        JButton pause = makeButton("PAUSE",
                new Color(71, 85, 105));
        JButton ambulance = makeButton("SEND AMBULANCE",
                new Color(220, 38, 38));
        JButton reset = makeButton("RESET",
                new Color(5, 150, 105));

        start.addActionListener(e -> startSimulation());
        pause.addActionListener(e -> pauseSimulation());
        ambulance.addActionListener(e -> sendAmbulance());
        reset.addActionListener(e -> resetSimulation());

        footer.add(start);
        footer.add(pause);
        footer.add(ambulance);
        footer.add(reset);

        add(footer, BorderLayout.SOUTH);
    }

    private JButton makeButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 12));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(10, 14, 10, 14));
        return button;
    }

    private void createTimers() {
        signalTimer = new Timer(1000, e -> updateSignal());

        animationTimer = new Timer(25, e -> {
            if (running) {
                road.animateVehicles();
                road.repaint();
                updateDashboard();
            }
        });

        spawnTimer = new Timer(1500, e -> {
            if (running) {
                road.spawnVehicle();
            }
        });
    }

    private void startSimulation() {
        running = true;

        if (!signalTimer.isRunning()) signalTimer.start();
        if (!animationTimer.isRunning()) animationTimer.start();
        if (!spawnTimer.isRunning()) spawnTimer.start();

        road.repaint();
        updateDashboard();
    }

    private void pauseSimulation() {
        running = false;
        logEvent("Simulation paused.");
        road.repaint();
        updateDashboard();
    }

    private void resetSimulation() {
        pauseSimulation();

        emergencyActive = false;
        activeDirection = "NORTH / SOUTH";
        phase = "GREEN";
        remaining = 10;

        road.vehicles.clear();
        road.initialized = false;
        road.initializeVehicles();

        updateLabels();
        logEvent("Simulation reset.");
        startSimulation();
    }

    private void updateSignal() {
        if (!running) return;

        if (emergencyActive) {
            boolean ambulanceExists = false;

            for (Vehicle v : road.vehicles) {
                if (v.ambulance) {
                    ambulanceExists = true;
                    break;
                }
            }

            if (ambulanceExists) {
                activeDirection = "EAST / WEST";
                phase = "GREEN";
                remaining = 10;
            } else {
                emergencyActive = false;
                activeDirection = "NORTH / SOUTH";
                phase = "GREEN";
                remaining = 10;
                logEvent("Ambulance cleared. Normal signals resumed.");
            }

            updateLabels();
            updateDashboard();
            road.repaint();
            return;
        }

        remaining--;

        if (remaining <= 0) {
            if (phase.equals("GREEN")) {
                phase = "YELLOW";
                remaining = 3;
                logEvent(activeDirection + " changed to YELLOW.");
            } else {
                activeDirection = activeDirection.equals("NORTH / SOUTH")
                        ? "EAST / WEST"
                        : "NORTH / SOUTH";

                phase = "GREEN";
                remaining = 10;

                logEvent(activeDirection + " changed to GREEN.");
            }
        }

        updateLabels();
        updateDashboard();
        road.repaint();
    }

    private void updateLabels() {
        signalLabel.setText(activeDirection + " | " + phase);
        timerLabel.setText(remaining + " seconds");

        if (phase.equals("GREEN")) {
            signalLabel.setForeground(new Color(74, 222, 128));
        } else if (phase.equals("YELLOW")) {
            signalLabel.setForeground(new Color(250, 204, 21));
        } else {
            signalLabel.setForeground(new Color(248, 113, 113));
        }
    }

    private void updateDashboard() {
        if (road == null || totalLabel == null) return;

        int total = road.vehicles.size();
        int moving = 0;
        int stopped = 0;

        for (Vehicle v : road.vehicles) {
            if (v.stopped) stopped++;
            else moving++;
        }

        totalLabel.setText("Total vehicles: " + total);
        movingLabel.setText("Moving vehicles: " + moving);
        stoppedLabel.setText("Stopped vehicles: " + stopped);

        String density = total < 5 ? "LOW"
                : total < 10 ? "MEDIUM" : "HIGH";

        densityLabel.setText("Density: " + density);
        directionLabel.setText("Green road: " + activeDirection);
        emergencyLabel.setText(emergencyActive
                ? "Emergency: ACTIVE" : "Emergency: Inactive");
    }

    private void logEvent(String message) {
        if (activityLog == null) return;

        activityLog.append(message + "\n");
        activityLog.setCaretPosition(
                activityLog.getDocument().getLength());
    }

    private void sendAmbulance() {
        if (emergencyActive) {
            logEvent("An ambulance is already active.");
            return;
        }

        emergencyActive = true;
        activeDirection = "EAST / WEST";
        phase = "GREEN";
        remaining = 10;

        road.vehicles.removeIf(v -> v.ambulance);
        road.addAmbulance();

        logEvent("Ambulance dispatched. East / West has priority.");

        updateLabels();
        updateDashboard();
        startSimulation();
        road.repaint();
    }

    private enum Direction {
        EAST, WEST, NORTH, SOUTH
    }

    private static class Vehicle {
        static int nextId = 1;

        int id;
        double x, y;
        Direction direction;
        boolean ambulance;
        boolean stopped;

        Vehicle(double x, double y, Direction direction,
                boolean ambulance) {
            this.id = nextId++;
            this.x = x;
            this.y = y;
            this.direction = direction;
            this.ambulance = ambulance;
        }
    }

    private class RoadPanel extends JPanel {
        ArrayList<Vehicle> vehicles = new ArrayList<>();
        Random random = new Random();
        boolean initialized = false;

        final int roadWidth = 190;
        final int roadHeight = 190;
        final double speed = 2.0;
        final double vehicleLength = 17;
        final double followingDistance = 45;

        RoadPanel() {
            setBackground(new Color(210, 224, 205));
        }

        int cx() {
            return getWidth() / 2;
        }

        int cy() {
            return getHeight() / 2;
        }

        int leftLine() {
            return cx() - roadWidth / 2;
        }

        int rightLine() {
            return cx() + roadWidth / 2;
        }

        int topLine() {
            return cy() - roadHeight / 2;
        }

        int bottomLine() {
            return cy() + roadHeight / 2;
        }

        void initializeVehicles() {
            if (getWidth() < 250 || getHeight() < 250) return;

            vehicles.clear();

            vehicles.add(new Vehicle(-35, cy() + 28,
                    Direction.EAST, false));

            vehicles.add(new Vehicle(getWidth() + 35, cy() - 28,
                    Direction.WEST, false));

            vehicles.add(new Vehicle(cx() - 28, -35,
                    Direction.SOUTH, false));

            vehicles.add(new Vehicle(cx() + 28,
                    getHeight() + 35, Direction.NORTH, false));

            initialized = true;
        }

        void spawnVehicle() {
            if (getWidth() < 250 || getHeight() < 250) return;

            if (!initialized) {
                initializeVehicles();
                return;
            }

            Direction direction = Direction.values()[
                    random.nextInt(Direction.values().length)];

            if (!canSpawn(direction)) return;

            switch (direction) {
                case EAST:
                    vehicles.add(new Vehicle(-35, cy() + 28,
                            Direction.EAST, false));
                    break;

                case WEST:
                    vehicles.add(new Vehicle(getWidth() + 35,
                            cy() - 28, Direction.WEST, false));
                    break;

                case SOUTH:
                    vehicles.add(new Vehicle(cx() - 28, -35,
                            Direction.SOUTH, false));
                    break;

                case NORTH:
                    vehicles.add(new Vehicle(cx() + 28,
                            getHeight() + 35, Direction.NORTH, false));
                    break;
            }
        }

        boolean canSpawn(Direction direction) {
            for (Vehicle v : vehicles) {
                if (v.direction != direction) continue;

                switch (direction) {
                    case EAST:
                        if (v.x < 60) return false;
                        break;
                    case WEST:
                        if (v.x > getWidth() - 60) return false;
                        break;
                    case SOUTH:
                        if (v.y < 60) return false;
                        break;
                    case NORTH:
                        if (v.y > getHeight() - 60) return false;
                        break;
                }
            }
            return true;
        }

        void addAmbulance() {
            vehicles.add(new Vehicle(-35, cy() + 28,
                    Direction.EAST, true));
        }

        boolean greenFor(Vehicle v) {
            boolean horizontal =
                    v.direction == Direction.EAST
                    || v.direction == Direction.WEST;

            if (horizontal) {
                return activeDirection.equals("EAST / WEST")
                        && phase.equals("GREEN");
            }

            return activeDirection.equals("NORTH / SOUTH")
                    && phase.equals("GREEN");
        }

        // Has the vehicle's CENTER crossed its own stop line?
        boolean hasEnteredIntersection(Vehicle v) {
            switch (v.direction) {
                case EAST:
                    return v.x >= leftLine();
                case WEST:
                    return v.x <= rightLine();
                case SOUTH:
                    return v.y >= topLine();
                case NORTH:
                    return v.y <= bottomLine();
                default:
                    return false;
            }
        }

        // Stop before the stop line, not after entering the junction.
        boolean atStopLine(Vehicle v) {
            switch (v.direction) {
                case EAST:
                    return v.x + vehicleLength >= leftLine()
                            && v.x < leftLine();
                case WEST:
                    return v.x - vehicleLength <= rightLine()
                            && v.x > rightLine();
                case SOUTH:
                    return v.y + vehicleLength >= topLine()
                            && v.y < topLine();
                case NORTH:
                    return v.y - vehicleLength <= bottomLine()
                            && v.y > bottomLine();
                default:
                    return false;
            }
        }

        boolean vehicleAhead(Vehicle v) {
            for (Vehicle other : vehicles) {
                if (other == v || other.direction != v.direction) {
                    continue;
                }

                double distance;

                switch (v.direction) {
                    case EAST:
                        distance = other.x - v.x;
                        break;
                    case WEST:
                        distance = v.x - other.x;
                        break;
                    case SOUTH:
                        distance = other.y - v.y;
                        break;
                    case NORTH:
                        distance = v.y - other.y;
                        break;
                    default:
                        continue;
                }

                if (distance > 0 && distance < followingDistance) {
                    return true;
                }
            }

            return false;
        }

        void animateVehicles() {
            if (!initialized) {
                initializeVehicles();
                return;
            }

            for (Vehicle v : vehicles) {
                v.stopped = false;

                // Ambulance uses the eastbound lane.
                if (v.ambulance) {
                    if (vehicleAhead(v)) {
                        v.stopped = true;
                    } else {
                        v.x += speed * 1.5;
                    }
                    continue;
                }

                // Red and yellow both prohibit entry.
                // A vehicle already inside may clear the intersection.
                if (!greenFor(v)
                        && atStopLine(v)
                        && !hasEnteredIntersection(v)) {
                    v.stopped = true;
                    continue;
                }

                // Keep a safe distance from the vehicle ahead.
                if (vehicleAhead(v)) {
                    v.stopped = true;
                    continue;
                }

                switch (v.direction) {
                    case EAST:
                        v.x += speed;
                        break;
                    case WEST:
                        v.x -= speed;
                        break;
                    case NORTH:
                        v.y -= speed;
                        break;
                    case SOUTH:
                        v.y += speed;
                        break;
                }
            }

            Iterator<Vehicle> it = vehicles.iterator();

            while (it.hasNext()) {
                Vehicle v = it.next();

                if (v.x > getWidth() + 50
                        || v.x < -50
                        || v.y > getHeight() + 50
                        || v.y < -50) {
                    it.remove();
                }
            }
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth();
            int h = getHeight();

            // Grass background
            g2.setColor(new Color(210, 224, 205));
            g2.fillRect(0, 0, w, h);

            // Roads
            g2.setColor(new Color(55, 65, 81));
            g2.fillRect(0, cy() - roadHeight / 2,
                    w, roadHeight);
            g2.fillRect(cx() - roadWidth / 2,
                    0, roadWidth, h);

            // Dashed road markings
            g2.setColor(Color.WHITE);
            g2.setStroke(new BasicStroke(2,
                    BasicStroke.CAP_BUTT,
                    BasicStroke.JOIN_ROUND,
                    0, new float[]{12, 12}, 0));

            g2.drawLine(0, cy(), leftLine(), cy());
            g2.drawLine(rightLine(), cy(), w, cy());
            g2.drawLine(cx(), 0, cx(), topLine());
            g2.drawLine(cx(), bottomLine(), cx(), h);

            // Stop lines
            g2.setStroke(new BasicStroke(4));
            g2.drawLine(leftLine(), cy() - roadHeight / 2,
                    leftLine(), cy() + roadHeight / 2);
            g2.drawLine(rightLine(), cy() - roadHeight / 2,
                    rightLine(), cy() + roadHeight / 2);
            g2.drawLine(cx() - roadWidth / 2, topLine(),
                    cx() + roadWidth / 2, topLine());
            g2.drawLine(cx() - roadWidth / 2, bottomLine(),
                    cx() + roadWidth / 2, bottomLine());

            // Signal heads
            drawSignal(g2, leftLine() - 34, cy() - 85,
                    activeDirection.equals("EAST / WEST"));

            drawSignal(g2, rightLine() + 8, cy() + 12,
                    activeDirection.equals("EAST / WEST"));

            drawSignal(g2, cx() + 22, topLine() - 78,
                    activeDirection.equals("NORTH / SOUTH"));

            drawSignal(g2, cx() - 62, bottomLine() + 5,
                    activeDirection.equals("NORTH / SOUTH"));

            // Road labels
            g2.setFont(new Font("Arial", Font.BOLD, 12));
            g2.setColor(Color.WHITE);
            g2.drawString("NORTH", cx() + 100, 20);
            g2.drawString("SOUTH", cx() - 145, h - 12);
            g2.drawString("WEST", 10, cy() - 65);
            g2.drawString("EAST", w - 55, cy() + 65);

            for (Vehicle v : vehicles) {
                drawVehicle(g2, v);
            }

            if (!running) {
                g2.setColor(new Color(15, 23, 42, 200));
                g2.fillRoundRect(cx() - 115, cy() - 27,
                        230, 54, 14, 14);
                g2.setColor(Color.WHITE);
                g2.setFont(new Font("Arial", Font.BOLD, 20));
                g2.drawString("SIMULATION PAUSED",
                        cx() - 103, cy() + 7);
            }

            g2.dispose();
        }

        void drawSignal(Graphics2D g2, int x, int y,
                        boolean activeAxis) {
            g2.setColor(new Color(20, 24, 30));
            g2.fillRoundRect(x, y, 26, 72, 8, 8);

            Color red = new Color(90, 35, 35);
            Color yellow = new Color(100, 85, 25);
            Color green = new Color(25, 75, 40);

            if (!activeAxis || phase.equals("RED")) {
                red = Color.RED;
            }

            if (activeAxis && phase.equals("YELLOW")) {
                yellow = Color.YELLOW;
            }

            if (activeAxis && phase.equals("GREEN")) {
                green = new Color(50, 255, 100);
            }

            g2.setColor(red);
            g2.fillOval(x + 5, y + 5, 16, 16);

            g2.setColor(yellow);
            g2.fillOval(x + 5, y + 28, 16, 16);

            g2.setColor(green);
            g2.fillOval(x + 5, y + 51, 16, 16);
        }

        void drawVehicle(Graphics2D g2, Vehicle v) {
            int x = (int) v.x;
            int y = (int) v.y;

            if (v.ambulance) {
                g2.setColor(Color.WHITE);
            } else {
                Color[] colors = {
                    new Color(59, 130, 246),
                    new Color(245, 158, 11),
                    new Color(239, 68, 68),
                    new Color(168, 85, 247),
                    new Color(20, 184, 166)
                };

                g2.setColor(colors[v.id % colors.length]);
            }

            if (v.direction == Direction.EAST
                    || v.direction == Direction.WEST) {
                g2.fillRoundRect(x - 17, y - 9,
                        34, 18, 7, 7);

                g2.setColor(new Color(190, 220, 240));
                g2.fillRoundRect(x - 6, y - 6,
                        12, 12, 4, 4);
            } else {
                g2.fillRoundRect(x - 9, y - 17,
                        18, 34, 7, 7);

                g2.setColor(new Color(190, 220, 240));
                g2.fillRoundRect(x - 6, y - 6,
                        12, 12, 4, 4);
            }

            if (v.ambulance) {
                g2.setColor(Color.RED);
                g2.setStroke(new BasicStroke(3));
                g2.drawLine(x - 4, y, x + 4, y);
                g2.drawLine(x, y - 4, x, y + 4);
            }
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TrafficSignalSimulation app =
                    new TrafficSignalSimulation();
            app.setVisible(true);
        });
    }
}*/

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Random;

public class TrafficSignalSimulation extends JFrame {

    private String activeDirection = "NORTH / SOUTH";
    private String phase = "GREEN";
    private int remaining = 10;

    private boolean running = true;
    private boolean emergencyActive = false;

    private JLabel signalLabel, timerLabel;
    private JLabel totalLabel, movingLabel, stoppedLabel;
    private JLabel densityLabel, roadLabel, emergencyLabel;
    private JLabel emergencyMessage;

    private JTextArea activityLog;
    private RoadPanel road;

    private Timer signalTimer, animationTimer, spawnTimer;

    private final Color background = new Color(8, 18, 43);
    private final Color panelColor = new Color(15, 32, 66);
    private final Color borderColor = new Color(37, 64, 111);
    private final Color textColor = new Color(238, 244, 255);
    private final Color mutedColor = new Color(157, 181, 220);
    private final Color greenColor = new Color(0, 220, 160);
    private final Color blueColor = new Color(30, 125, 255);
    private final Color redColor = new Color(255, 55, 90);
    private final Color purpleColor = new Color(145, 85, 255);
    private final Color cyanColor = new Color(0, 190, 220);
    private final Color orangeColor = new Color(255, 145, 35);

    public TrafficSignalSimulation() {
        setTitle("Smart Traffic Management System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1450, 920);
        setMinimumSize(new Dimension(1050, 750));
        setLocationRelativeTo(null);
        getContentPane().setBackground(background);
        setLayout(new BorderLayout(0, 0));

        createHeader();
        createMainContent();
        createFooter();
        createTimers();

        updateLabels();
        updateDashboard();

        logEvent("Smart Traffic Management System initialized.");
        logEvent("North / South signal is GREEN.");

        startSimulation();
    }

    private JPanel createPanel() {
        JPanel panel = new JPanel();
        panel.setBackground(panelColor);
        panel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(borderColor),
                new EmptyBorder(12, 12, 12, 12)));
        return panel;
    }

    private JLabel makeLabel(String text, int size, Color color,
                             boolean bold) {
        JLabel label = new JLabel(text);
        label.setFont(new Font("SansSerif",
                bold ? Font.BOLD : Font.PLAIN, size));
        label.setForeground(color);
        return label;
    }

    private void createHeader() {
        JPanel header = new JPanel(new BorderLayout(20, 5));
        header.setBackground(new Color(7, 20, 52));
        header.setBorder(new EmptyBorder(16, 22, 16, 22));

        JPanel titlePanel = new JPanel();
        titlePanel.setOpaque(false);
        titlePanel.setLayout(new BoxLayout(titlePanel, BoxLayout.Y_AXIS));

        JLabel title = makeLabel(
                "SMART TRAFFIC MANAGEMENT SYSTEM",
                25, textColor, true);

        JLabel subtitle = makeLabel(
                "Safer roads  |  Smarter signals  |  Emergency response",
                13, mutedColor, false);

        titlePanel.add(title);
        titlePanel.add(Box.createVerticalStrut(5));
        titlePanel.add(subtitle);

        JPanel right = new JPanel();
        right.setOpaque(false);
        right.setLayout(new BoxLayout(right, BoxLayout.Y_AXIS));

        signalLabel = makeLabel("", 14, greenColor, true);
        signalLabel.setAlignmentX(Component.RIGHT_ALIGNMENT);

        timerLabel = makeLabel("", 21, textColor, true);
        timerLabel.setAlignmentX(Component.RIGHT_ALIGNMENT);

        right.add(signalLabel);
        right.add(Box.createVerticalStrut(4));
        right.add(timerLabel);

        header.add(titlePanel, BorderLayout.WEST);
        header.add(right, BorderLayout.EAST);

        add(header, BorderLayout.NORTH);
    }

    private void createMainContent() {
        JPanel main = new JPanel(new BorderLayout(12, 12));
        main.setBackground(background);
        main.setBorder(new EmptyBorder(12, 14, 8, 14));

        road = new RoadPanel();

        JPanel roadContainer = createPanel();
        roadContainer.setLayout(new BorderLayout(0, 8));

        JLabel roadTitle = makeLabel(
                "INTERSECTION LIVE VIEW", 15, textColor, true);

        roadContainer.add(roadTitle, BorderLayout.NORTH);
        roadContainer.add(road, BorderLayout.CENTER);

        JPanel rightPanel = createRightPanel();
        rightPanel.setPreferredSize(new Dimension(320, 100));

        main.add(roadContainer, BorderLayout.CENTER);
        main.add(rightPanel, BorderLayout.EAST);

        add(main, BorderLayout.CENTER);
    }

    private JPanel createRightPanel() {
        JPanel right = new JPanel();
        right.setBackground(background);
        right.setLayout(new BoxLayout(right, BoxLayout.Y_AXIS));
        right.setPreferredSize(new Dimension(320, 100));

        right.add(createSignalPanel());
        right.add(Box.createVerticalStrut(10));
        right.add(createEmergencyPanel());
        right.add(Box.createVerticalStrut(10));
        right.add(createLegendPanel());

        return right;
    }

    private JPanel createSignalPanel() {
        JPanel panel = createPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JLabel heading = makeLabel(
                "TRAFFIC SIGNAL STATUS", 15, textColor, true);

        panel.add(heading);
        panel.add(Box.createVerticalStrut(14));

        panel.add(signalRow("NORTH / SOUTH", true));
        panel.add(Box.createVerticalStrut(8));
        panel.add(signalRow("EAST / WEST", false));

        return panel;
    }

    private JPanel signalRow(String direction, boolean northSouth) {
        JPanel row = new JPanel(new BorderLayout(10, 5));
        row.setBackground(new Color(10, 26, 57));
        row.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(borderColor),
                new EmptyBorder(10, 10, 10, 10)));

        JPanel lamp = new JPanel();
        lamp.setPreferredSize(new Dimension(24, 24));
        lamp.setBackground(getSignalColor(direction));
        lamp.setBorder(BorderFactory.createLineBorder(
                new Color(180, 205, 240), 1));

        JPanel labels = new JPanel();
        labels.setOpaque(false);
        labels.setLayout(new BoxLayout(labels, BoxLayout.Y_AXIS));

        JLabel name = makeLabel(direction, 11, mutedColor, true);
        JLabel status = makeLabel(
                getDirectionPhase(direction), 14,
                getSignalColor(direction), true);

        labels.add(name);
        labels.add(Box.createVerticalStrut(4));
        labels.add(status);

        JLabel time = makeLabel(
                getDirectionRemaining(direction) + "s",
                16, textColor, true);

        row.add(lamp, BorderLayout.WEST);
        row.add(labels, BorderLayout.CENTER);
        row.add(time, BorderLayout.EAST);

        return row;
    }

    private JPanel createEmergencyPanel() {
        JPanel panel = createPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        JLabel heading = makeLabel(
                "EMERGENCY RESPONSE", 15, textColor, true);

        panel.add(heading);
        panel.add(Box.createVerticalStrut(12));

        JPanel ambulancePreview = new JPanel(new BorderLayout(8, 8));
        ambulancePreview.setBackground(new Color(10, 26, 57));
        ambulancePreview.setBorder(new EmptyBorder(12, 10, 12, 10));

        JLabel ambulanceIcon = makeLabel(
                "✚", 38, redColor, true);

        JPanel details = new JPanel();
        details.setOpaque(false);
        details.setLayout(new BoxLayout(details, BoxLayout.Y_AXIS));

        emergencyLabel = makeLabel(
                "INACTIVE", 14, mutedColor, true);

        emergencyMessage = makeLabel(
                "Normal traffic operation", 11, mutedColor, false);

        details.add(emergencyLabel);
        details.add(Box.createVerticalStrut(5));
        details.add(emergencyMessage);

        ambulancePreview.add(ambulanceIcon, BorderLayout.WEST);
        ambulancePreview.add(details, BorderLayout.CENTER);

        panel.add(ambulancePreview);
        panel.add(Box.createVerticalStrut(10));

        JLabel rule = makeLabel(
                "Emergency mode prioritizes the eastbound ambulance.",
                11, mutedColor, false);

        rule.setAlignmentX(Component.LEFT_ALIGNMENT);
        panel.add(rule);

        return panel;
    }

    private JPanel createLegendPanel() {
        JPanel panel = createPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        panel.add(makeLabel("ROAD RULES", 15, textColor, true));
        panel.add(Box.createVerticalStrut(10));

        panel.add(legendItem(greenColor, "Green: proceed"));
        panel.add(Box.createVerticalStrut(8));

        panel.add(legendItem(new Color(255, 195, 40),
                "Yellow: prepare to stop"));
        panel.add(Box.createVerticalStrut(8));

        panel.add(legendItem(redColor, "Red: stop before line"));
        panel.add(Box.createVerticalStrut(8));

        panel.add(legendItem(cyanColor,
                "Blue lane: northbound / southbound"));

        return panel;
    }

    private JPanel legendItem(Color color, String text) {
        JPanel row = new JPanel(new FlowLayout(
                FlowLayout.LEFT, 8, 0));
        row.setOpaque(false);

        JPanel dot = new JPanel();
        dot.setPreferredSize(new Dimension(11, 11));
        dot.setBackground(color);

        row.add(dot);
        row.add(makeLabel(text, 11, mutedColor, false));

        return row;
    }

    private void createFooter() {
        JPanel bottom = new JPanel(new BorderLayout(12, 10));
        bottom.setBackground(background);
        bottom.setBorder(new EmptyBorder(0, 14, 14, 14));

        JPanel stats = createPanel();
        stats.setLayout(new BorderLayout(0, 10));

        stats.add(makeLabel("TRAFFIC OVERVIEW", 15,
                textColor, true), BorderLayout.NORTH);

        JPanel cards = new JPanel(new GridLayout(1, 5, 8, 0));
        cards.setOpaque(false);

        totalLabel = makeLabel("0", 25, textColor, true);
        movingLabel = makeLabel("0", 25, greenColor, true);
        stoppedLabel = makeLabel("0", 25, redColor, true);
        densityLabel = makeLabel("LOW", 18, purpleColor, true);
        roadLabel = makeLabel("N / S", 16, cyanColor, true);

        cards.add(statCard("TOTAL VEHICLES", totalLabel, blueColor));
        cards.add(statCard("MOVING", movingLabel, greenColor));
        cards.add(statCard("STOPPED", stoppedLabel, redColor));
        cards.add(statCard("TRAFFIC DENSITY", densityLabel, purpleColor));
        cards.add(statCard("GREEN ROAD", roadLabel, cyanColor));

        stats.add(cards, BorderLayout.CENTER);

        JPanel activity = createPanel();
        activity.setLayout(new BorderLayout(0, 8));
        activity.setPreferredSize(new Dimension(370, 170));

        activity.add(makeLabel("LIVE ACTIVITY LOG", 14,
                textColor, true), BorderLayout.NORTH);

        activityLog = new JTextArea();
        activityLog.setEditable(false);
        activityLog.setLineWrap(true);
        activityLog.setWrapStyleWord(true);
        activityLog.setFont(new Font("Monospaced", Font.PLAIN, 11));
        activityLog.setBackground(new Color(7, 19, 44));
        activityLog.setForeground(new Color(184, 213, 255));
        activityLog.setCaretColor(Color.WHITE);
        activityLog.setMargin(new Insets(8, 8, 8, 8));

        JScrollPane scroll = new JScrollPane(activityLog);
        scroll.setBorder(BorderFactory.createLineBorder(borderColor));
        activity.add(scroll, BorderLayout.CENTER);

        bottom.add(stats, BorderLayout.CENTER);
        bottom.add(activity, BorderLayout.EAST);

        add(bottom, BorderLayout.SOUTH);

        JPanel controls = createControls();
        JPanel wrapper = new JPanel(new BorderLayout());
        wrapper.setBackground(background);
        wrapper.setBorder(new EmptyBorder(0, 14, 10, 14));
        wrapper.add(controls, BorderLayout.CENTER);

        // Put controls between the main intersection and overview.
        JPanel combined = new JPanel(new BorderLayout(0, 8));
        combined.setBackground(background);
        combined.add(wrapper, BorderLayout.NORTH);
        combined.add(bottom, BorderLayout.CENTER);

        remove(bottom);
        add(combined, BorderLayout.SOUTH);
    }

    private JPanel statCard(String title, JLabel value, Color accent) {
        JPanel card = new JPanel(new BorderLayout(0, 8));
        card.setBackground(new Color(10, 27, 61));
        card.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(3, 0, 0, 0, accent),
                new EmptyBorder(10, 10, 10, 10)));

        JLabel caption = makeLabel(title, 10, mutedColor, true);
        card.add(caption, BorderLayout.NORTH);
        card.add(value, BorderLayout.CENTER);

        return card;
    }

    private JPanel createControls() {
        JPanel controls = createPanel();
        controls.setLayout(new FlowLayout(
                FlowLayout.CENTER, 12, 8));

        JButton start = makeButton("▶  START", greenColor);
        JButton pause = makeButton("Ⅱ  PAUSE", blueColor);
        JButton ambulance = makeButton("✚  SEND AMBULANCE", redColor);
        JButton reset = makeButton("↻  RESET", purpleColor);

        start.addActionListener(e -> startSimulation());
        pause.addActionListener(e -> pauseSimulation());
        ambulance.addActionListener(e -> sendAmbulance());
        reset.addActionListener(e -> resetSimulation());

        controls.add(start);
        controls.add(pause);
        controls.add(ambulance);
        controls.add(reset);

        return controls;
    }

    private JButton makeButton(String text, Color color) {
        JButton button = new JButton(text);
        button.setFont(new Font("SansSerif", Font.BOLD, 12));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setBorder(new EmptyBorder(11, 16, 11, 16));
        button.setCursor(Cursor.getPredefinedCursor(
                Cursor.HAND_CURSOR));
        return button;
    }

    private void createTimers() {
        signalTimer = new Timer(1000, e -> updateSignal());

        animationTimer = new Timer(25, e -> {
            if (running) {
                road.animateVehicles();
                road.repaint();
                updateDashboard();
            }
        });

        spawnTimer = new Timer(1500, e -> {
            if (running) road.spawnVehicle();
        });
    }

    private void startSimulation() {
        running = true;

        if (!signalTimer.isRunning()) signalTimer.start();
        if (!animationTimer.isRunning()) animationTimer.start();
        if (!spawnTimer.isRunning()) spawnTimer.start();

        logEvent("Simulation started.");
        road.repaint();
    }

    private void pauseSimulation() {
        running = false;
        logEvent("Simulation paused.");
        road.repaint();
        updateDashboard();
    }

    private void resetSimulation() {
        pauseSimulation();

        emergencyActive = false;
        activeDirection = "NORTH / SOUTH";
        phase = "GREEN";
        remaining = 10;

        road.vehicles.clear();
        road.initializeVehicles();

        updateLabels();
        logEvent("Simulation reset.");
        startSimulation();
    }

    private void sendAmbulance() {
        if (emergencyActive) {
            logEvent("Emergency vehicle is already active.");
            return;
        }

        emergencyActive = true;
        activeDirection = "EAST / WEST";
        phase = "GREEN";
        remaining = 10;

        road.vehicles.removeIf(v -> v.ambulance);
        road.addAmbulance();

        logEvent("AMBULANCE DISPATCHED: East / West priority enabled.");
        updateLabels();
        updateDashboard();
        startSimulation();
        road.repaint();
    }

    private void updateSignal() {
        if (!running) return;

        if (emergencyActive) {
            boolean found = false;

            for (Vehicle v : road.vehicles) {
                if (v.ambulance) {
                    found = true;
                    break;
                }
            }

            if (found) {
                activeDirection = "EAST / WEST";
                phase = "GREEN";
                remaining = 10;
            } else {
                emergencyActive = false;
                activeDirection = "NORTH / SOUTH";
                phase = "GREEN";
                remaining = 10;
                logEvent("Ambulance cleared. Normal signals resumed.");
            }

            updateLabels();
            updateDashboard();
            road.repaint();
            return;
        }

        remaining--;

        if (remaining <= 0) {
            if (phase.equals("GREEN")) {
                phase = "YELLOW";
                remaining = 3;
                logEvent(activeDirection + " signal changed to YELLOW.");
            } else {
                activeDirection = activeDirection.equals("NORTH / SOUTH")
                        ? "EAST / WEST" : "NORTH / SOUTH";
                phase = "GREEN";
                remaining = 10;
                logEvent(activeDirection + " signal changed to GREEN.");
            }
        }

        updateLabels();
        updateDashboard();
        road.repaint();
    }

    private void updateLabels() {
        if (signalLabel == null) return;

        signalLabel.setText(activeDirection + "  |  " + phase);
        timerLabel.setText(remaining + " SECONDS");

        signalLabel.setForeground(
                phase.equals("GREEN") ? greenColor
                : phase.equals("YELLOW")
                ? new Color(255, 195, 40) : redColor);

        if (emergencyLabel != null) {
            emergencyLabel.setText(
                    emergencyActive ? "AMBULANCE ACTIVE" : "INACTIVE");

            emergencyLabel.setForeground(
                    emergencyActive ? redColor : mutedColor);

            emergencyMessage.setText(
                    emergencyActive
                    ? "Eastbound lane has priority"
                    : "Normal traffic operation");
        }
    }

    private Color getSignalColor(String direction) {
        String directionPhase = getDirectionPhase(direction);

        if (directionPhase.equals("GREEN")) return greenColor;
        if (directionPhase.equals("YELLOW")) {
            return new Color(255, 195, 40);
        }

        return redColor;
    }

    private String getDirectionPhase(String direction) {
        boolean active = direction.equals(activeDirection);

        if (active) return phase;
        return "RED";
    }

    private int getDirectionRemaining(String direction) {
        if (direction.equals(activeDirection)) return remaining;
        return 0;
    }

    private void updateDashboard() {
        if (road == null || totalLabel == null) return;

        int total = road.vehicles.size();
        int moving = 0;
        int stopped = 0;

        for (Vehicle v : road.vehicles) {
            if (v.stopped) stopped++;
            else moving++;
        }

        totalLabel.setText(String.valueOf(total));
        movingLabel.setText(String.valueOf(moving));
        stoppedLabel.setText(String.valueOf(stopped));

        densityLabel.setText(total < 5 ? "LOW"
                : total < 10 ? "MEDIUM" : "HIGH");

        roadLabel.setText(activeDirection.equals("NORTH / SOUTH")
                ? "NORTH / SOUTH" : "EAST / WEST");

        updateLabels();
    }

    private void logEvent(String message) {
        if (activityLog == null) return;

        activityLog.append("• " + message + "\n");
        activityLog.setCaretPosition(
                activityLog.getDocument().getLength());
    }

    private enum Direction {
        EAST, WEST, NORTH, SOUTH
    }

    private static class Vehicle {
        static int nextId = 1;

        int id;
        double x, y;
        Direction direction;
        boolean ambulance;
        boolean stopped;

        Vehicle(double x, double y, Direction direction,
                boolean ambulance) {
            this.id = nextId++;
            this.x = x;
            this.y = y;
            this.direction = direction;
            this.ambulance = ambulance;
        }
    }

    private class RoadPanel extends JPanel {
        ArrayList<Vehicle> vehicles = new ArrayList<>();
        Random random = new Random();

        final int roadWidth = 190;
        final int roadHeight = 190;
        final double speed = 2.0;
        final double followingDistance = 44;

        boolean initialized = false;
        int animationFrame = 0;

        RoadPanel() {
            setBackground(new Color(28, 60, 46));
        }

        int cx() { return getWidth() / 2; }
        int cy() { return getHeight() / 2; }
        int leftLine() { return cx() - roadWidth / 2; }
        int rightLine() { return cx() + roadWidth / 2; }
        int topLine() { return cy() - roadHeight / 2; }
        int bottomLine() { return cy() + roadHeight / 2; }

        void initializeVehicles() {
            if (getWidth() < 200 || getHeight() < 200) return;

            vehicles.clear();

            vehicles.add(new Vehicle(-40, cy() + 28,
                    Direction.EAST, false));
            vehicles.add(new Vehicle(getWidth() + 40, cy() - 28,
                    Direction.WEST, false));
            vehicles.add(new Vehicle(cx() - 28, -40,
                    Direction.SOUTH, false));
            vehicles.add(new Vehicle(cx() + 28,
                    getHeight() + 40, Direction.NORTH, false));

            initialized = true;
        }

        void spawnVehicle() {
            if (getWidth() < 200 || getHeight() < 200) return;

            if (!initialized) {
                initializeVehicles();
                return;
            }

            Direction d = Direction.values()[
                    random.nextInt(Direction.values().length)];

            if (!canSpawn(d)) return;

            switch (d) {
                case EAST:
                    vehicles.add(new Vehicle(-40, cy() + 28,
                            Direction.EAST, false));
                    break;
                case WEST:
                    vehicles.add(new Vehicle(getWidth() + 40,
                            cy() - 28, Direction.WEST, false));
                    break;
                case SOUTH:
                    vehicles.add(new Vehicle(cx() - 28, -40,
                            Direction.SOUTH, false));
                    break;
                case NORTH:
                    vehicles.add(new Vehicle(cx() + 28,
                            getHeight() + 40, Direction.NORTH, false));
                    break;
            }
        }

        boolean canSpawn(Direction d) {
            for (Vehicle v : vehicles) {
                if (v.direction != d) continue;

                if (d == Direction.EAST && v.x < 65) return false;
                if (d == Direction.WEST
                        && v.x > getWidth() - 65) return false;
                if (d == Direction.SOUTH && v.y < 65) return false;
                if (d == Direction.NORTH
                        && v.y > getHeight() - 65) return false;
            }

            return true;
        }

        void addAmbulance() {
            vehicles.add(new Vehicle(-45, cy() + 28,
                    Direction.EAST, true));
        }

        boolean greenFor(Vehicle v) {
            boolean horizontal =
                    v.direction == Direction.EAST
                    || v.direction == Direction.WEST;

            if (horizontal) {
                return activeDirection.equals("EAST / WEST")
                        && phase.equals("GREEN");
            }

            return activeDirection.equals("NORTH / SOUTH")
                    && phase.equals("GREEN");
        }

        boolean hasEnteredIntersection(Vehicle v) {
            switch (v.direction) {
                case EAST: return v.x >= leftLine();
                case WEST: return v.x <= rightLine();
                case SOUTH: return v.y >= topLine();
                case NORTH: return v.y <= bottomLine();
                default: return false;
            }
        }

        boolean atStopLine(Vehicle v) {
            switch (v.direction) {
                case EAST:
                    return v.x + 17 >= leftLine()
                            && v.x < leftLine();
                case WEST:
                    return v.x - 17 <= rightLine()
                            && v.x > rightLine();
                case SOUTH:
                    return v.y + 17 >= topLine()
                            && v.y < topLine();
                case NORTH:
                    return v.y - 17 <= bottomLine()
                            && v.y > bottomLine();
                default:
                    return false;
            }
        }

        boolean vehicleAhead(Vehicle v) {
            for (Vehicle other : vehicles) {
                if (other == v || other.direction != v.direction) {
                    continue;
                }

                double distance;

                switch (v.direction) {
                    case EAST: distance = other.x - v.x; break;
                    case WEST: distance = v.x - other.x; break;
                    case SOUTH: distance = other.y - v.y; break;
                    case NORTH: distance = v.y - other.y; break;
                    default: continue;
                }

                if (distance > 0 && distance < followingDistance) {
                    return true;
                }
            }

            return false;
        }

        void animateVehicles() {
            if (!initialized) {
                initializeVehicles();
                return;
            }

            animationFrame++;

            for (Vehicle v : vehicles) {
                v.stopped = false;

                if (v.ambulance) {
                    // Ambulance receives priority on the eastbound lane.
                    if (vehicleAhead(v)) {
                        v.stopped = true;
                    } else {
                        v.x += speed * 1.6;
                    }
                    continue;
                }

                // Emergency priority blocks conflicting north/south traffic.
                if (emergencyActive
                        && (v.direction == Direction.NORTH
                        || v.direction == Direction.SOUTH)
                        && !hasEnteredIntersection(v)) {
                    v.stopped = true;
                    continue;
                }

                // Red and yellow signals prevent entry into the intersection.
                if (!greenFor(v)
                        && atStopLine(v)
                        && !hasEnteredIntersection(v)) {
                    v.stopped = true;
                    continue;
                }

                if (vehicleAhead(v)) {
                    v.stopped = true;
                    continue;
                }

                switch (v.direction) {
                    case EAST: v.x += speed; break;
                    case WEST: v.x -= speed; break;
                    case NORTH: v.y -= speed; break;
                    case SOUTH: v.y += speed; break;
                }
            }

            Iterator<Vehicle> iterator = vehicles.iterator();

            while (iterator.hasNext()) {
                Vehicle v = iterator.next();

                if (v.x > getWidth() + 60 || v.x < -60
                        || v.y > getHeight() + 60 || v.y < -60) {
                    iterator.remove();
                }
            }
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth();
            int h = getHeight();

            // Grass and surrounding area
            g2.setColor(new Color(35, 75, 52));
            g2.fillRect(0, 0, w, h);

            // Decorative roadside trees
            drawTree(g2, 35, 35);
            drawTree(g2, w - 40, 40);
            drawTree(g2, 45, h - 45);
            drawTree(g2, w - 45, h - 45);

            // Asphalt roads
            g2.setColor(new Color(43, 53, 69));
            g2.fillRect(0, cy() - roadHeight / 2,
                    w, roadHeight);
            g2.fillRect(cx() - roadWidth / 2,
                    0, roadWidth, h);

            // Dashed lane markings
            g2.setColor(new Color(226, 232, 240));
            g2.setStroke(new BasicStroke(2, BasicStroke.CAP_BUTT,
                    BasicStroke.JOIN_ROUND, 0,
                    new float[]{13, 12}, 0));

            g2.drawLine(0, cy(), leftLine(), cy());
            g2.drawLine(rightLine(), cy(), w, cy());
            g2.drawLine(cx(), 0, cx(), topLine());
            g2.drawLine(cx(), bottomLine(), cx(), h);

            // Yellow road-edge markings
            g2.setColor(new Color(255, 202, 70));
            g2.setStroke(new BasicStroke(2));
            g2.drawLine(0, cy() - roadHeight / 2 + 4,
                    w, cy() - roadHeight / 2 + 4);
            g2.drawLine(0, cy() + roadHeight / 2 - 4,
                    w, cy() + roadHeight / 2 - 4);
            g2.drawLine(cx() - roadWidth / 2 + 4, 0,
                    cx() - roadWidth / 2 + 4, h);
            g2.drawLine(cx() + roadWidth / 2 - 4, 0,
                    cx() + roadWidth / 2 - 4, h);

            // Stop lines
            g2.setColor(Color.WHITE);
            g2.setStroke(new BasicStroke(4));
            g2.drawLine(leftLine(), cy() - roadHeight / 2,
                    leftLine(), cy() + roadHeight / 2);
            g2.drawLine(rightLine(), cy() - roadHeight / 2,
                    rightLine(), cy() + roadHeight / 2);
            g2.drawLine(cx() - roadWidth / 2, topLine(),
                    cx() + roadWidth / 2, topLine());
            g2.drawLine(cx() - roadWidth / 2, bottomLine(),
                    cx() + roadWidth / 2, bottomLine());

            // Crosswalks
            drawCrosswalk(g2, leftLine() + 18,
                    cy() - 50, true);
            drawCrosswalk(g2, rightLine() - 30,
                    cy() - 50, true);
            drawCrosswalk(g2, cx() - 50,
                    topLine() + 18, false);
            drawCrosswalk(g2, cx() - 50,
                    bottomLine() - 30, false);

            // Four traffic lights
            drawSignal(g2, leftLine() - 34,
                    cy() - 82, activeDirection.equals("EAST / WEST"));

            drawSignal(g2, rightLine() + 8,
                    cy() + 10, activeDirection.equals("EAST / WEST"));

            drawSignal(g2, cx() + 25,
                    topLine() - 77,
                    activeDirection.equals("NORTH / SOUTH"));

            drawSignal(g2, cx() - 60,
                    bottomLine() + 6,
                    activeDirection.equals("NORTH / SOUTH"));

            // Direction labels
            drawRoadLabel(g2, "WEST  ←", 12, cy() - 60);
            drawRoadLabel(g2, "→  EAST", w - 95, cy() + 60);
            drawRoadLabel(g2, "NORTH  ↑", cx() + 95, 24);
            drawRoadLabel(g2, "SOUTH  ↓", cx() - 145, h - 15);

            for (Vehicle v : vehicles) {
                drawVehicle(g2, v);
            }

            // Emergency warning
            if (emergencyActive) {
                g2.setColor(new Color(255, 55, 90));
                g2.setFont(new Font("SansSerif", Font.BOLD, 12));
                g2.drawString("EMERGENCY PRIORITY ACTIVE",
                        15, 22);
            }

            if (!running) {
                g2.setColor(new Color(5, 12, 30, 210));
                g2.fillRoundRect(cx() - 115, cy() - 28,
                        230, 56, 14, 14);

                g2.setColor(Color.WHITE);
                g2.setFont(new Font("SansSerif", Font.BOLD, 19));
                g2.drawString("SIMULATION PAUSED",
                        cx() - 104, cy() + 7);
            }

            g2.dispose();
        }

        void drawTree(Graphics2D g2, int x, int y) {
            g2.setColor(new Color(80, 57, 38));
            g2.fillRect(x - 3, y, 6, 13);

            g2.setColor(new Color(29, 115, 65));
            g2.fillOval(x - 13, y - 12, 26, 25);

            g2.setColor(new Color(47, 145, 76));
            g2.fillOval(x - 8, y - 17, 16, 17);
        }

        void drawCrosswalk(Graphics2D g2, int x, int y,
                           boolean vertical) {
            g2.setColor(new Color(245, 247, 250));

            for (int i = 0; i < 6; i++) {
                if (vertical) {
                    g2.fillRect(x + i * 7, y, 4, 30);
                } else {
                    g2.fillRect(x, y + i * 7, 30, 4);
                }
            }
        }

        void drawRoadLabel(Graphics2D g2, String text, int x, int y) {
            FontMetrics fm = g2.getFontMetrics();
            int width = fm.stringWidth(text) + 16;

            g2.setColor(new Color(7, 32, 62));
            g2.fillRoundRect(x, y - 17, width, 27, 8, 8);

            g2.setColor(cyanColor);
            g2.setStroke(new BasicStroke(1.5f));
            g2.drawRoundRect(x, y - 17, width, 27, 8, 8);

            g2.setColor(Color.WHITE);
            g2.setFont(new Font("SansSerif", Font.BOLD, 11));
            g2.drawString(text, x + 8, y + 1);
        }

        void drawSignal(Graphics2D g2, int x, int y,
                        boolean activeAxis) {
            g2.setColor(new Color(8, 12, 20));
            g2.fillRoundRect(x, y, 27, 73, 8, 8);

            Color red = new Color(90, 35, 43);
            Color yellow = new Color(100, 82, 28);
            Color green = new Color(20, 76, 50);

            if (!activeAxis || phase.equals("RED")) red = redColor;
            if (activeAxis && phase.equals("YELLOW")) {
                yellow = new Color(255, 205, 50);
            }
            if (activeAxis && phase.equals("GREEN")) {
                green = greenColor;
            }

            g2.setColor(red);
            g2.fillOval(x + 5, y + 5, 17, 17);

            g2.setColor(yellow);
            g2.fillOval(x + 5, y + 28, 17, 17);

            g2.setColor(green);
            g2.fillOval(x + 5, y + 51, 17, 17);
        }

        void drawVehicle(Graphics2D g2, Vehicle v) {
            int x = (int) v.x;
            int y = (int) v.y;

            if (v.ambulance) {
                drawAmbulance(g2, x, y);
                return;
            }

            Color[] colors = {
                new Color(35, 135, 255),
                new Color(255, 165, 40),
                new Color(235, 65, 85),
                new Color(160, 105, 255),
                new Color(15, 195, 180),
                new Color(230, 235, 245)
            };

            g2.setColor(new Color(0, 0, 0, 80));
            if (v.direction == Direction.EAST
                    || v.direction == Direction.WEST) {
                g2.fillRoundRect(x - 16, y - 7, 35, 18, 6, 6);
            } else {
                g2.fillRoundRect(x - 7, y - 16, 18, 35, 6, 6);
            }

            g2.setColor(colors[v.id % colors.length]);

            if (v.direction == Direction.EAST
                    || v.direction == Direction.WEST) {
                g2.fillRoundRect(x - 17, y - 9, 34, 18, 6, 6);
                g2.setColor(new Color(175, 220, 245));
                g2.fillRoundRect(x - 6, y - 6, 13, 12, 3, 3);
            } else {
                g2.fillRoundRect(x - 9, y - 17, 18, 34, 6, 6);
                g2.setColor(new Color(175, 220, 245));
                g2.fillRoundRect(x - 6, y - 6, 12, 13, 3, 3);
            }
        }

        void drawAmbulance(Graphics2D g2, int x, int y) {
            boolean flash = (animationFrame / 5) % 2 == 0;

            // Flashing emergency glow
            if (flash) {
                g2.setColor(new Color(255, 35, 65, 85));
                g2.fillOval(x - 28, y - 22, 56, 44);
            } else {
                g2.setColor(new Color(35, 115, 255, 85));
                g2.fillOval(x - 28, y - 22, 56, 44);
            }

            // Ambulance body
            g2.setColor(Color.WHITE);
            g2.fillRoundRect(x - 20, y - 10, 40, 20, 5, 5);

            g2.setColor(new Color(170, 205, 235));
            g2.fillRect(x - 6, y - 7, 10, 7);

            // Red medical cross
            g2.setColor(redColor);
            g2.fillRect(x + 7, y - 6, 4, 12);
            g2.fillRect(x + 3, y - 2, 12, 4);

            // Wheels
            g2.setColor(new Color(20, 25, 35));
            g2.fillOval(x - 13, y + 6, 8, 8);
            g2.fillOval(x + 8, y + 6, 8, 8);

            // Flashing roof lights
            g2.setColor(flash ? redColor : blueColor);
            g2.fillRoundRect(x - 8, y - 14, 8, 5, 3, 3);

            g2.setColor(flash ? blueColor : redColor);
            g2.fillRoundRect(x + 1, y - 14, 8, 5, 3, 3);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TrafficSignalSimulation app =
                    new TrafficSignalSimulation();
            app.setVisible(true);
        });
    }
}

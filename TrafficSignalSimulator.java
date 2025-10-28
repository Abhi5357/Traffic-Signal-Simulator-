import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class TrafficSignalSimulator extends JFrame implements ActionListener {
    private JPanel trafficPanel, pedestrianPanel;
    private JButton startButton, stopButton, resetButton;
    private JLabel timerLabel;

    // Traffic light colors
    private Color red = Color.RED;
    private Color yellow = Color.GRAY;
    private Color green = Color.GRAY;

    // Pedestrian light colors (inverse of traffic)
    private Color pedRed = Color.GRAY;
    private Color pedGreen = Color.GREEN;

    private Timer timer;
    private int state = 0; // 0=Red, 1=Green, 2=Yellow
    private int timeLeft = 5;
    private int totalTime = 5;

    public TrafficSignalSimulator() {
        setTitle("Traffic and Pedestrian Signal Simulator");
        setSize(500, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // --- Timer Label ---
        timerLabel = new JLabel("Time Left: " + timeLeft + "s", SwingConstants.CENTER);
        timerLabel.setFont(new Font("Arial", Font.BOLD, 20));
        timerLabel.setForeground(Color.BLUE);
        add(timerLabel, BorderLayout.NORTH);

        // --- Main Center Panel (Traffic + Pedestrian) ---
        JPanel centerPanel = new JPanel(new GridLayout(1, 2, 40, 0));

        // Traffic Light Panel with Label
        JPanel trafficContainer = new JPanel(new BorderLayout());
        trafficPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                drawTrafficSignal(g, red, yellow, green);
            }
        };
        trafficContainer.add(trafficPanel, BorderLayout.CENTER);
        JLabel trafficLabel = new JLabel("Traffic Light", SwingConstants.CENTER);
        trafficLabel.setFont(new Font("Arial", Font.BOLD, 16));
        trafficContainer.add(trafficLabel, BorderLayout.SOUTH);
        centerPanel.add(trafficContainer);

        // Pedestrian Light Panel with Label
        JPanel pedestrianContainer = new JPanel(new BorderLayout());
        pedestrianPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                drawPedestrianSignal(g, pedRed, pedGreen);
            }
        };
        pedestrianContainer.add(pedestrianPanel, BorderLayout.CENTER);
        JLabel pedestrianLabel = new JLabel("Pedestrian Light", SwingConstants.CENTER);
        pedestrianLabel.setFont(new Font("Arial", Font.BOLD, 16));
        pedestrianContainer.add(pedestrianLabel, BorderLayout.SOUTH);
        centerPanel.add(pedestrianContainer);

        add(centerPanel, BorderLayout.CENTER);

        // --- Buttons ---
        JPanel buttonPanel = new JPanel();
        startButton = new JButton("Start");
        stopButton = new JButton("Stop");
        resetButton = new JButton("Reset");
        startButton.addActionListener(this);
        stopButton.addActionListener(this);
        resetButton.addActionListener(this);
        buttonPanel.add(startButton);
        buttonPanel.add(stopButton);
        buttonPanel.add(resetButton);
        add(buttonPanel, BorderLayout.SOUTH);

        // --- Timer Logic ---
        timer = new Timer(1000, e -> {
            timeLeft--;
            timerLabel.setText("Time Left: " + timeLeft + "s");
            if (timeLeft == 0) nextLight();
        });

        setLight(0); // start with red
    }

    // --- Drawing Methods ---
    private void drawTrafficSignal(Graphics g, Color red, Color yellow, Color green) {
        g.setColor(Color.BLACK);
        g.fillRect(80, 50, 120, 300);

        g.setColor(red);
        g.fillOval(110, 70, 60, 60);

        g.setColor(yellow);
        g.fillOval(110, 170, 60, 60);

        g.setColor(green);
        g.fillOval(110, 270, 60, 60);
    }

    private void drawPedestrianSignal(Graphics g, Color red, Color green) {
        g.setColor(Color.BLACK);
        g.fillRect(40, 150, 100, 200);

        g.setColor(red);
        g.fillOval(65, 170, 50, 50);

        g.setColor(green);
        g.fillOval(65, 270, 50, 50);
    }

    // --- Logic to Update Lights ---
    private void setLight(int s) {
        state = s;
        switch (state) {
            case 0: // Red for cars → Green for pedestrians
                red = Color.RED;
                yellow = Color.GRAY;
                green = Color.GRAY;
                pedRed = Color.GRAY;
                pedGreen = Color.GREEN;
                totalTime = 5;
                break;

            case 1: // Green for cars → Red for pedestrians
                red = Color.GRAY;
                yellow = Color.GRAY;
                green = Color.GREEN;
                pedRed = Color.RED;
                pedGreen = Color.GRAY;
                totalTime = 5;
                break;

            case 2: // Yellow for cars → Red for pedestrians
                red = Color.GRAY;
                yellow = Color.YELLOW;
                green = Color.GRAY;
                pedRed = Color.RED;
                pedGreen = Color.GRAY;
                totalTime = 2;
                break;
        }

        timeLeft = totalTime;
        timerLabel.setText("Time Left: " + timeLeft + "s");
        trafficPanel.repaint();
        pedestrianPanel.repaint();
    }

    private void nextLight() {
        if (state == 0) setLight(1);
        else if (state == 1) setLight(2);
        else setLight(0);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == startButton) timer.start();
        else if (e.getSource() == stopButton) timer.stop();
        else if (e.getSource() == resetButton) {
            timer.stop();
            setLight(0);
        }
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new TrafficSignalSimulator().setVisible(true));
    }
}

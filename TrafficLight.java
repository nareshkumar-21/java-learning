import javax.swing.*;
import java.awt.*;

public class TrafficLight extends JFrame {

    JLabel msg = new JLabel("", JLabel.CENTER);

    TrafficLight() {

        setTitle("Traffic Light");
        setSize(300, 200);
        setLayout(new BorderLayout());

        msg.setFont(new Font("Arial", Font.BOLD, 28));
        add(msg, BorderLayout.NORTH);

        JRadioButton red = new JRadioButton("Red");
        JRadioButton yellow = new JRadioButton("Yellow");
        JRadioButton green = new JRadioButton("Green");

        ButtonGroup g = new ButtonGroup();
        g.add(red);
        g.add(yellow);
        g.add(green);

        red.addActionListener(e -> show("Stop", Color.RED));
        yellow.addActionListener(e -> show("Ready", Color.ORANGE));
        green.addActionListener(e -> show("Go", new Color(0, 150, 0)));

        JPanel p = new JPanel();
        p.add(red);
        p.add(yellow);
        p.add(green);

        add(p, BorderLayout.CENTER);

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    void show(String text, Color c) {
        msg.setText(text);
        msg.setForeground(c);
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(TrafficLight::new);
    }
}
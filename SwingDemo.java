import javax.swing.*;

public class SwingDemo {

    public static void main(String[] args) {

        // Create JFrame
        JFrame f = new JFrame("Student Form");

        // Create JLabel
        JLabel l = new JLabel("Enter Your Name:");

        l.setBounds(50, 50, 150, 30);

        // Create JTextField
        JTextField t = new JTextField();

        t.setBounds(180, 50, 150, 30);

        // Create Button
        JButton b = new JButton("Submit");

        b.setBounds(120, 100, 100, 30);

        // Create output Label
        JLabel result = new JLabel("");

        result.setBounds(50, 150, 300, 30);

        // Add Action
        b.addActionListener(e -> {
            result.setText("Welcome " + t.getText());
        });

        // Add Components
        f.add(l);
        f.add(t);
        f.add(b);
        f.add(result);

        // Frame Settings
        f.setSize(400, 250);
        f.setLayout(null);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}
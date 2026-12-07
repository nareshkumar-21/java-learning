import javax.swing.*;

public class Demo {

    public static void main(String[] args) {

        // Create Frame
        JFrame f = new JFrame("Selection Form");

        // Create Label
        JLabel l1 = new JLabel("Select Subjects:");

        l1.setBounds(50, 30, 150, 30);

        // Create CheckBoxes
        JCheckBox c1 = new JCheckBox("Java");
        JCheckBox c2 = new JCheckBox("Python");
        JCheckBox c3 = new JCheckBox("C++");

        c1.setBounds(50, 70, 100, 30);
        c2.setBounds(50, 100, 100, 30);
        c3.setBounds(50, 130, 100, 30);

        // Create Label
        JLabel l2 = new JLabel("Select Gender:");

        l2.setBounds(200, 30, 150, 30);

        // Create RadioButtons
        JRadioButton r1 = new JRadioButton("Male");
        JRadioButton r2 = new JRadioButton("Female");

        r1.setBounds(200, 70, 100, 30);
        r2.setBounds(200, 100, 100, 30);

        // Create ButtonGroup
        ButtonGroup bg = new ButtonGroup();

        bg.add(r1);
        bg.add(r2);

        // Create Submit Button
        JButton b = new JButton("Submit");

        b.setBounds(120, 180, 100, 30);

        // Add Components
        f.add(l1);
        f.add(c1);
        f.add(c2);
        f.add(c3);

        f.add(l2);
        f.add(r1);
        f.add(r2);

        f.add(b);

        // Frame Settings
        f.setSize(400, 300);
        f.setLayout(null);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}
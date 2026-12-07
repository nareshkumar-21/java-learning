import java.awt.*;
import java.awt.event.*;

public class EventDemo extends Frame
        implements ActionListener {

    Button b;
    Label l;

    EventDemo() {

        // Create Button
        b = new Button("Click Me");

        b.setBounds(100, 100, 100, 40);

        // Create Label
        l = new Label("Welcome to Java");

        l.setBounds(100, 160, 200, 30);

        // Register Listener
        b.addActionListener(this);

        add(b);
        add(l);

        setSize(400, 300);
        setLayout(null);
        setVisible(true);
    }

    // Handle Event
    public void actionPerformed(ActionEvent e) {

        l.setText("Button Clicked!");
    }

    public static void main(String[] args) {

        new EventDemo();
    }
}
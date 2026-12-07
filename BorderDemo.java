import java.awt.*;

public class BorderDemo extends Frame {

    BorderDemo() {

        setLayout(new BorderLayout());

        add(new Button("NORTH"), BorderLayout.NORTH);

        add(new Button("SOUTH"), BorderLayout.SOUTH);

        add(new Button("EAST"), BorderLayout.EAST);

        add(new Button("WEST"), BorderLayout.WEST);

        add(new Button("CENTER"), BorderLayout.CENTER);

        setSize(400, 300);
        setVisible(true);
    }

    public static void main(String[] args) {

        new BorderDemo();
    }
}
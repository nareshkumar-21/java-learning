import java.awt.*;

public class GridDemo extends Frame {

    GridDemo() {

        setLayout(new GridLayout(3, 2));

        add(new Button("One"));
        add(new Button("Two"));
        add(new Button("Three"));
        add(new Button("Four"));
        add(new Button("Five"));
        add(new Button("Six"));

        setSize(400, 300);
        setVisible(true);
    }

    public static void main(String[] args) {

        new GridDemo();
    }
}
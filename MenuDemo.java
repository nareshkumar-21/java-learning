import javax.swing.*;

public class MenuDemo {

    public static void main(String[] args) {

        // Create Frame
        JFrame f = new JFrame("Menu Example");

        // Create Menu Bar
        JMenuBar mb = new JMenuBar();

        // Create File Menu
        JMenu file = new JMenu("File");

        // Create Edit Menu
        JMenu edit = new JMenu("Edit");

        // Create Menu Items
        JMenuItem newFile = new JMenuItem("New");
        JMenuItem open = new JMenuItem("Open");
        JMenuItem save = new JMenuItem("Save");
        JMenuItem exit = new JMenuItem("Exit");

        // Add items to File Menu
        file.add(newFile);
        file.add(open);
        file.add(save);
        file.add(exit);

        // Add menus to Menu Bar
        mb.add(file);
        mb.add(edit);

        // Add Menu Bar to Frame
        f.setJMenuBar(mb);

        // Exit Action
        exit.addActionListener(e -> System.exit(0));

        // Frame Settings
        f.setSize(400, 300);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setVisible(true);
    }
}
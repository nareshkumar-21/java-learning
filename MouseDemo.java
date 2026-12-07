import java.awt.*;


public class MouseDemo extends Frame
        implements MouseListener, MouseMotionListener {

    Label l;

    MouseDemo() {

        l = new Label("Perform Mouse Actions");
        l.setBounds(100, 100, 250, 30);

        add(l);

        addMouseListener(this);
        addMouseMotionListener(this);

        setSize(400, 300);
        setLayout(null);
        setVisible(true);
    }

    public void mouseClicked(MouseEvent e) {
        l.setText("Mouse Clicked");
    }

    public void mousePressed(MouseEvent e) {
        l.setText("Mouse Pressed");
    }

    public void mouseReleased(MouseEvent e) {
        l.setText("Mouse Released");
    }

    public void mouseEntered(MouseEvent e) {
        l.setText("Mouse Entered");
    }

    public void mouseExited(MouseEvent e) {
        l.setText("Mouse Exited");
    }

    public void mouseMoved(MouseEvent e) {
        l.setText("Mouse Moved");
    }

    public void mouseDragged(MouseEvent e) {
        l.setText("Mouse Dragged");
    }

    public static void main(String[] args) {
        new MouseDemo();
    }
}
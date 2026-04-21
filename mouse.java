import java.awt.*;
import java.awt.event.*;

public class mouse extends Frame 
        implements MouseListener, MouseMotionListener, WindowListener {

    Label status;

    public mouse() {
        setTitle("Mouse & Window Events");
        setSize(400, 300);
        setLayout(new FlowLayout());

        status = new Label("Perform mouse actions...");
        add(status);

        addMouseListener(this);
        addMouseMotionListener(this);
        addWindowListener(this);

        setVisible(true);
    }


    public void mouseClicked(MouseEvent e) {
        status.setText("Clicked at (" + e.getX() + "," + e.getY() + ")");
    }

    public void mousePressed(MouseEvent e) {
        status.setText("Mouse Pressed");
    }

    public void mouseReleased(MouseEvent e) {
        status.setText("Mouse Released");
    }

    public void mouseEntered(MouseEvent e) {
        status.setText("Mouse Entered");
    }

    public void mouseExited(MouseEvent e) {
        status.setText("Mouse Exited");
    }


    public void mouseDragged(MouseEvent e) {
        status.setText("Dragging at (" + e.getX() + "," + e.getY() + ")");
    }

    public void mouseMoved(MouseEvent e) {
        status.setText("Moving at (" + e.getX() + "," + e.getY() + ")");
    }


    public void windowOpened(WindowEvent e) {}
    
    public void windowClosing(WindowEvent e) {
        dispose(); 
    }

    public void windowClosed(WindowEvent e) {}

    public void windowIconified(WindowEvent e) {
        System.out.println("Minimized");
    }

    public void windowDeiconified(WindowEvent e) {
        System.out.println("Restored");
    }

    public void windowActivated(WindowEvent e) {}

    public void windowDeactivated(WindowEvent e) {}

    public static void main(String[] args) {
        new mouse();
    }
}

import java.awt.*;
import java.awt.event.*;

public class DrawingApplication extends Frame
        implements ActionListener, MouseListener {

    String shape = "Rectangle";
    Color color = Color.RED;

    Button rectBtn, ovalBtn, colorBtn;

    public DrawingApplication() {

        setTitle("Drawing Application");
        setSize(500, 500);
        setLayout(new FlowLayout());

        rectBtn = new Button("Rectangle");
        ovalBtn = new Button("Oval");
        colorBtn = new Button("Change Color");

        add(rectBtn);
        add(ovalBtn);
        add(colorBtn);

        rectBtn.addActionListener(this);
        ovalBtn.addActionListener(this);
        colorBtn.addActionListener(this);

        addMouseListener(this);

        setVisible(true);

        addWindowListener(new WindowAdapter() {
            public void windowClosing(WindowEvent e) {
                dispose();
            }
        });
    }

    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == rectBtn) {
            shape = "Rectangle";
        }

        else if (e.getSource() == ovalBtn) {
            shape = "Oval";
        }

        else if (e.getSource() == colorBtn) {

            if (color == Color.RED)
                color = Color.BLUE;
            else
                color = Color.GREEN;
        }

        repaint();
    }

    public void paint(Graphics g) {

        g.setColor(color);
        g.setFont(new Font("Arial", Font.BOLD, 20));

        g.drawString("Simple Drawing Tool", 120, 80);

        if (shape.equals("Rectangle")) {
            g.fillRect(150, 150, 150, 100);
        }

        else {
            g.fillOval(150, 150, 150, 100);
        }
    }

    public void mouseClicked(MouseEvent e) {
        repaint();
    }

    public void mousePressed(MouseEvent e) {}
    public void mouseReleased(MouseEvent e) {}
    public void mouseEntered(MouseEvent e) {}
    public void mouseExited(MouseEvent e) {}

    public static void main(String[] args) {
        new DrawingApplication();
    }
}
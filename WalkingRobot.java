import java.awt.*;
import javax.swing.*;

public class WalkingRobot extends JPanel {
    double x = 60, phase = 0;      // robot position and walking-cycle angle
    Timer timer;

    public WalkingRobot() {
        timer = new Timer(20, e -> {
            if (x < 530) { x += 2; phase += 6; }   // walk towards the box
            else timer.stop();                      // arrived
            repaint();
        });
        timer.start();
    }

    // a limb hangs from (px, py) and swings by 'ang' degrees
    void limb(Graphics2D g, double px, double py, double ang, int w, int len) {
        Graphics2D g2 = (Graphics2D) g.create();   // copy, so the rotation doesn't leak
        g2.translate(px, py);
        g2.rotate(Math.toRadians(ang));
        g2.fillRect(-w / 2, 0, w, len);
        g2.dispose();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        int ground = 420, bx = (int) x;
        double swing = 30 * Math.sin(Math.toRadians(phase));   // -30 to +30 degrees

        g2.setColor(Color.ORANGE);
        g2.fillRect(600, ground - 220, 200, 220);              // the big box

        g2.setColor(Color.DARK_GRAY);
        limb(g2, bx - 14, ground - 70, swing, 22, 70);         // legs
        limb(g2, bx + 14, ground - 70, -swing, 22, 70);
        limb(g2, bx - 36, ground - 150, -swing, 14, 60);       // arms
        limb(g2, bx + 36, ground - 150, swing, 14, 60);

        g2.setColor(Color.BLUE);
        g2.fillRect(bx - 30, ground - 160, 60, 90);            // body
        g2.fillRect(bx - 25, ground - 215, 50, 45);            // head
    }

    public static void main(String[] args) {
        JFrame f = new JFrame("Walking Robot");
        f.add(new WalkingRobot());
        f.setSize(900, 520);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }
}
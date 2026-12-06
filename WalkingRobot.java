import java.awt.*;
import java.awt.geom.AffineTransform;
import javax.swing.*;

public class WalkingRobot extends JPanel {

    private static final int GROUND = 420;                 // y of the floor
    private static final int BOX_X = 600, BOX_W = 200, BOX_H = 220;

    private double x = 60;       // robot's horizontal position (centre of body)
    private double phase = 0;    // walking cycle, in degrees
    private Timer timer;

    public WalkingRobot() {
        setBackground(new Color(0xEAF2FB));
        timer = new Timer(20, e -> {
            if (x < BOX_X - 70) {      // still room before the box?
                x += 2;                // move forward
                phase += 6;            // advance the leg/arm swing
            } else {
                timer.stop();          // arrived at the box
            }
            repaint();
        });
        timer.start();
    }

    // draws a limb that hangs down from a pivot point and swings by 'ang' degrees
    private void limb(Graphics2D g2, double px, double py, double ang,
                      int w, int len, Color c) {
        AffineTransform old = g2.getTransform();
        g2.translate(px, py);
        g2.rotate(Math.toRadians(ang));
        g2.setColor(c);
        g2.fillRoundRect(-w / 2, 0, w, len, 8, 8);
        g2.setTransform(old);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                            RenderingHints.VALUE_ANTIALIAS_ON);

        // ground
        g2.setColor(new Color(0x7A8B99));
        g2.fillRect(0, GROUND, getWidth(), 6);

        // big box with tape
        int boxTop = GROUND - BOX_H;
        g2.setColor(new Color(0xC68642));
        g2.fillRect(BOX_X, boxTop, BOX_W, BOX_H);
        g2.setColor(new Color(0x8B5A2B));
        g2.fillRect(BOX_X + BOX_W / 2 - 10, boxTop, 20, BOX_H);   // tape
        g2.setStroke(new BasicStroke(4));
        g2.drawRect(BOX_X, boxTop, BOX_W, BOX_H);                 // outline

        // robot
        Color metal = new Color(0x1F6FEB);
        Color dark = new Color(0x14213d);
        double swing = 30 * Math.sin(Math.toRadians(phase));      // -30 to +30 degrees
        int bx = (int) x;
        int hipY = GROUND - 70;                                   // legs are 70 long

        limb(g2, bx - 14, hipY, swing, 22, 70, dark);             // legs
        limb(g2, bx + 14, hipY, -swing, 22, 70, dark);

        g2.setColor(metal);
        g2.fillRoundRect(bx - 30, hipY - 90, 60, 90, 16, 16);     // body
        g2.setColor(Color.WHITE);
        g2.fillRoundRect(bx - 14, hipY - 70, 28, 22, 6, 6);       // chest panel

        limb(g2, bx - 36, hipY - 80, -swing, 14, 60, dark);       // arms (opposite to legs)
        limb(g2, bx + 36, hipY - 80, swing, 14, 60, dark);

        int headY = hipY - 145;
        g2.setColor(metal);
        g2.fillRoundRect(bx - 25, headY, 50, 45, 14, 14);         // head
        g2.setColor(Color.WHITE);
        g2.fillOval(bx - 15, headY + 14, 12, 12);                 // eyes
        g2.fillOval(bx + 3, headY + 14, 12, 12);
        g2.setColor(dark);
        g2.fillOval(bx - 11, headY + 17, 6, 6);                   // pupils look right
        g2.fillOval(bx + 7, headY + 17, 6, 6);
        g2.setStroke(new BasicStroke(3));
        g2.drawLine(bx, headY, bx, headY - 15);                   // antenna
        g2.fillOval(bx - 5, headY - 22, 10, 10);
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
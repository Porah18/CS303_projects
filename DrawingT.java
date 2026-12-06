import java.awt.*;
import java.awt.geom.Path2D;
import javax.swing.*;

public class DrawingT extends JPanel {

    // Path: starts in the MIDDLE {0,0}, then outlines the big T
   private static final int[][] P = {
    {0, 170},                                   // bottom of the stem
    {30, 170}, {30, -110}, {150, -110}, {150, -170},
    {0, -170}                                   // top middle: stop here
};
   

    private double angle = 0;   // keeps increasing: the T never stops spinning
    private double dist = 0;    // distance travelled along the path
    private double total = 0;   // total path length
    private Timer timer;

    public DrawingT() {
        setBackground(Color.WHITE);

        for (int i = 0; i < P.length - 1; i++)
            total += Math.hypot(P[i + 1][0] - P[i][0], P[i + 1][1] - P[i][1]);

        timer = new Timer(20, e -> {
            angle += 4;                         // ALWAYS spinning clockwise
            if (angle >= 360) {                 // after the first full turn...
                if (dist < total) dist += 4;    // ...also move along the path
                else timer.stop();              // finished
            }
            repaint();
        });
        timer.start();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING,
                            RenderingHints.VALUE_ANTIALIAS_ON);
        g2.translate(getWidth() / 2.0, getHeight() / 2.0);

        // find the small T's position and build the trail
        double d = Math.min(dist, total);
        double x = P[0][0], y = P[0][1];
        Path2D trail = new Path2D.Double();
        trail.moveTo(x, y);
        for (int i = 0; i < P.length - 1 && d > 0; i++) {
            double dx = P[i + 1][0] - P[i][0];
            double dy = P[i + 1][1] - P[i][1];
            double len = Math.hypot(dx, dy);
            double step = Math.min(d, len);
            x = P[i][0] + dx * step / len;
            y = P[i][1] + dy * step / len;
            if (i == 0) trail.moveTo(x, y);     // gliding from the middle: no line
            else        trail.lineTo(x, y);     // drawing the big T: leave a trail
            d -= step;
        }

        g2.setColor(new Color(0xBFD4F7));
        g2.setStroke(new BasicStroke(6));
        g2.draw(trail);

        // small T: moves to (x, y) and rotates with the current angle
        g2.translate(x, y);
        g2.rotate(Math.toRadians(angle));
        g2.scale(0.25, 0.25);
        g2.setColor(new Color(0x1F6FEB));
        g2.fillRect(-80, -100, 160, 40);
        g2.fillRect(-20, -60, 40, 160);
    }

    public static void main(String[] args) {
        JFrame f = new JFrame("Drawing a Big T");
        f.add(new DrawingT());
        f.setSize(600, 600);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLocationRelativeTo(null);
        f.setVisible(true);
    }
}
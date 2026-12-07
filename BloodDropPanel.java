
import java.awt.*;
import java.awt.geom.Path2D;
import java.util.Random;
import javax.swing.*;

public class BloodDropPanel extends JPanel {

    private static class Drop {
        double x;
        double y;
        double speed;
        int size;

        Drop(double x, double y, double speed, int size) {
            this.x = x;
            this.y = y;
            this.speed = speed;
            this.size = size;
        }
    }

    private final Drop[] drops = new Drop[25];
    private final Random random = new Random();

    public BloodDropPanel() {

        setBackground(new Color(255, 245, 247));
        setLayout(new BorderLayout());

        for (int i = 0; i < drops.length; i++) {
            createDrop(i, random.nextInt(700));
        }

        Timer timer = new Timer(30, e -> {

            for (int i = 0; i < drops.length; i++) {

                drops[i].y += drops[i].speed;

                if (drops[i].y > getHeight() + 30) {
                    createDrop(i, -random.nextInt(150));
                }
            }

            repaint();
        });

        timer.start();
    }

    private void createDrop(int index, int startY) {

        int width = Math.max(getWidth(), 600);

        drops[index] = new Drop(
                random.nextInt(width),
                startY,
                1.0 + random.nextDouble() * 2.0,
                8 + random.nextInt(13)
        );
    }

    @Override
    protected void paintComponent(Graphics g) {

        super.paintComponent(g);

        Graphics2D g2 = (Graphics2D) g.create();

        g2.setRenderingHint(
                RenderingHints.KEY_ANTIALIASING,
                RenderingHints.VALUE_ANTIALIAS_ON
        );

        for (Drop drop : drops) {

            int size = drop.size;

            Path2D shape = new Path2D.Double();

            shape.moveTo(drop.x, drop.y - size);

            shape.curveTo(
                    drop.x - size,
                    drop.y,
                    drop.x - size,
                    drop.y + size,
                    drop.x,
                    drop.y + size
            );

            shape.curveTo(
                    drop.x + size,
                    drop.y + size,
                    drop.x + size,
                    drop.y,
                    drop.x,
                    drop.y - size
            );

            g2.setColor(new Color(220, 30, 55, 75));
            g2.fill(shape);
        }

        g2.dispose();
    }
}

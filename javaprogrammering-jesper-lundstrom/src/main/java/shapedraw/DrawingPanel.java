package shapedraw;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class DrawingPanel extends JPanel {

    private ShapeManager manager;
    private Shape selectedShape = null;
    private int offsetX, offsetY;

    public DrawingPanel(ShapeManager manager) {
        this.manager = manager;
        setBackground(Color.WHITE);

        // Mouse listener
        addMouseListener(new MouseAdapter() {
            @Override
                    public void mousePressed(MouseEvent e) {
                handleMousePressed(e);

            }

            @Override
            public void mouseReleased(MouseEvent e) {
                selectedShape = null;
            }
        });

        //Mouse drag
        addMouseMotionListener(new MouseMotionAdapter() {
            @Override
            public void mouseDragged(MouseEvent e) {
                handleMouseDragged(e);
            }
        });
    }

    private void handleMousePressed(MouseEvent e) {
        int mx = e.getX();
        int my = e.getY();

        ArrayList<Shape> shapes = manager.getShapes();

        //Check from topmost to bottom
        for (int i = shapes.size() - 1; i >= 0; i--) {
            Shape s = shapes.get(i);

            if (shapeContains(s, mx, my)) {
                if (SwingUtilities.isRightMouseButton(e)) {
                    shapes.remove(i);
                    repaint();
                    return;
                }

                // Select for dragging
                selectedShape = s;
                offsetX = mx - s.getX();
                offsetY = my - s.getY();
                return;
            }
        }
    }

    private void handleMouseDragged(MouseEvent e) {
        if (selectedShape != null) {
            selectedShape.setX(e.getX() - offsetX);
            selectedShape.setY(e.getY() - offsetY);
            repaint();
        }
    }

    private boolean shapeContains(Shape s, int mx, int my) {

        // Circle collision
        if (s instanceof Circle c) {
            int centerX = c.getX() + c.getRadius();
            int centerY = c.getY() + c.getRadius();
            int dx = mx - centerX;
            int dy = my - centerY;
            return (dx * dx + dy * dy) <= (c.getRadius() * c.getRadius());
        }

        //Rect collision
        if (s instanceof RectangleShape r) {
            return mx >= r.getX() && mx <= r.getX() + r.getWidthVal()
                    && my >= r.getY() && my <= r.getY() + r.getHeightVal();
        }
        return false;
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        for (Shape s : manager.getShapes()) {
            s.draw(g);
        }
    }
}

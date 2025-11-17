package shapedraw;

import java.awt.*;

public class Circle extends Shape {
    private int radius;

    public Circle(int x, int y, int radius, Color color) {
        super(x, y, color);
        this.radius = radius;
    }

    public int getRadius() {return radius;}
    public void setRadius(int radius) {this.radius = radius;}

    @Override
    public void draw(Graphics g) {
        g.setColor(getColor());
        g.fillOval(getX(), getY(), radius * 2, radius * 2);
    }

    @Override
    public String serialize() {
        return "CIRCLE;" + getX() + ";" + getY() + ";" + radius + ";" + getColor().getRGB();
    }
}

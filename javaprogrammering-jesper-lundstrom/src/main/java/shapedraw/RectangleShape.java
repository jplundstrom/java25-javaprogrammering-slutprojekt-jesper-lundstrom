package shapedraw;

import java.awt.*;

public class RectangleShape extends Shape {
    private int width;
    private int height;

    public RectangleShape(int x, int y, int width, int height, Color color) {
        super(x, y, color);
        this.width = width;
        this.height = height;
    }

    public int getWidthVal() {return width;}
    public void setWidthVal(int width) {this.width = width;}

    public int getHeightVal() {return height;}
    public void setHeightVal(int height) {this.height = height;}

    @Override
    public void draw(Graphics g) {
        g.setColor(getColor());
        g.fillRect(getX(), getY(), width, height);
    }

    @Override
    public String serialize() {
        return "RECT;" + getX() + ";" + getY() + ";" + width + ";" + height + ";" + getColor().getRGB();
    }
}

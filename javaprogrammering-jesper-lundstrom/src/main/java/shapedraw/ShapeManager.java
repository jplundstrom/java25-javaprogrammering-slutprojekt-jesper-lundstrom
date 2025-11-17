package shapedraw;

import java.awt.*;
import java.io.*;
import java.util.ArrayList;

public class ShapeManager {
    private ArrayList<Shape> shapes = new ArrayList<>();

    public ArrayList<Shape> getShapes(){
        return shapes;
    }

    public void addShape(Shape s) {
        shapes.add(s);
    }

    public void saveToFile(String filename){
        try (PrintWriter pw = new PrintWriter(new FileWriter(filename))) {
            for (Shape s : shapes) {
                pw.println(s.serialize());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void loadFromFile(String filename) {
        shapes.clear();

        File file = new File(filename);
        if (!file.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {

            String line;
            while ((line = br.readLine()) !=null) {
                String[] parts = line.split(";");

                switch (parts[0]) {
                    case "CIRCLE" -> {
                        int x = Integer.parseInt(parts[1]);
                        int y = Integer.parseInt(parts[2]);
                        int r = Integer.parseInt(parts[3]);
                        Color c = new Color(Integer.parseInt(parts[4]));
                        shapes.add(new Circle(x, y, r, c));
                    }
                    case "RECT" -> {
                        int x = Integer.parseInt(parts[1]);
                        int y = Integer.parseInt(parts[2]);
                        int w = Integer.parseInt(parts[3]);
                        int h = Integer.parseInt(parts[4]);
                        Color c = new Color(Integer.parseInt(parts[5]));
                        shapes.add(new RectangleShape(x, y, w, h, c));
                    }
                }
            }
            System.out.println("Laddade shapes: " + shapes.size());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

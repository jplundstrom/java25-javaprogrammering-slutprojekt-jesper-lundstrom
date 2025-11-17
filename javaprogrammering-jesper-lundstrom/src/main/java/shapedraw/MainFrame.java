package shapedraw;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;

public class MainFrame extends JFrame {

    private ShapeManager manager = new ShapeManager();
    private DrawingPanel panel;

    public MainFrame() {
        setTitle("Shape Drawing App");
        setSize(900, 700);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        manager.loadFromFile("shapes.txt");

        if (!manager.getShapes().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Tidigare projekt laddades automatiskt från shapes.txt");
        }

        panel = new DrawingPanel(manager);
        add(panel, BorderLayout.CENTER);

        JPanel controls = new JPanel();

        JButton addCircle = new JButton("Lägg till Cirkel");
        JButton addRect = new JButton("Lägg till Rektangel");
        JButton save = new JButton("Spara");

        controls.add(addCircle);
        controls.add(addRect);
        controls.add(save);

        add(controls, BorderLayout.SOUTH);

        addCircle.addActionListener(this::onAddCircle);
        addRect.addActionListener(this::onAddRect);

        save.addActionListener(e -> {
            manager.saveToFile("shapes.txt");
            JOptionPane.showMessageDialog(this, "Sparat till shapes.txt");
        });
    }

    private Color askColor() {
        return JColorChooser.showDialog(this, "Välj färg", Color.BLACK);
    }

    private void onAddCircle(ActionEvent e) {
        try {
            int r = Integer.parseInt(JOptionPane.showInputDialog("Radie:"));
            Color color = askColor();

            int x = 0;
            int y = 0;

            manager.addShape(new Circle(x, y, r, color));
            panel.repaint();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Endast siffror");
        }
    }

    private void onAddRect(ActionEvent e) {
        try {
            int w = Integer.parseInt(JOptionPane.showInputDialog("Bredd:"));
            int h = Integer.parseInt(JOptionPane.showInputDialog("Höjd:"));
            Color color = askColor();

            int x = 0;
            int y = 0;

            manager.addShape(new RectangleShape(x, y, w, h, color));
            panel.repaint();
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, "Endast siffror");
        }
    }
}

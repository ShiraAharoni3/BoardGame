package org.example;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class MainScene extends JPanel
{
    private List<Point> points;
    private List<Point> path;
    private int sceneWidth;
    private int sceneHeight;
    public MainScene (int x , int y , int width , int height)
    {
        this.setBounds(x, y, width, height);
        //this.setBackground(Color.CYAN);
        this.sceneWidth = width;
        this.sceneHeight = height;


    }

    public List<Point> getPoints() {
        return points;
    }

    public void setPath(List<Point> path) {
        this.path = path;
        repaint();
    }

    public void setPoints(List<Point> points) {
        this.points = points;
        repaint(); // לרענן את הציור
    }

    @Override
    protected void paintComponent(Graphics g)
    {
        super.paintComponent(g);

        if (points == null) return;

        int rows = Main.SQUARE_WIDTH;       // מספר שורות
        int cols = Main.SQUARE_HEIGHT;      // מספר עמודות
        int gap = 2;                        // מרווח קטן בין התאים

        int panelWidth = getWidth();
        int panelHeight = getHeight();

        // גודל תא לפי רוחב/גובה כדי שיתאים לפאנל
        int cellWidth = (panelWidth - (cols - 1) * gap) / cols;
        int cellHeight = (panelHeight - (rows - 1) * gap) / rows;

        // כדי שהריבועים יהיו ריבועיים
        int size = Math.min(cellWidth, cellHeight);

        for (Point p : points) {
            if (p == null) continue;

            int x = p.getX() * (size + gap);
            int y = p.getY() * (size + gap);

            g.setColor(p.getColor());
            g.fillRect(x, y, size, size);
        }

    }

}

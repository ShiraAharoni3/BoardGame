package org.example;

import java.awt.*;

public class Point
{
    private int x;
    private int y;
    private boolean isWhite;
    private Point father ;
    private Color color = Color.BLACK;

    public Point(int x, int y, boolean isWhite , Point father) {
        this.x = x;
        this.y = y;
        this.isWhite = isWhite;
        this.father = father;
        this.color = isWhite ? Color.WHITE : Color.BLACK;
    }
    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public Color getColor() {
        return color;
    }

    public void setColor(Color color) {
        this.color = color;
    }

    public Point getFather() {
        return father;
    }

    public void setFather(Point father) {
        this.father = father;
    }

    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public boolean isWhite() {
        return isWhite;
    }

    public void setWhite(boolean white) {
        isWhite = white;
    }
}

package org.gershaveut.jto;


import org.apache.commons.math3.geometry.euclidean.twod.Vector2D;

public class Point {
    private int x;
    private int y;
    
    public Point(int x, int y) {
        this.x = x;
        this.y = y;
    }
    
    public Point add(Point point) {
        return new Point(x + point.x, y + point.y);
    }

    public Point sub(Point point) {
        return new Point(x - point.x, y - point.y);
    }
   
    public Vector2D toVector2D() {
        return new Vector2D(x, y);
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
}

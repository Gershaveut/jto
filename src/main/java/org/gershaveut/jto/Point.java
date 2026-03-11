package org.gershaveut.jto;

import org.jline.terminal.Size;

public class Point extends Size {
    public Point(int row, int columns) {
       super(row, columns); 
    }
    
    public Point add(Point point) {
        return new Point(getRows() + point.getRows(), getColumns() + point.getColumns());
    }

    public Point sub(Point point) {
        return new Point(getRows() - point.getRows(), getColumns() - point.getColumns());
    }
    
    public static Point from(int row, int columns) {
        return new Point(row, columns);
    }
}

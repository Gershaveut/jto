package org.gershaveut.jto;

import org.jline.terminal.Size;

public class Point extends Size {
    public Point(int columns, int rows) {
       super(columns, rows); 
    }
    
    public Point add(Point point) {
        return Point.from(getColumns() + point.getColumns(), getRows() + point.getRows());
    }

    public Point sub(Point point) {
        return Point.from(getColumns() - point.getColumns(), getRows() - point.getRows());
    }
    
    public static Point from(int columns, int rows) {
        return new Point(columns, rows);
    }
}

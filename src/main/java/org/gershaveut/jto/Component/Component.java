package org.gershaveut.jto.Component;

import org.gershaveut.jto.Graphics;
import org.gershaveut.jto.Point;

public abstract class Component {
    private Point position;
    private Point size;
    
    public void paint(Graphics graphics) {
    };

    public Point getPosition() {
        return position;
    }

    public void setPosition(Point position) {
        this.position = position;
    }


    public Point getSize() {
        return size;
    }

    public void setSize(Point size) {
        this.size = size;
    }
}

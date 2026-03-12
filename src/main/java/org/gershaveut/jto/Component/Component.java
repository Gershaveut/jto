package org.gershaveut.jto.Component;

import org.gershaveut.jto.Graphics;
import org.gershaveut.jto.Point;
import org.jline.utils.AttributedStyle;

public abstract class Component {
    private Point position;
    private Point size;
    
    private AttributedStyle style;
    
    public void paint(Graphics graphics) {
        graphics.setWriteStyle(style);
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

    public AttributedStyle getStyle() {
        return style;
    }

    public void setStyle(AttributedStyle style) {
        this.style = style;
    }
}

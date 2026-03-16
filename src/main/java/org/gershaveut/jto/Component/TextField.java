package org.gershaveut.jto.Component;

import org.gershaveut.jto.Graphics;
import org.gershaveut.jto.Point;
import org.jline.utils.AttributedString;

public class TextField extends TextComponent {
    @Override
    public void paint(Graphics graphics) {
        super.paint(graphics);
        
        graphics.drawLine(getPosition(), getPosition().add(new Point(getSize().getX(), 0)), new AttributedString("_"));
        graphics.drawLabel(getPosition(), new AttributedString(getVisibleText())); 
    }
    
    @Override
    public void setSize(Point size) {
        super.setSize(new Point(size.getX(), 1));
    }
}

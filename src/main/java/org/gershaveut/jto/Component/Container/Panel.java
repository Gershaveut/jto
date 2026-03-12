package org.gershaveut.jto.Component.Container;

import org.gershaveut.jto.Graphics;
import org.jline.utils.AttributedString;

public class Panel extends Container {
    @Override
    public void paint(Graphics graphics) {
        super.paint(graphics);
        
        graphics.drawRectangle(getPosition(), getPosition().add(getSize()), new AttributedString("#"), true); 
    }
}

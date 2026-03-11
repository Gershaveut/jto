package org.gershaveut.jto.Component.Container;

import org.gershaveut.jto.Graphics;

public class Panel extends Container {
    @Override
    public void paint(Graphics graphics) {
       graphics.drawRectangle(getPosition(), getPosition().add(getSize()), '#', true); 
    }
}

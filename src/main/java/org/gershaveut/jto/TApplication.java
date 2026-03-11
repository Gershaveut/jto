package org.gershaveut.jto;

import org.gershaveut.jto.Component.Component;
import org.gershaveut.jto.Component.Container.Container;
import org.jline.terminal.Terminal;

public class TApplication extends Container {
    private final Graphics graphics;
   
    public TApplication(Terminal terminal) {
        graphics = new Graphics(terminal);
    }
    
    public void run() {
        while (true) {
            drawComponent(this);

            graphics.paint();
        }
    }

    private void drawComponent(Component component) {
        component.paint(graphics);

        if (component instanceof Container) {
            ((Container) component).getComponents().forEach(this::drawComponent);
        }
    }
}

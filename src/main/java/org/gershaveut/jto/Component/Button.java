package org.gershaveut.jto.Component;

import org.gershaveut.jto.Graphics;
import org.jline.utils.AttributedString;

public class Button extends AbstractButton {
    private AttributedString text;
    
    public Button(AttributedString text, ActionListener action) {
        super(action);
        
        this.text = text;
    }
    
    @Override
    public void paint(Graphics graphics) {
        super.paint(graphics);

        graphics.drawLabel(getPosition(), text);
    }

    public AttributedString getText() {
        return text;
    }

    public void setText(AttributedString text) {
        this.text = text;
    }
}

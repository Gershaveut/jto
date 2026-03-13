package org.gershaveut.jto.Component;

import org.gershaveut.jto.Graphics;
import org.jline.utils.AttributedString;

public class Label extends Component {
    private AttributedString text;
    
    public Label(AttributedString text) {
        super(false);
        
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
        requestRepaint();
    }
}

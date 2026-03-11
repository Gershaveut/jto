package org.gershaveut.jto.Component;

import org.gershaveut.jto.Graphics;

public class Label extends Component {
    private String text;
    
    public Label(String text) {
        this.text = text;
    }
    
    @Override
    public void paint(Graphics graphics) {
        graphics.drawLabel(getPosition(), text);
    }
    
    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }
}

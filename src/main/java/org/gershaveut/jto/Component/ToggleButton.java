package org.gershaveut.jto.Component;

import org.gershaveut.jto.Graphics;
import org.gershaveut.jto.Point;
import org.jline.utils.AttributedString;

public class ToggleButton extends AbstractButton {
    private AttributedString text;
    private boolean selected;
    
    public ToggleButton(AttributedString text, boolean selected) {
        this.text = text;
        this.selected = selected;
    }

    public ToggleButton(AttributedString text) {
        this(text, false);
    }

    @Override
    public void paint(Graphics graphics) {
        super.paint(graphics);

        var selectedText = "0";

        if (selected)
            selectedText = "*";

        graphics.drawLabel(getPosition(), new AttributedString(selectedText + " "));
        graphics.drawLabel(getPosition().add(new Point(2, 0)), text);
    }

    @Override
    public void actionPerformed() {
        selected = !selected;
        requestRepaint();

        super.actionPerformed();
    }

    public AttributedString getText() {
        return text;
    }

    public void setText(AttributedString text) {
        this.text = text;
    }
}

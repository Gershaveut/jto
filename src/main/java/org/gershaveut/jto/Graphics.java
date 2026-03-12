package org.gershaveut.jto;

import org.jline.terminal.Terminal;
import org.jline.utils.AttributedString;
import org.jline.utils.AttributedStringBuilder;
import org.jline.utils.Display;

import java.util.ArrayList;
import java.util.List;

public class Graphics {
    private final AttributedString[][] graphics = new AttributedString[7680][4320];

    private final Terminal terminal;
    private final Display display;

    public Graphics(Terminal terminal) {
        this.terminal = terminal;

        display = new Display(terminal, true);

        drawRectangle(Point.from(0, 0), Point.from(graphics.length, graphics[0].length), new AttributedString(" "), false);
    }

    public void drawRectangle(Point from, Point to, AttributedString string, boolean hollow) {
        for (var i = from.getRows(); i < to.getRows(); i++) {
            for (var j = from.getColumns(); j < to.getColumns(); j++) {
                graphics[j][i] = string;
            }
        }

        if (hollow) {
            drawRectangle(from.add(Point.from(1, 1)), to.sub(Point.from(1, 1)), new AttributedString(" "), false);
        }
    }
    
    public void drawLabel(Point position, AttributedString label) {
        for (var i = position.getRows(); i < label.length() + position.getRows(); i++) {
            var charAt = i - position.getRows();
            
            graphics[position.getColumns()][i] = new AttributedString(String.valueOf(label.charAt(charAt)), label.styleAt(charAt));
        }
    }

    public void paint() {
        List<AttributedString> lines = new ArrayList<>();

        var height = terminal.getHeight();
        var width = terminal.getWidth();
        
        for (int j = 0; j < height; j++) {
            var line = new AttributedStringBuilder();
            
            for (int i = 0; i < width; i++) {
                line.append(graphics[j][i]);
            }

            lines.add(line.toAttributedString());
        }

        display.resize(height, width);
        display.update(lines, 0);
    }
}

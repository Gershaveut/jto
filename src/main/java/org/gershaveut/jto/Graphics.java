package org.gershaveut.jto;

import org.jline.terminal.Terminal;
import org.jline.utils.AttributedString;
import org.jline.utils.Display;

import java.nio.CharBuffer;
import java.util.ArrayList;
import java.util.List;

public class Graphics {
    private final char[][] graphics = new char[7680][4320];

    private final Terminal terminal;
    private final Display display;

    public Graphics(Terminal terminal) {
        this.terminal = terminal;

        display = new Display(terminal, true);
    }

    public void drawRectangle(Point from, Point to, char c, boolean hollow) {
        for (var i = from.getRows(); i < to.getRows(); i++) {
            for (var j = from.getColumns(); j < to.getColumns(); j++) {
                graphics[i][j] = c;
            }
        }

        if (hollow) {
            drawRectangle(from.add(Point.from(1, 1)), to.sub(Point.from(1, 1)), ' ', false);
        }
    }
    
    public void drawLabel(Point position, String label) {
        for (var i = position.getRows(); i < label.length() + position.getRows(); i++) {
            graphics[i][position.getColumns()] = label.charAt(i - position.getRows());
        }
    }

    public void paint() {
        List<AttributedString> lines = new ArrayList<>();

        for (int i = 0; i < terminal.getHeight(); i++) {
            lines.add(new AttributedString(CharBuffer.wrap(graphics[i]), 0, terminal.getWidth()));
        }

        display.resize(terminal.getHeight(), terminal.getWidth());
        display.update(lines, 0);
    }
}

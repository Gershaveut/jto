package org.gershaveut.jto;

import org.jline.terminal.Terminal;
import org.jline.utils.AttributedString;
import org.jline.utils.AttributedStringBuilder;
import org.jline.utils.AttributedStyle;
import org.jline.utils.Display;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class Graphics {
    public static final AttributedString EMPTY_STRING = new AttributedString(" ");
    
    private final AttributedString[][] buffer = new AttributedString[7680][4320];

    private final Terminal terminal;
    private final Display display;

    private @Nullable AttributedStyle writeStyle;
    
    public Graphics(Terminal terminal) {
        this.terminal = terminal;
        
        terminal.handle(Terminal.Signal.WINCH, signal -> paint());

        display = new Display(terminal, true);

        drawRectangle(Point.from(0, 0), Point.from(buffer.length, buffer[0].length), EMPTY_STRING, false);
    }
    
    private void writeBuffer(int j, int i, AttributedString string) {
        if (writeStyle != null) {
            string = string.styleMatches(Pattern.compile(".*"), writeStyle);
        }
        
        buffer[j][i] = string;
    }
    
    public void setWriteStyle(@Nullable AttributedStyle style) {
        writeStyle = style;
    }

    public void drawRectangle(Point from, Point to, AttributedString string, boolean hollow) {
        for (var i = from.getRows(); i < to.getRows(); i++) {
            for (var j = from.getColumns(); j < to.getColumns(); j++) {
                writeBuffer(j, i, string);
            }
        }

        if (hollow) {
            drawRectangle(from.add(Point.from(1, 1)), to.sub(Point.from(1, 1)), EMPTY_STRING, false);
        }
    }
    
    public void drawLabel(Point position, AttributedString label) {
        for (var i = position.getRows(); i < label.length() + position.getRows(); i++) {
            var charAt = i - position.getRows();
            
            writeBuffer(position.getColumns(), i, new AttributedString(String.valueOf(label.charAt(charAt)), label.styleAt(charAt)));
        }
    }

    public void paint() {
        List<AttributedString> lines = new ArrayList<>();

        var height = terminal.getHeight();
        var width = terminal.getWidth();
        
        for (int j = 0; j < height; j++) {
            var line = new AttributedStringBuilder();
            
            for (int i = 0; i < width; i++) {
                line.append(buffer[j][i]);
            }

            lines.add(line.toAttributedString());
        }

        display.resize(height, width);
        display.update(lines, 0);
    }
}

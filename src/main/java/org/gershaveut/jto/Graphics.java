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

    private final AttributedString[][] buffer = new AttributedString[4320][7680];

    private final Terminal terminal;
    private final Display display;

    private @Nullable AttributedStyle writeStyle;

    public Graphics(Terminal terminal) {
        this.terminal = terminal;

        terminal.handle(Terminal.Signal.WINCH, signal -> paint());

        display = new Display(terminal, true);

        clearBuffer();
    }

    private void clearBuffer() {
        writeStyle = null;
        drawRectangle(new Point(0, 0), new Point(buffer[0].length, buffer.length), EMPTY_STRING, false);
    }

    private void writeBuffer(int i, int j, AttributedString string) {
        if (writeStyle != null) {
            string = string.styleMatches(Pattern.compile(".*"), writeStyle);
        }

        buffer[i][j] = string;
    }

    public void setWriteStyle(@Nullable AttributedStyle style) {
        writeStyle = style;
    }

    public void drawRectangle(Point from, Point to, AttributedString string, boolean hollow) {
        for (var i = from.getY(); i < to.getY(); i++) {
            for (var j = from.getX(); j < to.getX(); j++) {
                writeBuffer(i, j, string);
            }
        }

        if (hollow) {
            drawRectangle(from.add(new Point(1, 1)), to.sub(new Point(1, 1)), EMPTY_STRING, false);
        }
    }

    public void drawLabel(Point position, AttributedString label) {
        for (var j = position.getX(); j < label.length() + position.getX(); j++) {
            var charAt = j - position.getX();

            writeBuffer(position.getY(), j, new AttributedString(String.valueOf(label.charAt(charAt)), label.styleAt(charAt)));
        }
    }

    public void drawLine(Point from, Point to, AttributedString string) {
        var start = from.toVector2D();
        var end = to.toVector2D();

        var vectorDirection = end.subtract(start).normalize();

        while (start.distance(end) > 0.5) {
            writeBuffer((int) Math.floor(start.getY()), (int) Math.floor(start.getX()), string);

            start = start.add(vectorDirection);
        }
    }

    public void paint() {
        List<AttributedString> lines = new ArrayList<>();

        var width = terminal.getWidth();
        var height = terminal.getHeight();

        for (int i = 0; i < height; i++) {
            var line = new AttributedStringBuilder();

            for (int j = 0; j < width; j++) {
                line.append(buffer[i][j]);
            }

            lines.add(line.toAttributedString());
        }

        display.resize(height, width);
        display.update(lines, 0);

        clearBuffer();
    }
}

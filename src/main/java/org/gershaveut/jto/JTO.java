package org.gershaveut.jto;

import org.gershaveut.jto.Component.Button;
import org.gershaveut.jto.Component.Container.Panel;
import org.gershaveut.jto.Component.Label;
import org.jline.terminal.TerminalBuilder;
import org.jline.utils.AttributedString;
import org.jline.utils.AttributedStyle;

import java.io.IOException;

public class JTO {
    public static void main(String[] args) throws Exception {
        var application = new TApplication(TerminalBuilder.terminal());
       
        var panel = new Panel();
        
        panel.setPosition(Point.from(0, 0));
        panel.setSize(Point.from(5, 10));
        panel.setStyle(new AttributedStyle(AttributedStyle.CYAN, 0));
       
        var label = new Label(new AttributedString("Test"));
        
        label.setPosition(Point.from(2, 3));

        panel.addComponent(label);
        application.addComponent(panel);
        
        var button = new Button(new AttributedString("Test Button"), () -> System.exit(0));
        
        button.setPosition(Point.from(15, 15));
        
        application.addComponent(button);
        
        application.run();
    }
}

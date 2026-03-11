package org.gershaveut.jto;

import org.gershaveut.jto.Component.Container.Panel;
import org.gershaveut.jto.Component.Label;
import org.jline.terminal.TerminalBuilder;

import java.io.IOException;

public class JTO {
    public static void main(String[] args) throws IOException {
        var application = new TApplication(TerminalBuilder.terminal());
       
        var panel = new Panel();
        
        panel.setPosition(Point.from(5, 5));
        panel.setSize(Point.from(10, 15));
       
        var label = new Label("Test");
        
        label.setPosition(Point.from(10, 4));

        panel.addComponent(label);
        application.addComponent(panel);
        
        application.run();
    }
}

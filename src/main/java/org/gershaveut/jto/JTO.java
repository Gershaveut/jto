package org.gershaveut.jto;

import org.gershaveut.jto.Component.Button;
import org.gershaveut.jto.Component.ToggleButton;
import org.gershaveut.jto.Component.Container.Panel;
import org.gershaveut.jto.Component.Label;
import org.gershaveut.jto.Component.TextField;
import org.jline.terminal.TerminalBuilder;
import org.jline.utils.AttributedString;
import org.jline.utils.AttributedStyle;

import java.util.concurrent.atomic.AtomicInteger;


public class JTO {
    public static void main(String[] args) throws Exception {
        var application = new TApplication(TerminalBuilder.terminal());

        var panel = new Panel();
        var label = new Label(new AttributedString("Number", AttributedStyle.BOLD));
        var numberLabel = new Label(new AttributedString("0", AttributedStyle.BOLD));

        var buttonPlus = new Button(new AttributedString("+", AttributedStyle.DEFAULT.foreground(AttributedStyle.GREEN)));
        var buttonMinus = new Button(new AttributedString("-", AttributedStyle.DEFAULT.foreground(AttributedStyle.RED)));

        var number = new AtomicInteger();

        buttonPlus.setAction(() -> numberLabel.setText(new AttributedString(String.valueOf(number.getAndIncrement()))));
        buttonMinus.setAction(() -> numberLabel.setText(new AttributedString(String.valueOf(number.getAndDecrement()))));
      
        panel.setPosition(new Point(1, 1));
        panel.setSize(new Point(14, 8));

        label.setPosition(new Point(5, 3));
        numberLabel.setPosition(new Point(7, 5));
        
        buttonPlus.setPosition(new Point(11, 12));
        buttonMinus.setPosition(new Point(4, 12));
        
        panel.addComponent(label);
        panel.addComponent(numberLabel);
       
        application.addComponent(panel);
        application.addComponent(buttonPlus);
        application.addComponent(buttonMinus);
        
        var textField = new TextField();
        
        textField.setPosition(new Point(10, 10));
        textField.setSize(new Point(5, 1));
        
        var buttonToggle = new ToggleButton(new AttributedString("Toggle"));

        buttonToggle.setPosition(new Point(11, 14));

        application.addComponent(buttonToggle);

        application.addComponent(textField);
        
        application.run();
    }
}

package org.gershaveut.jto;

import com.googlecode.lanterna.input.InputDecoder;
import com.googlecode.lanterna.input.KeyType;
import org.gershaveut.jto.Component.Component;
import org.gershaveut.jto.Component.Container.Container;
import org.jline.terminal.Terminal;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;
import java.util.stream.Collectors;

public class TApplication extends Container {
    private final Terminal terminal;
    private final Graphics graphics;
   
    public TApplication(Terminal terminal) {
        this.terminal = terminal;
        
        graphics = new Graphics(terminal);
    }
    
    public void run() throws Exception {
        repaint();
        
        terminal.enterRawMode();
        var inputDecoder = new InputDecoder(terminal.reader());
        inputDecoder.addProfile(new TKeyDecodingProfile());
        
        while (true) {
            var keyStroke = inputDecoder.getNextCharacter(true);
            
            var components = getAllVisibleComponents();
            
            if (keyStroke.getKeyType() == KeyType.Tab) {
                var focusableList = components.stream().filter(Component::isFocusable).collect(Collectors.toList());

                if (focusableList.isEmpty()) continue;

                int nextIndex = focusableList.stream()
                        .filter(Component::isFocused)
                        .findFirst()
                        .map(focusableList::indexOf)
                        .map(i -> (i + 1) % focusableList.size())
                        .orElse(0);

                focusableList.get(nextIndex).requestFocus();
            } else {
                components.stream().filter(Component::isFocused).forEach(component -> component.onKeyPressed(keyStroke));
            }
        }
    }
    
    public void requestFocus(Component component) {
        if (!component.isFocusable()) return;
        
        getAllVisibleComponents().forEach(component1 -> {
            if (component1 != component) {
                component1.removeFocus();
            }
        });
        
        repaint();
    }
    
    public void repaint() {
        getAllVisibleComponents().forEach(component -> {
            if (!component.isVisible()) return;
            
            if (component.isFocused()) {
                component.focusPaint(graphics);
            } else {
                component.paint(graphics);
            }
        });

        graphics.paint();
    }
    
    private List<Component> getAllVisibleComponents() {
        var result = new ArrayList<Component>();
        
        Stack<Component> stack = new Stack<>();
        stack.push(this);

        while (!stack.isEmpty()) {
            var component = stack.pop();

            if (component instanceof Container) {
                var container = ((Container) component);
               
                if (!container.isVisible())
                    continue;
                    
                container.getComponents().forEach(stack::push);
            }
            
            result.add(component);
        }

        return result;
    }
}

package org.gershaveut.jto;

import org.gershaveut.jto.Component.Component;
import org.gershaveut.jto.Component.Container.Container;
import org.jline.terminal.Terminal;

import java.util.ArrayList;
import java.util.IdentityHashMap;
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
        var reader = terminal.reader();
        
        while (true) {
            var c = reader.read();
            if (c == -1) return;
            
            var components = getAllComponents();
            
            var key = (char) c;
            
            if (key == 't') {
                var focusableList = components.stream().filter(Component::isFocusable).collect(Collectors.toList());

                if (focusableList.isEmpty()) return;

                int nextIndex = focusableList.stream()
                        .filter(Component::isFocused)
                        .findFirst()
                        .map(focusableList::indexOf)
                        .map(i -> (i + 1) % focusableList.size())
                        .orElse(0);

                focusableList.get(nextIndex).requestFocus();
            } else {
                components.stream().filter(Component::isFocused).forEach(component -> component.onKeyPressed(key));
            }
        }
    }
    
    public void requestFocus(Component component) {
        if (!component.isFocusable()) return;
        
        getAllComponents().forEach(component1 -> {
            if (component1 != component) {
                component1.removeFocus();
            }
        });
        
        repaint();
    }
    
    public void repaint() {
        getAllComponents().forEach(component -> {
            if (component.isFocused()) {
                component.focusPaint(graphics);
            } else {
                component.paint(graphics);
            }
        });

        graphics.paint();
    }
    
    private List<Component> getAllComponents() {
        var result = new ArrayList<Component>();
        
        Stack<Component> stack = new Stack<>();
        stack.push(this);

        while (!stack.isEmpty()) {
            var component = stack.pop();

            if (component instanceof Container) {
                ((Container) component).getComponents().forEach(stack::push);
            }
            
            result.add(component);
        }

        return result;
    }
}

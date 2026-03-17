package org.gershaveut.jto.Component;

import org.gershaveut.jto.Component.Container.Container;
import org.gershaveut.jto.Graphics;
import org.gershaveut.jto.Point;
import org.gershaveut.jto.TApplication;
import org.jline.utils.AttributedStyle;
import org.jspecify.annotations.Nullable;

import java.util.ArrayList;
import java.util.EventListener;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;


public abstract class Component {
    private final List<EventListener> listeners = new ArrayList<>();
    
    private Point position;
    private Point size;
    private boolean visible = true;

    private @Nullable Container parent;

    private boolean focusable;
    private boolean focused;
    
    private AttributedStyle style;
    private AttributedStyle focusStyle = AttributedStyle.DEFAULT.background(AttributedStyle.WHITE).foreground(AttributedStyle.BLACK);
    
    public Component(boolean focusable) {
        this.focusable = focusable;
    }
    
    public void paint(Graphics graphics) {
        graphics.setWriteStyle(style);
    }
    
    public void focusPaint(Graphics graphics) {
        var tempStyle = style;
        style = focusStyle;
        
        paint(graphics);
        
        style = tempStyle;
    }
    
    public void requestRepaint() {
        var application = getTApplication();
       
        if (application != null) {
            application.repaint();
        }
    }

    public Point getPosition() {
        return position;
    }

    public void setPosition(Point position) {
        this.position = position;
    }


    public Point getSize() {
        return size;
    }

    public void setSize(Point size) {
        this.size = size;
    }

    public AttributedStyle getStyle() {
        return style;
    }

    public void setStyle(AttributedStyle style) {
        this.style = style;
    }

    public boolean isFocusable() {
        return focusable;
    }

    public void setFocusable(boolean focusable) {
        this.focusable = focusable;
    }

    public boolean isFocused() {
        return focused;
    }

    public void requestFocus() {
        this.focused = focusable;
        
        if (focused) {
            Objects.requireNonNull(getTApplication()).requestFocus(this);
        }
    }

    private @Nullable TApplication getTApplication() {
        var parent = getParent();

        while (true) {
            if (parent instanceof TApplication) {
                return (TApplication) parent;
            } else if (parent != null) {
                parent = parent.getParent();
            } else {
                return null;
            }
        }
    }

    public void removeFocus() {
        this.focused = false;
    }

    public AttributedStyle getFocusStyle() {
        return focusStyle;
    }

    public void setFocusStyle(AttributedStyle focusStyle) {
        this.focusStyle = focusStyle;
    }

    public @Nullable Container getParent() {
        return parent;
    }

    public void setParent(@Nullable Container parent) {
        this.parent = parent;
    }

    public boolean isVisible() {
        return visible;
    }

    public void setVisible(boolean visible) {
        this.visible = visible;
        requestRepaint();
    }
   
    public <T extends EventListener> List<T> getListeners(Class<T> listenerType) {
       return listeners.stream().filter(listenerType::isInstance).map(listenerType::cast).collect(Collectors.toList());
    }
    
    public void addKeyboardListener(KeyboardListener keyboardListener) {
        listeners.add(keyboardListener);
    }
    
    public List<KeyboardListener> getKeyboardListeners() {
        return getListeners(KeyboardListener.class);
    }
}

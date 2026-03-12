package org.gershaveut.jto.Component.Container;

import org.gershaveut.jto.Component.Component;

import java.util.ArrayList;
import java.util.List;

public class Container extends Component {
    private final List<Component> components = new ArrayList<>();

    public Container() {
        super(false);
    }

    public void addComponent(Component component) {
        component.setParent(this);
        components.add(component);
    }
    
    public List<Component> getComponents() {
        return components;
    }
}

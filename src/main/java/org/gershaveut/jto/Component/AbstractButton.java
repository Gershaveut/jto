package org.gershaveut.jto.Component;


import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;

public abstract class AbstractButton extends Component implements KeyboardListener {
    private ActionListener action;
    
    public AbstractButton() {
        super(true);
        
        this.addKeyboardListener(this);
    }
    
    @Override
    public void onKeyDown(KeyStroke key) {
        if (key.getKeyType() == KeyType.Enter)
            actionPerformed();
    }
    
    public void actionPerformed() {
        if (action != null)
            action.actionPerformed();
    }

    public void setAction(ActionListener action) {
        this.action = action;
    }

    public void onKeyPress(KeyStroke key) {}
    public void onKeyUp(KeyStroke key) {}
}

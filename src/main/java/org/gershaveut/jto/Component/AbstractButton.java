package org.gershaveut.jto.Component;


import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;

public abstract class AbstractButton extends Component {
    private ActionListener action;
    
    public AbstractButton() {
        super(true);
    }
    
    @Override
    public void onKeyPressed(KeyStroke key) {
        if (key.getKeyType() == KeyType.Enter)
            actionPerformed();
    }
    
    public void actionPerformed() {
        action.actionPerformed();
    }

    public void setAction(ActionListener action) {
        this.action = action;
    }
}

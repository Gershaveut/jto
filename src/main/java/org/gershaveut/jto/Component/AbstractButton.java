package org.gershaveut.jto.Component;


public abstract class AbstractButton extends Component {
    private ActionListener action;
    
    public AbstractButton(ActionListener action) {
        super(true);
        
        this.action = action;
    }
    
    @Override
    public void onKeyPressed(char key) {
        if (key == 'e')
            actionPerformed();
    }
    
    public void actionPerformed() {
        action.actionPerformed();
    }

    public void setAction(ActionListener action) {
        this.action = action;
    }
}

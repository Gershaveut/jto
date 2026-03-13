package org.gershaveut.jto.Component;


public abstract class AbstractButton extends Component {
    private ActionListener action;
    
    public AbstractButton() {
        super(true);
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

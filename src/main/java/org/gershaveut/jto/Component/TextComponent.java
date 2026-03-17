package org.gershaveut.jto.Component;

import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;

public abstract class TextComponent extends Component implements KeyboardListener {
    private String text = "";
    
    public TextComponent() {
        super(true);
        
        this.addKeyboardListener(this);
    }

    @Override
    public void onKeyPress(KeyStroke key) {
        if (key.getKeyType() == KeyType.Backspace) {
            if (!text.isEmpty())
                setText(text.substring(0, text.length() - 1)); 
        } else {
            setText(text + key.getCharacter());
        }
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
        requestRepaint();
    }
    
    public String getVisibleText() {
        var size = getSize();
        var max = size.getX() + getSize().getY() - 1;
        
        if (max > text.length()) return text;
        
        return text.substring(text.length() - max);
    }
    
    public void onKeyDown(KeyStroke key) {}
    public void onKeyUp(KeyStroke key) {}
}

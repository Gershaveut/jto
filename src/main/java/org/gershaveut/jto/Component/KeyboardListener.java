package org.gershaveut.jto.Component;

import com.googlecode.lanterna.input.KeyStroke;

import java.util.EventListener;

public interface KeyboardListener extends EventListener {
    void onKeyDown(KeyStroke key);
    void onKeyPress(KeyStroke key);
    void onKeyUp(KeyStroke key);
}

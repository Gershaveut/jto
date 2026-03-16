package org.gershaveut.jto;

import com.googlecode.lanterna.input.*;

import java.util.Collection;


public class TKeyDecodingProfile extends DefaultKeyDecodingProfile {
    @Override
    public Collection<CharacterPattern> getPatterns() {
        var patterns = super.getPatterns();
        
        patterns.add(new BasicCharacterPattern(new KeyStroke(KeyType.Enter), (char) 13));
        
        return patterns;
    } 
}

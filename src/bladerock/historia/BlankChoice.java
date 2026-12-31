package bladerock.historia;

import bladerock.personagens.Character;

public class BlankChoice extends Choice {
    public BlankChoice(String description, Event event) {
        super(description, event);
    }

    public void executeChoice(Character character) {

    }

}

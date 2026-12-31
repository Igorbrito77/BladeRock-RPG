package bladerock.historia;

import bladerock.personagens.Character;
import java.util.Collection;


public class BlankEvent extends Event{
    public BlankEvent(String description, Collection<Choice> choices, TipoFase tipo) {
        super(description, choices, tipo);
    }

    public void applyHistory(Character character) {

    }

}

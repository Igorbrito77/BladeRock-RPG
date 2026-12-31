package bladerock.historia;

import bladerock.personagens.Character;
import java.util.ArrayList;
import java.util.Collection;


public abstract class Event {
    
    private String description;
    private Collection<Choice> choices;
    private TipoFase tipo;
    
    public Event(String description, Collection<Choice> choices, TipoFase tipo) {
        this.description = description;
        this.choices = new ArrayList<>(choices);
        this.tipo = tipo;

    }

    public String history() {
        return this.description;
    }

    public boolean isEndEvent() {
        if(this.choices.isEmpty()) return true;

        return false;
    }

    public Collection<Choice> nextEvents() {
        return this.choices;
    }

    // number é a posição do botão neste evento. A mesma escolha pode aparecer em outro evento, em outra posição.
    public Choice findChoice(int number) {
        int i = 0;
        for(Choice choice:this.choices) {
            if(i == number) return choice;
            i++;
        }

        return null;
    }

    public TipoFase getTipo() {
        return tipo;
    }

    public abstract void applyHistory(Character character);


}

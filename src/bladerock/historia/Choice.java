package bladerock.historia;

import bladerock.personagens.Character;

public abstract class Choice {
    public Choice(String description, Event event) {
        this.event = event;
        this.description = description;
    }

    public String getDescription() {
        return this.description;
    }

    public Event getEvent() {
        return this.event;
    }

    public abstract void executeChoice(Character character);

    private String description;
    private Event event;

  
}

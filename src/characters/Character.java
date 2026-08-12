package characters;

import spells.Spell;

public class Character {

    protected String name;
    protected Spell skilledSpell;

    public Character(String name, Spell skilledSpell) {
        this.name = name;
        this.skilledSpell = skilledSpell;
    }

    public void changeSpell(Spell newSpell) {
        this.skilledSpell = newSpell;
    }

    public void castSpell() {
        if (skilledSpell == null) {
            System.out.println(name + " has no spell assigned.");
        } else {
            System.out.print(name + " casts " + skilledSpell.getName() + ": ");
            skilledSpell.cast();
        }
    }

    public String getName() {
        return name;
    }
}
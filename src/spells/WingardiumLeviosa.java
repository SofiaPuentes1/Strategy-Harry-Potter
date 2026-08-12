package spells;

public class WingardiumLeviosa implements Spell {

    public void cast() {
        System.out.println("The object starts levitating in the air.");
    }

    public String getName() {
        return "Wingardium Leviosa";
    }
}
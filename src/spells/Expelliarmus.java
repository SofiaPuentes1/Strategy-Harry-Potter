package spells;

public class Expelliarmus implements Spell {

    public void cast() {
        System.out.println("The object held by the victim flies out of their hands.");
    }

    public String getName() {
        return "Expelliarmus";
    }
}
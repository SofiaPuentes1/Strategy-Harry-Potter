package spells;

public class ExpectoPatronum implements Spell {

    public void cast() {
        System.out.println("Happy thoughts materialize into a magical guardian to protect against dark magic.");
    }

    public String getName() {
        return "Expecto Patronum";
    }
}
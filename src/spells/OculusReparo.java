package spells;

public class OculusReparo implements Spell {

    public void cast() {
        System.out.println("The damaged glasses are completely repaired.");
    }

    public String getName() {
        return "Oculus Reparo";
    }
}
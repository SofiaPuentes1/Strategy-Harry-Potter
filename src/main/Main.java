package main;

import harrypotter.HarryPotter;
import ronweasley.RonWeasley;
import hermionegranger.HermioneGranger;
import spells.OculusReparo;
import spells.WingardiumLeviosa;
import spells.ExpectoPatronum;

public class Main {

    public static void main(String[] args) {

        HarryPotter harry = new HarryPotter();
        RonWeasley ron = new RonWeasley();
        HermioneGranger hermione = new HermioneGranger();

        System.out.println("Initial spells:");
        harry.castSpell();
        ron.castSpell();
        hermione.castSpell();

        System.out.println("");
        System.out.println("Hermione decides to repair Harry's damaged glasses:");
        hermione.changeSpell(new OculusReparo());
        hermione.castSpell();

        System.out.println("");
        System.out.println("Harry practices Wingardium Leviosa instead:");
        harry.changeSpell(new WingardiumLeviosa());
        harry.castSpell();

        System.out.println("");
        System.out.println("Ron tries Expecto Patronum in a duel:");
        ron.changeSpell(new ExpectoPatronum());
        ron.castSpell();

        System.out.println("");
        System.out.println("Hermione goes back to her original spell:");
        hermione.changeSpell(new WingardiumLeviosa());
        hermione.castSpell();
    }
}
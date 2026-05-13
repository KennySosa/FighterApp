package com.pularsight;

public class Main {
    public static void main(String[] args) {

        System.out.println("=====YOU ARE NOW IN THE TOURNAMENT OF POWER=======");

        // TODO 1: Create a Saiyan object called goku
        Saiyan goku = new Saiyan("Goku", 9001, 100);

        // TODO 2: Create a Fighter object called frieza
        Fighter frieza = new Fighter("Frieza", 8500, 100) {
            @Override
            void specialAblily() {

            }
        };

        // TODO 3: Let Goku attack
        goku.attack(frieza);

        // TODO 4: Let Frieza take damage
        frieza.takeDamage(20);

        // TODO 5: Let Goku transform
        goku.transform();

        // TODO 6: Let Goku attack again after transforming
        goku.attack(frieza);

        // TODO 7: Let Frieza take more damage
        frieza.takeDamage(35);

        // TODO 8: Let Frieza attack
        frieza.attack(goku);

        // TODO 9: Let Goku take damage
        goku.takeDamage(15);

        // TODO 10: Extra Saiyan - Broly
        Saiyan broly = new Saiyan("Broly", 9200, 150);
        broly.attack(frieza);
        broly.transform();

        // TODO 11: Namekian - Piccolo
        Namekian piccolo = new Namekian("Piccolo", 7500, 100);
        piccolo.attack(frieza);
        piccolo.regenerate();

        //Launch the Battle Arena game----------------------------------------------------------------------------------
        BattleArena.launch();
    }
}
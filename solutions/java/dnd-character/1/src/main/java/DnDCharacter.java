import java.util.List;
import java.util.ArrayList;
import java.util.Random;
import java.util.Comparator;
import java.lang.Math;

class DnDCharacter {
    private final int strength;
    private final int dexterity;
    private final int constitution;
    private final int inteligence;
    private final int wisdom;
    private final int charisma;
    private final int hitpoints;

    public DnDCharacter() {
        this.strength = ability(rollDice());
        this.dexterity = ability(rollDice());
        this.constitution = ability(rollDice());
        this.inteligence = ability(rollDice());
        this.wisdom = ability(rollDice());
        this.charisma = ability(rollDice());
        this.hitpoints = 10 + modifier(this.constitution);
    }

    int ability(List<Integer> scores) {
        int sum = 0;

        for(int i = 0; i < 3; i++) {
            sum += scores.get(i);
        }

        return sum; 
    }

    List<Integer> rollDice() {
        List<Integer> rolls = new ArrayList<Integer>();
        Random random = new Random();

        for(int i = 0; i < 4; i++)
            rolls.add(random.nextInt(6) + 1);

        rolls.sort(Comparator.reverseOrder());
        return rolls;
    }

    int modifier(int input) {
        return (int)Math.floor((input - 10) / 2.0);
    }

    int getStrength() {
        return this.strength;
    }

    int getDexterity() {
        return this.dexterity;
    }

    int getConstitution() {
        return this.constitution;
    }

    int getIntelligence() {
        return this.inteligence;
    }

    int getWisdom() {
        return this.wisdom;
    }

    int getCharisma() {
        return this.charisma;
    }

    int getHitpoints() {
        return this.hitpoints;
    }
}

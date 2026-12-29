class Fighter {

    boolean isVulnerable() {
        return true;
    }

    int getDamagePoints(Fighter fighter) {
        return 1;
    }
}

class Warrior extends Fighter {

    boolean isVulnerable() {
        return false;
    }
    
    int getDamagePoints(Fighter fighter) {
        return fighter.isVulnerable()? 10 : 6;
    }

    @Override
    public String toString() {
        return "Fighter is a Warrior";
    }
}

class Wizard extends Fighter {
    private boolean spellPrepared;

    public Wizard() {
        this.spellPrepared = false;
    }

    void prepareSpell() {
        spellPrepared = true;
    }

    boolean isVulnerable() {
        return spellPrepared? false : true;
    }

    int getDamagePoints(Fighter fighter) {
        return spellPrepared? 12 : 3;
    }

    @Override
    public String toString() {
        return "Fighter is a Wizard";
    }
}

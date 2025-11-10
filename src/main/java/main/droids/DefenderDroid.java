package main.droids;

public class SniperDroid extends Droid {

    public SniperDroid(String name) {
        super(name, 75.0, 35.0);
    }

    @Override
    public String attack(Droid target) {
        target.takeDamage(getDamage());
        return String.format("%s стріляє в %s на %.1f dmg", getName(), target.getName(), getDamage());
    }
}

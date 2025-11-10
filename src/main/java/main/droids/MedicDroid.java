package main.droids;

public class HealerDroid extends Droid {

    public HealerDroid(String name) {
        super(name, 60.0, 8.0);
    }

    @Override
    public String attack(Droid target) {
        return basicAttack(target);
    }

    public String heal(Droid ally) {
        if (!ally.isAlive()) {
            return String.format("%s не може вилікувати %s — він повален.", getName(), ally.getName());
        }
        double healAmount = 20.0;
        double before = ally.getHealth();
        double canHeal = Math.min(healAmount, ally.getMaxHealth() - before);
        if (canHeal <= 0) {
            return String.format("%s намагається лікувати %s, але його HP вже повний.", getName(), ally.getName());
        }
        ally.setHealth(before + canHeal);
        return String.format("%s лікує %s на %.1f HP (%.1f -> %.1f)", getName(), ally.getName(), canHeal, before, ally.getHealth());
    }
}

package main.droids;

public class AttackDroid extends Droid {

    public AttackDroid(String name) {
        super(name, 110.0, 30.0);
    }

    @Override
    public String attack(Droid target) {
        return basicAttack(target);
    }
}

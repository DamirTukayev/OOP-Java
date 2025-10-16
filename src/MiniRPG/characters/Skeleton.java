package MiniRPG.characters;

import MiniRPG.attacks.MeleeAttack;

public class Skeleton extends Character {
    public Skeleton(String name) {
        super(name, 25, new MeleeAttack()); // Миньоны имеют мало HP
    }

    @Override
    public void takeDamage(int damage) {
        super.takeDamage(damage);
        if (!isAlive()) {
            notifyObservers(name + " рассыпается в прах!");
        }
    }
}
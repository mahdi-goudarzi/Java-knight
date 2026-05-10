package org.project.item.weapons;

import org.project.entity.Entity;
import org.project.item.Item;

public class Weapon implements Item {
    private int damage;
    private int manaCost;


    public Weapon(int damage, int manaCost) {
        this.damage = damage;
        this.manaCost = manaCost;
    }

    @Override
    public void use(Entity target) {
        target.takeDamage(damage);
    }

    public int getDamage() {
        return damage;
    }

    public int getManaCost() {
        return manaCost;
    }

}

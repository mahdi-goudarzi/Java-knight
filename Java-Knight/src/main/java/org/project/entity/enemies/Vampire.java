package org.project.entity.enemies;

import org.project.entity.Entity;
import org.project.item.armors.EnemyArmor;
import org.project.item.weapons.wood;

public class Vampire extends Enemy{

    public Vampire(){
        super(60 , 25, new wood() , new EnemyArmor());
    }


    @Override
    public void specialAbility(Entity target){
        target.takeDamage(this.weapon.getDamage());
        this.hp += this.weapon.getDamage() /2;
    }

}

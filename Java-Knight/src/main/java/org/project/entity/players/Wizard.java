package org.project.entity.players;

import org.project.entity.Entity;
import org.project.item.armors.leatherArmor;
import org.project.item.weapons.wood;

public class Wizard extends Player{
    public Wizard(String name){
        super(name , 90 , 60 , new wood() , new leatherArmor() , 7 );
    }

    public void specialAbility(Entity target){
        target.takeDamage(weapon.getDamage() + fistDamage);
        this.healHp(30);
    }


}

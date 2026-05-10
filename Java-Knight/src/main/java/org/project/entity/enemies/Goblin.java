package org.project.entity.enemies;

import org.project.entity.Entity;
import org.project.item.armors.EnemyArmor;
import org.project.item.weapons.knife;

public class Goblin extends Enemy {

    public Goblin(){
        super(35 , 25 , new knife() , new EnemyArmor());

    }

    public void specialAbility(Entity target){
        heavyattack(target);
        //sout : crirtal
    }

}

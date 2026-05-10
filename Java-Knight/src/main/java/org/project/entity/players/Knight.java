package org.project.entity.players;


import org.project.entity.Entity;
import org.project.item.armors.KnightArmor;
import org.project.item.weapons.Sword;

public class Knight extends Player {

    public Knight(String name){
        super(name , 50 , 50 , new Sword() , new KnightArmor() ,10);
    }

    @Override
    public void specialAbility(Entity target){
        target.takeDamage(weapon.getDamage() + fistDamage);
        target.falsepossible();
    }


}

package org.project.entity.players;

import org.project.entity.Entity;
import org.project.item.armors.woodenArmor;
import org.project.item.weapons.knife;

public class Assassin extends Player{

    public Assassin(String name){
        super(name , 60 , 80 ,new knife(), new woodenArmor() , 8);
    }

    public void specialAbility(Entity target){
        target.falsepossible();
        // sout : na marei ;
        heavyattack(target);

    }


}

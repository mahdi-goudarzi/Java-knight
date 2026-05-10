package org.project.location;

import org.project.entity.enemies.Enemy;
import org.project.entity.enemies.Goblin;
import org.project.entity.enemies.Skeleton;
import org.project.entity.enemies.Vampire;

import java.util.ArrayList;

public class Location {
    private String name;
    private Enemy enemy;

    public Location(String name) {
        this.name=name;

        int n = (int) (Math.random()) * 3 ;
        if(n==0){
            this.enemy = new Goblin();
        }
        if(n==1){
            this.enemy = new Vampire();
        }
        if(n==2){
            this.enemy = new Skeleton();
        }
    }

}

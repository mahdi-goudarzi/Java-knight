package org.project.entity.enemies;

import org.project.entity.Entity;
import org.project.item.armors.Armor;
import org.project.item.weapons.Weapon;




public abstract class Enemy implements Entity {
    protected Weapon weapon;
    protected Armor armor;
    protected int hp;
    protected int mp;
    protected int maxHp;
    protected int maxMp;
    protected boolean ispossible;
    protected boolean haveKey;
    protected boolean isalive;

    public Enemy(int hp, int mp, Weapon weapon , Armor armor) {
        this.hp = hp;
        this.maxHp=hp;
        this.mp = mp;
        this.maxMp=mp;
        this.weapon = weapon;
        this.armor = armor;
        this.ispossible = true;
        this.isalive=true;
        int n = (int) (Math.random())*2;
        if(n==0){
            haveKey=true;
        }
        else {
            haveKey=false;
        }
    }


    public void lightattack(Entity target){
        target.takeDamage(weapon.getDamage());
    }





    public void takeDamage(int damage) {
        if(!armor.checkBreak()){
            hp -= damage - armor.getDefense();
            armor.use(this);
        }
        else {
            hp -=damage;
        };
    }

    public int getHp() {
        return hp;
    }

    public int getMp() {
        return mp;
    }

    public int getMaxHP(){
        return maxHp;
    }
    public int getMaxMP(){
        return maxMp;
    }

    public Weapon getWeapon() {
        return weapon;
    }
    public Armor getArmor(){return armor;}


    public void falsepossible(){
        ispossible = false;
    }
    public void truepossible(){
        ispossible=true;}
    public boolean getpossible(){
        return ispossible;
    }

    public abstract void specialAbility(Entity target);


    @Override
    public boolean isalive(){
        return isalive;
    }

    @Override

    public void heavyattack(Entity target){
        target.takeDamage(weapon.getDamage());
    }
    public void defend() {}
    public void healHp(int health){}
    public void healMp(int mp){}
    public void fillMana(int mana){}
}



package org.project.entity.players;

import org.project.entity.Entity;
import org.project.item.armors.Armor;
import org.project.item.weapons.Weapon;


public abstract class Player implements Entity {
    protected String name;
    protected Weapon weapon;
    protected Armor armor;
    protected int hp;
    protected int maxHP;
    protected int mp;
    protected int maxMP;
    protected int fistDamage;
    protected boolean isDefending;
    protected boolean isalive;

    public Player(String name, int hp, int mp, Weapon weapon, Armor armor , int fistDamage) {
        this.name = name;
        this.hp = hp;
        this.maxHP=hp;
        this.mp = mp;
        this.maxMP = mp;
        this.weapon = weapon;
        this.armor = armor;
        this.isDefending=false;
        this.fistDamage = fistDamage;
        this.isalive=true;
    }


    @Override
    public void lightattack(Entity target){
        target.takeDamage(fistDamage);
    }

    @Override
    public void heavyattack(Entity target){
        target.takeDamage(weapon.getDamage());
    }

    @Override
    public void defend() {
        isDefending =true;
    }


    @Override
    public void takeDamage(int damage) {

        if(isDefending){
            damage /= 2;
            isDefending = false;
        }
        if(!armor.checkBreak()){
            hp -= damage - armor.getDefense();
            armor.use(this);
        }
        else {
            hp -=damage;
        }

    }

    @Override
    public void healHp(int health) {
        hp += health;
        if (hp > maxHP) {
            hp = maxHP;
        }
    }

    @Override
    public void healMp(int mp) {
        this.mp+= mp;
        if (this.mp > maxMP) {
            this.mp = maxMP;
        }
    }


    @Override
    public void fillMana(int mana) {
        mp += mana;
        if (mp > maxMP) {
            mp = maxMP;
        }
    }

    public abstract void specialAbility(Entity target);


    public String getName() {
        return name;
    }

    public int getHp() {
        return hp;
    }

    @Override
    public int getMaxHP() {
        return maxHP;
    }

    public int getMp() {
        return mp;
    }

    @Override
    public int getMaxMP() {
        return maxMP;
    }

    public Weapon getWeapon() {
        return weapon;
    }


    public Armor getArmor() {
        return armor;
    }

    @Override
    public boolean isalive(){
        return isalive;
    }


    public void falsepossible(){}
    public void truepossible(){}
}

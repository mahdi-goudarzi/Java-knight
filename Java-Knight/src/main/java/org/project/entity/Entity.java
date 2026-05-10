package org.project.entity;

import org.project.item.armors.Armor;

public interface Entity {

    void lightattack(Entity target);
    void heavyattack(Entity target);
    void defend();
    void healHp(int health);
    void healMp(int mp);
    void fillMana(int mana);
    void takeDamage(int damage);
    int getMaxHP();
    int getMaxMP();
    Armor getArmor();
    void falsepossible();
    void truepossible();
    boolean isalive();
    void specialAbility(Entity target);



}

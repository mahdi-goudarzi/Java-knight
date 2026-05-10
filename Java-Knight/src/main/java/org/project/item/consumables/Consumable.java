package org.project.item.consumables;

import org.project.entity.Entity;
import org.project.item.Item;


public abstract class Consumable implements Item {

    public abstract void use(Entity target);

}

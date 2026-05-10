package org.project.item.consumables;

import org.project.entity.Entity;

public class Teriak {

    public void use(Entity target) {
        target.healMp(target.getMaxMP() / 10);
    }

}

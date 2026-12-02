package com.evandev.fieldguide.util;

import net.minecraft.world.entity.Entity;

//? if <26.1 {
import net.minecraft.world.entity.boss.EnderDragonPart;
//?} else {
/*import net.minecraft.world.entity.boss.enderdragon.EnderDragonPart;
*///?}

//? if neoforge {
import net.neoforged.neoforge.entity.PartEntity;
//?} else if forge {
/*import net.minecraftforge.entity.PartEntity;
*///?}

public class EntityParts {

    public static Entity root(Entity entity) {
        if (entity instanceof EnderDragonPart part) return part.parentMob;
        //? if forgelike {
        if (entity instanceof PartEntity<?> part && part.getParent() != null) return part.getParent();
        //?}
        return entity;
    }
}

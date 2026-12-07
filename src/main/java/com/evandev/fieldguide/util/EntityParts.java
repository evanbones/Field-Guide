package com.evandev.fieldguide.util;

import net.minecraft.world.entity.Entity;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.reflect.Method;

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

    private static final ClassValue<MethodHandle> PARENT_GETTERS = new ClassValue<>() {
        @Override
        protected MethodHandle computeValue(Class<?> type) {
            try {
                Method method = type.getMethod("getParent");
                if (!Entity.class.isAssignableFrom(method.getReturnType())) return null;
                return MethodHandles.publicLookup().unreflect(method);
            } catch (ReflectiveOperationException | SecurityException e) {
                return null;
            }
        }
    };

    public static Entity root(Entity entity) {
        if (entity instanceof EnderDragonPart part) return part.parentMob;
        //? if forgelike {
        if (entity instanceof PartEntity<?> part && part.getParent() != null) return part.getParent();
        //?}
        MethodHandle getter = PARENT_GETTERS.get(entity.getClass());
        if (getter != null) {
            try {
                if ((Object) getter.invoke(entity) instanceof Entity parent) return parent;
            } catch (Throwable ignored) {
            }
        }
        return entity;
    }
}

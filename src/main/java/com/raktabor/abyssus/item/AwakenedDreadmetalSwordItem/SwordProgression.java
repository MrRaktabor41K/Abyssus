
package com.raktabor.abyssus.item.AwakenedDreadmetalSwordItem;

import com.raktabor.abyssus.component.ModDataComponents;

import net.minecraft.world.item.ItemStack;

public final class SwordProgression {

    private SwordProgression() {}

    public static int getLevel(ItemStack stack) {
        return stack.getOrDefault(ModDataComponents.SWORD_LEVEL.get(), SwordConfig.START_LEVEL);
    }


    public static int getXP(ItemStack stack) {
        return stack.getOrDefault(ModDataComponents.SWORD_XP.get(), SwordConfig.START_XP);
    }


    public static int getRequiredXP(int level) {
        return SwordConfig.BASE_REQUIRED_XP + (level - 1) * SwordConfig.XP_PER_LEVEL;
    }


    public static int getRemainingXP(ItemStack stack) {

        int level = getLevel(stack);

        if (level >= SwordConfig.MAX_LEVEL) {
            return 0;
        }

        return Math.max(0, getRequiredXP(level) - getXP(stack));
    }


    public static void addXP(ItemStack stack, int amount) {

        if (!(stack.getItem() instanceof AwakenedDreadmetalSwordItem)) {
            return;
        }

        if (amount <= 0) {
            return;
        }

        int level = getLevel(stack);

        if (level >= SwordConfig.MAX_LEVEL) {
            return;
        }

        int xp = getXP(stack) + amount;

        while (level < SwordConfig.MAX_LEVEL) {

            int requiredXP = getRequiredXP(level);

            if (xp < requiredXP) {
                break;
            }

            xp -= requiredXP;
            level++;
        }


        stack.set(ModDataComponents.SWORD_LEVEL.get(), level);


        stack.set(ModDataComponents.SWORD_XP.get(), level >= SwordConfig.MAX_LEVEL ? 0 : xp);
    }


    public static void setLevel(ItemStack stack, int newLevel) {

        if (!(stack.getItem() instanceof AwakenedDreadmetalSwordItem)) {
            return;
        }

        newLevel = Math.max(SwordConfig.START_LEVEL, Math.min(newLevel, SwordConfig.MAX_LEVEL)
        );

        stack.set(ModDataComponents.SWORD_LEVEL.get(), newLevel);

        stack.set( ModDataComponents.SWORD_XP.get(), 0);
    }
}

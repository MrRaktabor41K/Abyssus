package com.raktabor.abyssus.item;

import com.raktabor.abyssus.util.ModTags;

import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraftforge.common.ForgeTier;

public class ModToolTiers {
        public static final Tier DREADMETAL = new ForgeTier(2500, 9, 5f, 15,
            ModTags.Blocks.NEEDS_DREADMETAL_TOOL, () -> Ingredient.of(ModItems.DREADMETAL_INGOT.get()),
            ModTags.Blocks.INCORRECT_FOR_DREADMETAL_TOOL);
}

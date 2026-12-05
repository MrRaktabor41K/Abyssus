package com.raktabor.abyssus.util;

import com.raktabor.abyssus.Abyssus;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;


public class ModTags {
    public static class Blocks {
        public static final TagKey<Block> NEEDS_DREADMETAL_TOOL = createTag("needs_dreadmetal_tool");
        public static final TagKey<Block> INCORRECT_FOR_DREADMETAL_TOOL = createTag("incorrect_for_dreadmetal_tool");

        private static TagKey<Block> createTag(String name) {
            return BlockTags.create(ResourceLocation.fromNamespaceAndPath(Abyssus.MOD_ID, name));
        }
    }

    public static class Items {

        public static final TagKey<Item> ARTIFACTS =
                TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(Abyssus.MOD_ID, "artifacts"));


        private static TagKey<Item> createTag(String name) {
            return ItemTags.create(ResourceLocation.fromNamespaceAndPath(Abyssus.MOD_ID, name));
        }
    }
}
package com.raktabor.abyssus.datagen;

import java.util.concurrent.CompletableFuture;

import org.jetbrains.annotations.Nullable;

import com.raktabor.abyssus.Abyssus;
import com.raktabor.abyssus.item.ModItems;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.data.ExistingFileHelper;

public class ModItemTagGenerator extends ItemTagsProvider {

    public ModItemTagGenerator(PackOutput pOutput, CompletableFuture<HolderLookup.Provider> pLookupProvider,
            CompletableFuture<TagLookup<Block>> pBlockTags,
            @Nullable ExistingFileHelper existingFileHelper) {
        super(pOutput, pLookupProvider, pBlockTags, Abyssus.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider pProvider) {

        tag(ItemTags.PICKAXES)
                .add(ModItems.DREADMETAL_PICKAXE.get());

        tag(ItemTags.SWORDS)
                .add(ModItems.DREADMETAL_SWORD.get());

        tag(ItemTags.SWORDS)
                .add(ModItems.AWAKENED_DREADMETAL_SWORD.get());

        tag(ItemTags.SHOVELS)
                .add(ModItems.DREADMETAL_SHOVEL.get());

        tag(ItemTags.AXES)
                .add(ModItems.DREADMETAL_AXE.get());

        tag(ItemTags.HOES)
                .add(ModItems.DREADMETAL_HOE.get());



        tag(ItemTags.HEAD_ARMOR)
                .add(ModItems.DREADMETAL_HELMET.get());

        tag(ItemTags.CHEST_ARMOR)
                .add(ModItems.DREADMETAL_CHESTPLATE.get());

        tag(ItemTags.LEG_ARMOR)
                .add(ModItems.DREADMETAL_LEGGINGS.get());

        tag(ItemTags.FOOT_ARMOR)
                .add(ModItems.DREADMETAL_BOOTS.get());


    }
    
}

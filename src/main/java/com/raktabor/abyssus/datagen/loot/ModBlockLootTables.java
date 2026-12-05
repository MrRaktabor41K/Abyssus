package com.raktabor.abyssus.datagen.loot;

import java.rmi.registry.Registry;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

import com.raktabor.abyssus.block.ModBlocks;
import com.raktabor.abyssus.item.ModItems;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.loot.BlockLootSubProvider;

import net.minecraft.world.flag.FeatureFlags;

import net.minecraft.world.level.block.Block;

import net.minecraftforge.registries.RegistryObject;

public class ModBlockLootTables extends BlockLootSubProvider {
    public ModBlockLootTables(HolderLookup.Provider registries) {
    super(Set.of(), FeatureFlags.REGISTRY.allFlags(), new HashMap<>(), registries);
}

    

    @Override
    protected void generate() {
        this.dropSelf(ModBlocks.DREADMETAL_BLOCK.get());
        this.dropSelf(ModBlocks.RAW_DREADMETAL_BLOCK.get());


        this.add(ModBlocks.DREADMETAL_ORE.get(), 
        block -> createOreDrop(ModBlocks.DREADMETAL_ORE.get(), ModItems.RAW_DREADMETAL.get()));
        
        this.add(ModBlocks.DEEPSLATE_DREADMETAL_ORE.get(), 
        block -> createOreDrop(ModBlocks.DEEPSLATE_DREADMETAL_ORE.get(), ModItems.RAW_DREADMETAL.get()));

        this.add(ModBlocks.SHARD_ORE.get(), 
        block -> createOreDrop(ModBlocks.SHARD_ORE.get(), ModItems.SHARD.get()));
        
        this.add(ModBlocks.DEEPSLATE_SHARD_ORE.get(), 
        block -> createOreDrop(ModBlocks.DEEPSLATE_SHARD_ORE.get(), ModItems.SHARD.get()));
    }


    @Override
    protected Iterable<Block> getKnownBlocks() {
        return ModBlocks.BLOCKS.getEntries().stream()
                .map(RegistryObject<Block>::get)
                .toList();
    }
}

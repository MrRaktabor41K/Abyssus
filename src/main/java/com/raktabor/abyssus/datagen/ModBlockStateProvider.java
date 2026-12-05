package com.raktabor.abyssus.datagen;

import java.rmi.registry.Registry;

import com.raktabor.abyssus.Abyssus;
import com.raktabor.abyssus.block.ModBlocks;

import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;

public class ModBlockStateProvider extends BlockStateProvider{

    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, Abyssus.MOD_ID, exFileHelper);

    }

    @Override
    protected void registerStatesAndModels() {
        blockWithItem(ModBlocks.DEEPSLATE_DREADMETAL_ORE);
        blockWithItem(ModBlocks.DREADMETAL_ORE);
        blockWithItem(ModBlocks.DEEPSLATE_SHARD_ORE);
        blockWithItem(ModBlocks.SHARD_ORE);

        blockWithItem(ModBlocks.DREADMETAL_BLOCK);
        blockWithItem(ModBlocks.RAW_DREADMETAL_BLOCK);
    }


    private void blockWithItem(RegistryObject<Block>  blockRegistryObject) {
        simpleBlockWithItem(blockRegistryObject.get(), cubeAll(blockRegistryObject.get()));
    }
    
}

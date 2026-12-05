package com.raktabor.abyssus.datagen;

import java.util.concurrent.CompletableFuture;

import org.jetbrains.annotations.Nullable;

import com.raktabor.abyssus.Abyssus;
import com.raktabor.abyssus.block.ModBlocks;
import com.raktabor.abyssus.util.ModTags;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.BlockTags;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;

public class ModBlockTagGenerator extends BlockTagsProvider {

    public ModBlockTagGenerator(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, Abyssus.MOD_ID, existingFileHelper);

    }

    @Override
    protected void addTags(HolderLookup.Provider pProvider) {


        this.tag(BlockTags.MINEABLE_WITH_PICKAXE)
            .add(ModBlocks.DEEPSLATE_DREADMETAL_ORE.get(),
                ModBlocks.DREADMETAL_ORE.get(),
                ModBlocks.DEEPSLATE_SHARD_ORE.get(),
                ModBlocks.SHARD_ORE.get(),
                ModBlocks.DREADMETAL_BLOCK.get(),
                ModBlocks.RAW_DREADMETAL_BLOCK.get()
        );


        this.tag(BlockTags.NEEDS_DIAMOND_TOOL)
            .add(ModBlocks.DEEPSLATE_DREADMETAL_ORE.get(),
                ModBlocks.DREADMETAL_ORE.get(),
                ModBlocks.DEEPSLATE_SHARD_ORE.get(),
                ModBlocks.SHARD_ORE.get(),
                ModBlocks.DREADMETAL_BLOCK.get(),
                ModBlocks.RAW_DREADMETAL_BLOCK.get()
        );


        this.tag(ModTags.Blocks.NEEDS_DREADMETAL_TOOL)
                .addTag(BlockTags.NEEDS_DIAMOND_TOOL);

        this.tag(ModTags.Blocks.INCORRECT_FOR_DREADMETAL_TOOL)
                .addTag(BlockTags.INCORRECT_FOR_IRON_TOOL)
                .remove(ModTags.Blocks.NEEDS_DREADMETAL_TOOL);


    }
    
}

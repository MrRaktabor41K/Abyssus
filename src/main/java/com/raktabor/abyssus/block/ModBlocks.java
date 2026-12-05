package com.raktabor.abyssus.block;

import java.util.function.Supplier;

import com.raktabor.abyssus.Abyssus;
import com.raktabor.abyssus.item.ModItems;
import net.minecraft.world.item.Item;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;

public class ModBlocks {

    public static final DeferredRegister<Block> BLOCKS = 
        DeferredRegister.create(ForgeRegistries.BLOCKS, Abyssus.MOD_ID);



    public static final RegistryObject<Block> DREADMETAL_ORE = 
    registerBlock("dreadmetal_ore", () -> new Block(BlockBehaviour.Properties.of()
        .strength(3f).requiresCorrectToolForDrops().sound(SoundType.STONE)


    ));

    public static final RegistryObject<Block> DEEPSLATE_DREADMETAL_ORE = 
    registerBlock("deepslate_dreadmetal_ore", () -> new Block(BlockBehaviour.Properties.of()
        .strength(3f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE)

    ));


    public static final RegistryObject<Block> SHARD_ORE = 
    registerBlock("shard_ore", () -> new Block(BlockBehaviour.Properties.of()
        .strength(3f).requiresCorrectToolForDrops().sound(SoundType.STONE)


    ));

    public static final RegistryObject<Block> DEEPSLATE_SHARD_ORE = 
    registerBlock("deepslate_shard_ore", () -> new Block(BlockBehaviour.Properties.of()
        .strength(3f).requiresCorrectToolForDrops().sound(SoundType.DEEPSLATE)

    ));

    public static final RegistryObject<Block> DREADMETAL_BLOCK = 
    registerBlock("dreadmetal_block", () -> new Block(BlockBehaviour.Properties.of()
        .strength(3f).requiresCorrectToolForDrops().sound(SoundType.METAL)

    ));

    public static final RegistryObject<Block> RAW_DREADMETAL_BLOCK = 
    registerBlock("raw_dreadmetal_block", () -> new Block(BlockBehaviour.Properties.of()
        .strength(3f).requiresCorrectToolForDrops().sound(SoundType.METAL)

    ));




    private static <T extends Block> RegistryObject<T> registerBlock(String name, Supplier<T> block) {
        RegistryObject<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    
    public static <T extends Block> void registerBlockItem(String name, RegistryObject<T> block) {
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
    }

}

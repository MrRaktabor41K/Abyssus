package com.raktabor.abyssus;


import com.raktabor.abyssus.item.ModItems;
import com.raktabor.abyssus.block.ModBlocks;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeModeTab {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS = 
        DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Abyssus.MOD_ID);



    public static final RegistryObject<CreativeModeTab> ABYSSUS_MOD_ITEMS = CREATIVE_MODE_TABS.register("abyssus_items_tab",
        ()-> CreativeModeTab.builder().icon(() -> new ItemStack(ModItems.DREADMETAL_INGOT.get()))
        .title(Component.translatable("creativetab.abyssus.items"))
        .displayItems((itemDisplayParameters, output) -> {
            output.accept(ModItems.CORE.get());
            output.accept(ModItems.FLESH.get());
            output.accept(ModItems.SHARD.get());
            output.accept(ModItems.SOUL.get());
            output.accept(ModItems.DREADMETAL_INGOT.get());
            output.accept(ModItems.RAW_DREADMETAL.get());
            output.accept(ModBlocks.DREADMETAL_ORE.get());
            output.accept(ModBlocks.DEEPSLATE_DREADMETAL_ORE.get());
            output.accept(ModBlocks.SHARD_ORE.get());
            output.accept(ModBlocks.DEEPSLATE_SHARD_ORE.get());
            output.accept(ModBlocks.DREADMETAL_BLOCK.get());
            output.accept(ModBlocks.RAW_DREADMETAL_BLOCK.get());
            
            output.accept(ModItems.AWAKENED_DREADMETAL_SWORD.get());

            output.accept(ModItems.DREADMETAL_SWORD.get());
            output.accept(ModItems.DREADMETAL_PICKAXE.get());
            output.accept(ModItems.DREADMETAL_SHOVEL.get());
            output.accept(ModItems.DREADMETAL_AXE.get());
            output.accept(ModItems.DREADMETAL_HOE.get());

            output.accept(ModItems.DREADMETAL_HELMET.get());
            output.accept(ModItems.DREADMETAL_CHESTPLATE.get());
            output.accept(ModItems.DREADMETAL_LEGGINGS.get());
            output.accept(ModItems.DREADMETAL_BOOTS.get());




        } ).build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
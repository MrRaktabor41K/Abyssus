package com.raktabor.abyssus.datagen;

import com.raktabor.abyssus.Abyssus;
import com.raktabor.abyssus.item.ModItems;

import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraftforge.client.model.generators.ItemModelBuilder;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;

public class ModItemModelProvider extends ItemModelProvider {

    public ModItemModelProvider(PackOutput output,  ExistingFileHelper existingFileHelper) {
        super(output, Abyssus.MOD_ID, existingFileHelper);

    }

    @Override
    protected void registerModels() {

        simpleItem(ModItems.CORE);
        simpleItem(ModItems.FLESH);
        simpleItem(ModItems.SHARD);
        simpleItem(ModItems.SOUL);
        simpleItem(ModItems.DREADMETAL_INGOT);
        simpleItem(ModItems.RAW_DREADMETAL);

        handheldItem(ModItems.DREADMETAL_SWORD);
        handheldItem(ModItems.DREADMETAL_PICKAXE);
        handheldItem(ModItems.DREADMETAL_SHOVEL);
        handheldItem(ModItems.DREADMETAL_AXE);
        handheldItem(ModItems.DREADMETAL_HOE);

        simpleItem(ModItems.DREADMETAL_HELMET);
        simpleItem(ModItems.DREADMETAL_CHESTPLATE);
        simpleItem(ModItems.DREADMETAL_LEGGINGS);
        simpleItem(ModItems.DREADMETAL_BOOTS);

        handheldItem(ModItems.AWAKENED_DREADMETAL_SWORD);


        simpleItem(ModItems.FLIGHT_ARTIFACT);



    }
    
    private ItemModelBuilder simpleItem(RegistryObject<Item> item) {
        return withExistingParent(item.getId().getPath(),
                ResourceLocation.fromNamespaceAndPath("minecraft", "item/generated"))
                .texture("layer0",
                        ResourceLocation.fromNamespaceAndPath(Abyssus.MOD_ID, "item/" + item.getId().getPath()));
    }


    private ItemModelBuilder handheldItem(RegistryObject<Item> item) {
        return withExistingParent(item.getId().getPath(),
                ResourceLocation.parse("item/handheld")).texture("layer0",
                ResourceLocation.fromNamespaceAndPath(Abyssus.MOD_ID,"item/" + item.getId().getPath()));
    }
    
}

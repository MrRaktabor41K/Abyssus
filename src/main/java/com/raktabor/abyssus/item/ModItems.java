package com.raktabor.abyssus.item;

import com.raktabor.abyssus.Abyssus;
import com.raktabor.abyssus.component.ModDataComponents;
import com.raktabor.abyssus.item.AwakenedDreadmetalSwordItem.AwakenedDreadmetalSwordItem;

import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.HoeItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.ShovelItem;
import net.minecraft.world.item.SwordItem;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public  class ModItems {

    public static final DeferredRegister<Item> ITEMS = 
        DeferredRegister.create(ForgeRegistries.ITEMS, Abyssus.MOD_ID);

    public static final RegistryObject<Item> DREADMETAL_INGOT = 
        ITEMS.register("dreadmetal_ingot", ()-> new Item(new Item.Properties()
        .stacksTo(64)

    ));

    public static final RegistryObject<Item> SOUL = 
        ITEMS.register("soul", ()-> new Item(new Item.Properties()
        .stacksTo(16)
        
    ));

    public static final RegistryObject<Item> CORE = 
        ITEMS.register("core", ()-> new Item(new Item.Properties()
        .stacksTo(16)
        
    ));

    public static final RegistryObject<Item> FLESH = 
        ITEMS.register("flesh", ()-> new Item(new Item.Properties()
        .stacksTo(64)
        
    ));

    public static final RegistryObject<Item> SHARD = 
        ITEMS.register("shard", ()-> new Item(new Item.Properties()
        .stacksTo(16)
        
    ));

    public static final RegistryObject<Item> RAW_DREADMETAL = 
        ITEMS.register("raw_dreadmetal", ()-> new Item(new Item.Properties()
        .stacksTo(64)

    ));



    public static final RegistryObject<Item> DREADMETAL_HELMET = ITEMS.register("dreadmetal_helmet",
            () -> new ArmorItem(ModArmorMaterials.DREADMETAL_ARMOR_MATERIAL, ArmorItem.Type.HELMET,
                    new Item.Properties().durability(ArmorItem.Type.HELMET.getDurability(18))));
    public static final RegistryObject<Item> DREADMETAL_CHESTPLATE = ITEMS.register("dreadmetal_chestplate",
            () -> new ArmorItem(ModArmorMaterials.DREADMETAL_ARMOR_MATERIAL, ArmorItem.Type.CHESTPLATE,
                    new Item.Properties().durability(ArmorItem.Type.CHESTPLATE.getDurability(18))));
    public static final RegistryObject<Item> DREADMETAL_LEGGINGS = ITEMS.register("dreadmetal_leggings",
            () -> new ArmorItem(ModArmorMaterials.DREADMETAL_ARMOR_MATERIAL, ArmorItem.Type.LEGGINGS,
                    new Item.Properties().durability(ArmorItem.Type.LEGGINGS.getDurability(18))));
    public static final RegistryObject<Item> DREADMETAL_BOOTS = ITEMS.register("dreadmetal_boots",
            () -> new ArmorItem(ModArmorMaterials.DREADMETAL_ARMOR_MATERIAL, ArmorItem.Type.BOOTS,
                    new Item.Properties().durability(ArmorItem.Type.BOOTS.getDurability(18))));



    public static final RegistryObject<Item> DREADMETAL_SWORD = ITEMS.register("dreadmetal_sword",
            () -> new SwordItem(ModToolTiers.DREADMETAL, new Item.Properties()
                    .attributes(SwordItem.createAttributes(ModToolTiers.DREADMETAL, 8, -1.6f))));

    public static final RegistryObject<Item> DREADMETAL_PICKAXE = ITEMS.register("dreadmetal_pickaxe",
            () -> new PickaxeItem(ModToolTiers.DREADMETAL, new Item.Properties()
                    .attributes(PickaxeItem.createAttributes(ModToolTiers.DREADMETAL, 6	, -1.2f))));

    public static final RegistryObject<Item> DREADMETAL_SHOVEL = ITEMS.register("dreadmetal_shovel",
            () -> new ShovelItem(ModToolTiers.DREADMETAL, new Item.Properties()
                    .attributes(ShovelItem.createAttributes(ModToolTiers.DREADMETAL, 5.5f, -1.0f))));

    public static final RegistryObject<Item> DREADMETAL_AXE = ITEMS.register("dreadmetal_axe",
            () -> new AxeItem(ModToolTiers.DREADMETAL, new Item.Properties()
                    .attributes(AxeItem.createAttributes(ModToolTiers.DREADMETAL, 10, -1.0f))));

        public static final RegistryObject<Item> DREADMETAL_HOE = ITEMS.register("dreadmetal_hoe",
            () -> new HoeItem(ModToolTiers.DREADMETAL, new Item.Properties()
                    .attributes(HoeItem.createAttributes(ModToolTiers.DREADMETAL, 1, -4.0f))));


        public static final RegistryObject<Item> AWAKENED_DREADMETAL_SWORD = ITEMS.register("awakened_dreadmetal_sword",
            () -> new AwakenedDreadmetalSwordItem(new Item.Properties()
                                .durability(2031)
                                .component(ModDataComponents.SWORD_LEVEL.get(), 1)
                                .component(ModDataComponents.SWORD_XP.get(), 0)));


        public static final RegistryObject<Item> FLIGHT_ARTIFACT = ITEMS.register("flight_artifact",
                        () -> new Item(new Item.Properties().stacksTo(1)));

    public static final String DREADMETAL = null;

}

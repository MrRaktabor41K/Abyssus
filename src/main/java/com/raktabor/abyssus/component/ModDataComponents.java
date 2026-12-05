
package com.raktabor.abyssus.component;

import com.raktabor.abyssus.Abyssus;

import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.codec.ByteBufCodecs;

import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.component.ItemAttributeModifiers;

import com.mojang.serialization.Codec;

public class ModDataComponents {

    public static final DeferredRegister<DataComponentType<?>> COMPONENTS =
            DeferredRegister.create(
                    Registries.DATA_COMPONENT_TYPE,
                    Abyssus.MOD_ID
            );

    // Уровень меча
    public static final RegistryObject<DataComponentType<Integer>> SWORD_LEVEL =
            COMPONENTS.register("sword_level", () ->
                    DataComponentType.<Integer>builder()
                            .persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT)
                            .build()
            );

    // Опыт меча
    public static final RegistryObject<DataComponentType<Integer>> SWORD_XP =
            COMPONENTS.register("sword_xp", () ->
                    DataComponentType.<Integer>builder()
                            .persistent(Codec.INT)
                            .networkSynchronized(ByteBufCodecs.VAR_INT)
                            .build()
            );

    public static void register(net.minecraftforge.eventbus.api.IEventBus eventBus) {
        COMPONENTS.register(eventBus);
    }
}

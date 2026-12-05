package com.raktabor.abyssus.datagen;

import com.raktabor.abyssus.Abyssus;
import com.raktabor.abyssus.worldgen.ModConfiguredFeatures;
import com.raktabor.abyssus.worldgen.ModPlacedFeatures;
import com.raktabor.abyssus.worldgen.ModBiomeModifiers;

import net.minecraft.core.HolderLookup;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;

import net.minecraftforge.common.data.DatapackBuiltinEntriesProvider;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

public class ModWorldGenProvider {

    public static DatapackBuiltinEntriesProvider create(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {

        RegistrySetBuilder builder = new RegistrySetBuilder()

                .add(
                        Registries.CONFIGURED_FEATURE,
                        ModConfiguredFeatures::bootstrap
                )

                .add(
                        Registries.PLACED_FEATURE,
                        ModPlacedFeatures::bootstrap
                )

                .add(
                        ForgeRegistries.Keys.BIOME_MODIFIERS,
                        ModBiomeModifiers::bootstrap
                );

        return new DatapackBuiltinEntriesProvider(output, registries, builder, Set.of(Abyssus.MOD_ID));
    }
}
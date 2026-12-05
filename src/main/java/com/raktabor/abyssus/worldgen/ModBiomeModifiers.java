package com.raktabor.abyssus.worldgen;

import com.raktabor.abyssus.Abyssus;

import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

import net.minecraftforge.common.world.BiomeModifier;
import net.minecraftforge.common.world.ForgeBiomeModifiers;
import net.minecraftforge.registries.ForgeRegistries;

public class ModBiomeModifiers {

    public static final ResourceKey<BiomeModifier> ORES =
        ResourceKey.create(ForgeRegistries.Keys.BIOME_MODIFIERS, ResourceLocation.fromNamespaceAndPath(Abyssus.MOD_ID, "add_ores"));


    public static void bootstrap(BootstrapContext<BiomeModifier> context) {

        var biomes = context.lookup(Registries.BIOME);

        var placedFeatures = context.lookup(Registries.PLACED_FEATURE);


        context.register(ORES, new ForgeBiomeModifiers.AddFeaturesBiomeModifier(


            biomes.getOrThrow(net.minecraft.tags.BiomeTags.IS_OVERWORLD),


                        HolderSet.direct(
                            placedFeatures.getOrThrow(ModPlacedFeatures.SHARD_ORE),
                            placedFeatures.getOrThrow(ModPlacedFeatures.DEEPSLATE_SHARD_ORE),
                            placedFeatures.getOrThrow(ModPlacedFeatures.DREADMETAL_ORE),
                            placedFeatures.getOrThrow(ModPlacedFeatures.DEEPSLATE_DREADMETAL_ORE)
                        ),


                        GenerationStep.Decoration.UNDERGROUND_ORES
                )
        );
    }
}
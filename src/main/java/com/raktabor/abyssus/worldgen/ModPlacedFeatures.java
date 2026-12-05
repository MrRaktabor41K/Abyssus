package com.raktabor.abyssus.worldgen;

import com.raktabor.abyssus.Abyssus;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.placement.BiomeFilter;
import net.minecraft.world.level.levelgen.placement.CountPlacement;
import net.minecraft.world.level.levelgen.placement.HeightRangePlacement;
import net.minecraft.world.level.levelgen.placement.InSquarePlacement;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;

import java.util.List;

public class ModPlacedFeatures {



    public static final ResourceKey<PlacedFeature> SHARD_ORE =
            ResourceKey.create(Registries.PLACED_FEATURE, ResourceLocation.fromNamespaceAndPath(Abyssus.MOD_ID, "shard_ore"));

    public static final ResourceKey<PlacedFeature> DEEPSLATE_SHARD_ORE =
            ResourceKey.create(Registries.PLACED_FEATURE, ResourceLocation.fromNamespaceAndPath(Abyssus.MOD_ID, "deepslate_shard_ore"));

    public static final ResourceKey<PlacedFeature> DREADMETAL_ORE =
            ResourceKey.create(Registries.PLACED_FEATURE, ResourceLocation.fromNamespaceAndPath(Abyssus.MOD_ID, "dreadmetal_ore"));

    public static final ResourceKey<PlacedFeature> DEEPSLATE_DREADMETAL_ORE =
            ResourceKey.create(Registries.PLACED_FEATURE, ResourceLocation.fromNamespaceAndPath(Abyssus.MOD_ID, "deepslate_dreadmetal_ore"));


    public static void bootstrap(BootstrapContext<PlacedFeature> context) {

        HolderGetter<ConfiguredFeature<?, ?>> configuredFeatures =
                context.lookup(Registries.CONFIGURED_FEATURE);

        Holder<ConfiguredFeature<?, ?>> shardOre =
                configuredFeatures.getOrThrow(ModConfiguredFeatures.SHARD_ORE);

        Holder<ConfiguredFeature<?, ?>> deepslateShardOre =
                configuredFeatures.getOrThrow(ModConfiguredFeatures.DEEPSLATE_SHARD_ORE);

        Holder<ConfiguredFeature<?, ?>> dreadmetalOre =
                configuredFeatures.getOrThrow(ModConfiguredFeatures.DREADMETAL_ORE);

        Holder<ConfiguredFeature<?, ?>> deepslateDreadmetalOre =
                configuredFeatures.getOrThrow(ModConfiguredFeatures.DEEPSLATE_DREADMETAL_ORE);




        register(context,
                SHARD_ORE,
                shardOre,
                CountPlacement.of(8),
                InSquarePlacement.spread(),
                HeightRangePlacement.triangle(
                        VerticalAnchor.absolute(-16),
                        VerticalAnchor.absolute(64)
                ),
                BiomeFilter.biome()
        );




        register(
                context,
                DEEPSLATE_SHARD_ORE,
                deepslateShardOre,
                CountPlacement.of(8),
                InSquarePlacement.spread(),
                HeightRangePlacement.triangle(
                        VerticalAnchor.absolute(-48),
                        VerticalAnchor.absolute(16)
                ),
                BiomeFilter.biome()
        );



        register(context,
                DREADMETAL_ORE,
                dreadmetalOre,
                CountPlacement.of(8),
                InSquarePlacement.spread(),
                HeightRangePlacement.triangle(
                        VerticalAnchor.absolute(-16),
                        VerticalAnchor.absolute(64)
                ),
                BiomeFilter.biome()
        );




        register(
                context,
                DEEPSLATE_DREADMETAL_ORE,
                deepslateDreadmetalOre,
                CountPlacement.of(8),
                InSquarePlacement.spread(),
                HeightRangePlacement.triangle(
                        VerticalAnchor.absolute(-48),
                        VerticalAnchor.absolute(16)
                ),
                BiomeFilter.biome()
        );
    }




    private static void register(
            BootstrapContext<PlacedFeature> context,
            ResourceKey<PlacedFeature> key,
            Holder<ConfiguredFeature<?, ?>> feature,
            net.minecraft.world.level.levelgen.placement.PlacementModifier... modifiers) {

        context.register(key, new PlacedFeature(feature, List.of(modifiers)));
    }
}
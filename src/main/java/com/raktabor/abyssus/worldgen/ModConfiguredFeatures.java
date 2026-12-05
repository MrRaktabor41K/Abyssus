package com.raktabor.abyssus.worldgen;

import java.util.List;

import com.raktabor.abyssus.Abyssus;
import com.raktabor.abyssus.block.ModBlocks;

import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;

public class ModConfiguredFeatures {



    public static final ResourceKey<ConfiguredFeature<?, ?>> SHARD_ORE =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(Abyssus.MOD_ID, "shard_ore"));

    public static final ResourceKey<ConfiguredFeature<?, ?>> DEEPSLATE_SHARD_ORE =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(Abyssus.MOD_ID, "deepslate_shard_ore"));

    public static final ResourceKey<ConfiguredFeature<?, ?>> DREADMETAL_ORE =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(Abyssus.MOD_ID, "dreadmetal_ore"));

    public static final ResourceKey<ConfiguredFeature<?, ?>> DEEPSLATE_DREADMETAL_ORE =
            ResourceKey.create(Registries.CONFIGURED_FEATURE, ResourceLocation.fromNamespaceAndPath(Abyssus.MOD_ID, "deepslate_dreadmetal_ore"));           


    public static void bootstrap(BootstrapContext<ConfiguredFeature<?, ?>> context) {


        RuleTest stoneReplaceables = new TagMatchTest(BlockTags.STONE_ORE_REPLACEABLES);

        RuleTest deepslateReplaceables = new TagMatchTest(BlockTags.DEEPSLATE_ORE_REPLACEABLES);




        List<OreConfiguration.TargetBlockState> shardTargets = List.of(
                OreConfiguration.target(stoneReplaceables, ModBlocks.SHARD_ORE.get().defaultBlockState()));

        register(context, SHARD_ORE, new OreConfiguration(shardTargets, 6));




        List<OreConfiguration.TargetBlockState> deepslateShardTargets = List.of(
                OreConfiguration.target(deepslateReplaceables, ModBlocks.DEEPSLATE_SHARD_ORE.get().defaultBlockState()));

        register(context, DEEPSLATE_SHARD_ORE, new OreConfiguration(deepslateShardTargets, 6));



        List<OreConfiguration.TargetBlockState> dreadmetalTargets = List.of(
                OreConfiguration.target(stoneReplaceables, ModBlocks.DREADMETAL_ORE.get().defaultBlockState()));

        register(context, DREADMETAL_ORE, new OreConfiguration(dreadmetalTargets, 6));




        List<OreConfiguration.TargetBlockState> deepslateDreadmetalTargets = List.of(
                OreConfiguration.target(deepslateReplaceables, ModBlocks.DEEPSLATE_DREADMETAL_ORE.get().defaultBlockState()));

        register(context, DEEPSLATE_DREADMETAL_ORE, new OreConfiguration(deepslateDreadmetalTargets, 6));
    }




    private static void register(BootstrapContext<ConfiguredFeature<?, ?>> context, ResourceKey<ConfiguredFeature<?, ?>> key, OreConfiguration configuration) {

        context.register(key, new ConfiguredFeature<>(Feature.ORE, configuration));
    }
}
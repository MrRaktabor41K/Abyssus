package com.raktabor.abyssus.datagen;
import com.raktabor.abyssus.Abyssus;
import com.raktabor.abyssus.block.ModBlocks;
import com.raktabor.abyssus.item.ModItems;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.data.recipes.SimpleCookingRecipeBuilder;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.AbstractCookingRecipe;
import net.minecraft.world.item.crafting.BlastingRecipe;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.SmeltingRecipe;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.common.crafting.conditions.IConditionBuilder;

import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ModRecipeProvider extends RecipeProvider implements IConditionBuilder {

    private static final List<ItemLike> DREADMETAL_ORES = List.of(ModItems.RAW_DREADMETAL.get(),
            ModBlocks.DEEPSLATE_DREADMETAL_ORE.get(), 
            ModBlocks.DREADMETAL_ORE.get());


    public ModRecipeProvider(
            PackOutput output,
            CompletableFuture<HolderLookup.Provider> registries
    ) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput output) {
        oreSmelting(output, DREADMETAL_ORES, RecipeCategory.MISC, ModItems.DREADMETAL_INGOT.get(), 0.25f, 200, "misc" );
        oreBlasting(output, DREADMETAL_ORES, RecipeCategory.MISC, ModItems.DREADMETAL_INGOT.get(), 0.25f, 100, "misc" );

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.RAW_DREADMETAL_BLOCK.get())
            .pattern("DDD")
            .pattern("DDD")
            .pattern("DDD")
            .define('D', ModItems.RAW_DREADMETAL.get())
            .unlockedBy(getHasName(ModItems.RAW_DREADMETAL.get()),has(ModItems.RAW_DREADMETAL.get()))
            .save(output);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModBlocks.DREADMETAL_BLOCK.get())
            .pattern("DDD")
            .pattern("DDD")
            .pattern("DDD")
            .define('D', ModItems.DREADMETAL_INGOT.get())
            .unlockedBy(getHasName(ModItems.DREADMETAL_INGOT.get()),has(ModItems.DREADMETAL_INGOT.get()))
            .save(output);




        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.RAW_DREADMETAL.get(), 9)
            .requires(ModBlocks.RAW_DREADMETAL_BLOCK.get())
            .unlockedBy(getHasName(ModBlocks.RAW_DREADMETAL_BLOCK.get()), has(ModBlocks.RAW_DREADMETAL_BLOCK.get()))
            .save(output);


        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.DREADMETAL_INGOT.get(), 9)
            .requires(ModBlocks.DREADMETAL_BLOCK.get())
            .unlockedBy(getHasName(ModBlocks.DREADMETAL_BLOCK.get()), has(ModBlocks.DREADMETAL_BLOCK.get()))
            .save(output);
    }




















    protected static void oreSmelting(
        RecipeOutput pRecipeOutput, List<ItemLike> pIngredients, RecipeCategory pCategory, ItemLike pResult, float pExperience, int pCookingTime, String pGroup
    ) {
        oreCooking(pRecipeOutput, RecipeSerializer.SMELTING_RECIPE, SmeltingRecipe::new, pIngredients, pCategory, pResult, pExperience, pCookingTime, pGroup, "_from_smelting");
    }

    protected static void oreBlasting(
        RecipeOutput pRecipeOutput, List<ItemLike> pIngredients, RecipeCategory pCategory, ItemLike pResult, float pExperience, int pCookingTime, String pGroup
    ) {
        oreCooking(pRecipeOutput, RecipeSerializer.BLASTING_RECIPE, BlastingRecipe::new, pIngredients, pCategory, pResult, pExperience, pCookingTime, pGroup, "_from_blasting");
    }

    private static <T extends AbstractCookingRecipe> void oreCooking(
        RecipeOutput pRecipeOutput,
        RecipeSerializer<T> pSerializer,
        AbstractCookingRecipe.Factory<T> pRecipeFactory,
        List<ItemLike> pIngredients,
        RecipeCategory pCategory,
        ItemLike pResult,
        float pExperience,
        int pCookingTime,
        String pGroup,
        String pSuffix
    ) {
        for (ItemLike itemlike : pIngredients) {
            SimpleCookingRecipeBuilder.generic(Ingredient.of(itemlike), pCategory, pResult, pExperience, pCookingTime, pSerializer, pRecipeFactory)
                .group(pGroup)
                .unlockedBy(getHasName(itemlike), has(itemlike))
                .save(pRecipeOutput, Abyssus.MOD_ID + ":" + getItemName(pResult) + pSuffix + "_" + getItemName(itemlike));
        }
    }
}
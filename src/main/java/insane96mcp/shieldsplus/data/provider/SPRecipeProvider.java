package insane96mcp.shieldsplus.data.provider;

import insane96mcp.shieldsplus.ShieldsPlus;
import insane96mcp.shieldsplus.setup.SPItems;
import insane96mcp.shieldsplus.world.item.crafting.SPShieldDecorationRecipe;
import net.minecraft.advancements.Criterion;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.*;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;

import java.util.concurrent.CompletableFuture;

/**
 * The Iron Shield recipe is in {@link VanillaShieldOverrideProviders}, while the Copper Shield is not craftable by default
 */
public class SPRecipeProvider extends RecipeProvider {

    public SPRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    @Override
    protected void buildRecipes(RecipeOutput recipeOutput) {
        shield(recipeOutput, SPItems.WOODEN_SHIELD.get(), Ingredient.of(ItemTags.PLANKS), "has_planks", has(ItemTags.PLANKS));
        shield(recipeOutput, SPItems.STONE_SHIELD.get(), Ingredient.of(Items.COBBLESTONE), "has_cobblestone", has(ItemTags.STONE_TOOL_MATERIALS));
        shield(recipeOutput, SPItems.GOLDEN_SHIELD.get(), Ingredient.of(Items.GOLD_INGOT), "has_gold", has(Items.GOLD_INGOT));
        shield(recipeOutput, SPItems.DIAMOND_SHIELD.get(), Ingredient.of(Items.DIAMOND), "has_diamond", has(Items.DIAMOND));

        SmithingTransformRecipeBuilder.smithing(
                        Ingredient.of(Items.NETHERITE_UPGRADE_SMITHING_TEMPLATE),
                        Ingredient.of(SPItems.DIAMOND_SHIELD.get()),
                        Ingredient.of(Items.NETHERITE_INGOT),
                        RecipeCategory.COMBAT,
                        SPItems.NETHERITE_SHIELD.get())
                .unlocks("has_netherite", has(Items.NETHERITE_INGOT))
                .save(recipeOutput, SPItems.NETHERITE_SHIELD.getId());

        SpecialRecipeBuilder.special(SPShieldDecorationRecipe::new)
                .save(recipeOutput, ShieldsPlus.id("shield_decoration"));
    }

    private static void shield(RecipeOutput recipeOutput, ItemLike shield, Ingredient material, String criterionName, Criterion<?> criterion) {
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, shield)
                .pattern(" M ")
                .pattern("MBM")
                .pattern(" M ")
                .define('M', material)
                .define('B', ItemTags.LOGS)
                .unlockedBy(criterionName, criterion)
                .save(recipeOutput);
    }
}

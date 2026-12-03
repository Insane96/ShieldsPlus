package insane96mcp.shieldsplus.data.provider;

import insane96mcp.insanelib.data.lootmodifier.ReplaceLootModifier;
import insane96mcp.insanelib.setup.ILTags;
import insane96mcp.shieldsplus.ShieldsPlus;
import insane96mcp.shieldsplus.setup.SPItems;
import net.minecraft.DetectedVersion;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.metadata.PackMetadataGenerator;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.metadata.pack.PackMetadataSection;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.ShapedRecipe;
import net.minecraft.world.item.crafting.ShapedRecipePattern;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.common.data.GlobalLootModifierProvider;

import javax.annotation.Nullable;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.CompletableFuture;

/**
 * Providers for the {@code vanilla_shield_override} integrated pack, which replaces the vanilla shield with the mod's Iron Shield
 */
public class VanillaShieldOverrideProviders {

    public static void addProviders(DataGenerator.PackGenerator pack, CompletableFuture<HolderLookup.Provider> lookupProvider, ExistingFileHelper existingFileHelper) {
        pack.addProvider(output -> new PackMetadataGenerator(output)
                .add(PackMetadataSection.TYPE, new PackMetadataSection(
                        Component.literal("Overrides the vanilla shield recipe to give the mod's Iron Shield."),
                        DetectedVersion.BUILT_IN.getPackVersion(PackType.SERVER_DATA),
                        Optional.empty())));
        pack.addProvider(output -> new ItemTagOverrides(output, lookupProvider, existingFileHelper));
        pack.addProvider(output -> new RecipeOverrides(output, lookupProvider));
        pack.addProvider(output -> new LootModifiers(output, lookupProvider));
    }

    private static class ItemTagOverrides extends ItemTagsProvider {
        private ItemTagOverrides(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, @Nullable ExistingFileHelper existingFileHelper) {
            super(output, lookupProvider, CompletableFuture.completedFuture(TagLookup.empty()), ShieldsPlus.MOD_ID, existingFileHelper);
        }

        @Override
        protected void addTags(HolderLookup.Provider provider) {
            tag(ILTags.Items.CREATIVE_REMOVAL).add(Items.SHIELD);
        }
    }

    private static class RecipeOverrides extends RecipeProvider {
        private RecipeOverrides(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
            super(output, registries);
        }

        @Override
        protected void buildRecipes(RecipeOutput recipeOutput) {
            ShapedRecipePattern pattern = ShapedRecipePattern.of(
                    Map.of('I', Ingredient.of(Items.IRON_INGOT), 'S', Ingredient.of(ItemTags.LOGS)),
                    " I ",
                    "ISI",
                    " I ");
            //Not using ShapedRecipeBuilder as it also generates the advancement, but vanilla's one already unlocks this recipe
            recipeOutput.accept(
                    ResourceLocation.withDefaultNamespace("shield"),
                    new ShapedRecipe("", CraftingBookCategory.EQUIPMENT, pattern, new ItemStack(SPItems.IRON_SHIELD.get())),
                    null);
        }
    }

    private static class LootModifiers extends GlobalLootModifierProvider {
        private LootModifiers(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
            super(output, registries, ShieldsPlus.MOD_ID);
        }

        @Override
        protected void start() {
            add("replace_vanilla_shield", new ReplaceLootModifier.Builder(Items.SHIELD, SPItems.IRON_SHIELD.get()).keepDurability().build());
        }
    }
}

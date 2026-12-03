package insane96mcp.shieldsplus.data.provider;

import insane96mcp.insanelib.setup.ILTags;
import insane96mcp.shieldsplus.ShieldsPlus;
import insane96mcp.shieldsplus.module.SPFeature;
import insane96mcp.shieldsplus.setup.SPEnchantments;
import insane96mcp.shieldsplus.setup.SPItems;
import insane96mcp.shieldsplus.world.item.SPShieldItem;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantment;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.registries.DeferredHolder;

import javax.annotation.Nullable;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class SPItemTagProvider extends ItemTagsProvider {

    /** Items that can get the mod's enchantments and runes */
    public static final TagKey<Item> SHIELDS_ENCHANTABLE = TagKey.create(Registries.ITEM, ShieldsPlus.id("enchantable/shields"));
    /** Items that can get Thorns, used by the mod's override of the vanilla enchantment */
    public static final TagKey<Item> THORNS_ENCHANTABLE = TagKey.create(Registries.ITEM, ResourceLocation.withDefaultNamespace("enchantable/thorns"));

    /** Enchantments that have a rune of their own with the same id. Ablaze uses Rune Enchanting's Flame instead */
    private static final List<ResourceKey<Enchantment>> ENCHANTMENTS_WITH_RUNE = List.of(
            SPEnchantments.RECOIL,
            SPEnchantments.REINFORCED,
            SPEnchantments.AEGIS,
            SPEnchantments.LIGHTWEIGHT,
            SPEnchantments.FAST_RECOVERY,
            SPEnchantments.CELESTIAL_GUARDIAN
    );

    public SPItemTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, String modId, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, CompletableFuture.completedFuture(TagLookup.empty()), modId, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(SHIELDS_ENCHANTABLE).add(Items.SHIELD);
        for (DeferredHolder<Item, SPShieldItem> shield : SPItems.SHIELDS) {
            tag(SHIELDS_ENCHANTABLE).add(shield.get());
            tag(ItemTags.DURABILITY_ENCHANTABLE).add(shield.get());
        }
        tag(THORNS_ENCHANTABLE).addTag(ItemTags.ARMOR_ENCHANTABLE).addTag(SHIELDS_ENCHANTABLE);

        //Empty by default, for data packs
        tag(SPFeature.REQUIRE_TWO_HANDS_ITEM_TAG);

        tag(ILTags.Items.EQUIPMENT_WOODEN).add(SPItems.WOODEN_SHIELD.get());
        tag(ILTags.Items.EQUIPMENT_STONE).add(SPItems.STONE_SHIELD.get());
        tag(ILTags.Items.EQUIPMENT_COPPER).add(SPItems.COPPER_SHIELD.get());
        tag(ILTags.Items.EQUIPMENT_IRON).add(SPItems.IRON_SHIELD.get());
        tag(ILTags.Items.EQUIPMENT_GOLDEN).add(SPItems.GOLDEN_SHIELD.get());
        tag(ILTags.Items.EQUIPMENT_DIAMOND).add(SPItems.DIAMOND_SHIELD.get());
        tag(ILTags.Items.EQUIPMENT_NETHERITE).add(SPItems.NETHERITE_SHIELD.get());

        for (ResourceKey<Enchantment> enchantment : ENCHANTMENTS_WITH_RUNE)
            tag(runeApplicableTo(enchantment.location())).addTag(SHIELDS_ENCHANTABLE);
        tag(runeApplicableTo(ResourceLocation.fromNamespaceAndPath("runeenchanting", "flame"))).addTag(SHIELDS_ENCHANTABLE);
        tag(runeApplicableTo(ResourceLocation.fromNamespaceAndPath("runeenchanting", "thorns"))).addTag(SHIELDS_ENCHANTABLE);
    }

    private static TagKey<Item> runeApplicableTo(ResourceLocation rune) {
        return TagKey.create(Registries.ITEM, rune.withPrefix("rune_applicable_to/"));
    }

    @Override
    public String getName() {
        return "Shields+ Item Tags";
    }
}

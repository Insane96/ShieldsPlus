package insane96mcp.shieldsplus.data.provider;

import insane96mcp.shieldsplus.ShieldsPlus;
import insane96mcp.shieldsplus.setup.SPEnchantments;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.EnchantmentTagsProvider;
import net.minecraft.tags.EnchantmentTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.enchantment.Enchantment;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import javax.annotation.Nullable;
import java.util.concurrent.CompletableFuture;

public class SPEnchantmentTagProvider extends EnchantmentTagsProvider {

    public static final TagKey<Enchantment> SHIELD_MITIGATION_EXCLUSIVE = TagKey.create(Registries.ENCHANTMENT, ShieldsPlus.id("exclusive_set/shield_mitigation"));

    public SPEnchantmentTagProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, String modId, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, modId, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        tag(EnchantmentTags.NON_TREASURE)
                .add(SPEnchantments.RECOIL, SPEnchantments.REINFORCED, SPEnchantments.AEGIS, SPEnchantments.ABLAZE, SPEnchantments.LIGHTWEIGHT, SPEnchantments.FAST_RECOVERY);
        tag(SHIELD_MITIGATION_EXCLUSIVE)
                .add(SPEnchantments.REINFORCED, SPEnchantments.AEGIS);
    }

    @Override
    public String getName() {
        return "Shields+ Enchantment Tags";
    }
}

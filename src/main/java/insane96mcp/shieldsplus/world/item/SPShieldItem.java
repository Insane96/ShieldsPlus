package insane96mcp.shieldsplus.world.item;

import insane96mcp.insanelib.InsaneLib;
import insane96mcp.shieldsplus.ShieldsPlus;
import insane96mcp.shieldsplus.module.SPFeature;
import insane96mcp.shieldsplus.render.ShieldBlockEntityWithoutLevelRenderer;
import insane96mcp.shieldsplus.setup.SPDataComponents;
import insane96mcp.shieldsplus.setup.client.ClientMaterials;
import insane96mcp.shieldsplus.world.item.enchantment.ReinforcedEnchantmentEffect;
import net.minecraft.ChatFormatting;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.Sheets;
import net.minecraft.client.resources.model.Material;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ShieldItem;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.enchantment.Enchantment;
import net.neoforged.neoforge.client.extensions.common.IClientItemExtensions;

import java.util.List;
import java.util.function.Consumer;

public class SPShieldItem extends ShieldItem {
    public static final String DAMAGE_BLOCKED = ShieldsPlus.lang("damage_blocked");

    public final Ingredient repairIngredient;
    public ClientMaterials clientMaterials;

    public SPShieldItem(Properties properties, float damageBlocked, Ingredient repairIngredient) {
        super(properties.component(SPDataComponents.BLOCKED_DAMAGE.get(), damageBlocked));
        this.repairIngredient = repairIngredient;
    }

    @Override
    public boolean isValidRepairItem(ItemStack toRepair, ItemStack repair) {
        return this.repairIngredient.test(repair);
    }

    public static float getBlockedDamage(ItemStack stack) {
        if (!SPFeature.shieldBlockFixedDamageAmount)
            return Float.MAX_VALUE;
        return stack.getOrDefault(SPDataComponents.BLOCKED_DAMAGE, 4f);
    }

    /**
     * Lowering the shield puts it on a short cooldown, so it can't be spammed to parry every hit.
     * Skipped if the shield is already on cooldown (e.g. disabled by an axe or after attacking while crouch blocking).
     */
    @Override
    public void onStopUsing(ItemStack stack, LivingEntity entity, int count) {
        if (SPFeature.lowerShieldCooldown <= 0
                || !(entity instanceof Player player)
                || player.getCooldowns().isOnCooldown(stack.getItem()))
            return;
        player.getCooldowns().addCooldown(stack.getItem(), (int) (SPFeature.lowerShieldCooldown * 20));
    }

    //TODO
    /*@Override
    public int getEnchantmentValue(ItemStack stack) {
        return this.material.enchantmentValue;
    }*/

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
        if (SPFeature.shieldBlockFixedDamageAmount) {
            float blockedDamage = getBlockedDamage(stack);
            HolderLookup.Provider registries = context.registries();
            if (registries != null) {
                HolderLookup.RegistryLookup<Enchantment> enchantmentLookup = registries.lookupOrThrow(Registries.ENCHANTMENT);
                blockedDamage = ReinforcedEnchantmentEffect.increaseDamageBlocked(stack, blockedDamage, enchantmentLookup);
            }
            tooltipComponents.add(Component.translatable(DAMAGE_BLOCKED, InsaneLib.ONE_DECIMAL_FORMATTER.format(blockedDamage)).withStyle(ChatFormatting.BLUE));
        }
    }

    @Override
    public void initializeClient(Consumer<IClientItemExtensions> consumer) {
        consumer.accept(new IClientItemExtensions() {
            @Override
            public BlockEntityWithoutLevelRenderer getCustomRenderer() {
                return ShieldBlockEntityWithoutLevelRenderer.instance;
            }
        });
    }

    public void tryCacheClientMaterials() {
        if (this.clientMaterials == null) {
            ResourceLocation key = BuiltInRegistries.ITEM.getKey(this);
            this.clientMaterials = new ClientMaterials(
                new Material(Sheets.SHIELD_SHEET, ResourceLocation.fromNamespaceAndPath(key.getNamespace(), "entity/shield/" + key.getPath() + "_nopattern")),
                new Material(Sheets.SHIELD_SHEET, ResourceLocation.fromNamespaceAndPath(key.getNamespace(), "entity/shield/" + key.getPath()))
            );
        }
    }

    public Material getClientMaterial(boolean hasBanner) {
        tryCacheClientMaterials();
        return hasBanner ? this.clientMaterials.patternMaterial() : this.clientMaterials.noPatternMaterial();
    }
}

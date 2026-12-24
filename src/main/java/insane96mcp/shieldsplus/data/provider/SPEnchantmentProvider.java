package insane96mcp.shieldsplus.data.provider;

import insane96mcp.shieldsplus.setup.SPEnchantments;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderSet;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstrapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.EquipmentSlotGroup;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.enchantment.*;
import net.minecraft.world.item.enchantment.effects.AllOf;
import net.minecraft.world.item.enchantment.effects.DamageEntity;
import net.minecraft.world.item.enchantment.effects.DamageItem;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.providers.number.EnchantmentLevelProvider;

public class SPEnchantmentProvider {

    public static void bootstrap(BootstrapContext<Enchantment> context) {
        HolderGetter<Item> items = context.lookup(Registries.ITEM);
        HolderGetter<DamageType> damageTypes = context.lookup(Registries.DAMAGE_TYPE);
        HolderSet<Item> shields = items.getOrThrow(SPItemTagProvider.SHIELDS_ENCHANTABLE);
        HolderSet<Enchantment> mitigationExclusive = context.lookup(Registries.ENCHANTMENT).getOrThrow(SPEnchantmentTagProvider.SHIELD_MITIGATION_EXCLUSIVE);

        register(context, SPEnchantments.RECOIL, Enchantment.enchantment(Enchantment.definition(
                shields, 5, 2, Enchantment.dynamicCost(12, 20), Enchantment.dynamicCost(37, 20), 2, EquipmentSlotGroup.HAND)));
        register(context, SPEnchantments.ABLAZE, Enchantment.enchantment(Enchantment.definition(
                shields, 5, 2, Enchantment.dynamicCost(12, 20), Enchantment.dynamicCost(37, 20), 2, EquipmentSlotGroup.HAND)));
        register(context, SPEnchantments.REINFORCED, Enchantment.enchantment(Enchantment.definition(
                shields, 10, 5, Enchantment.dynamicCost(4, 8), Enchantment.dynamicCost(19, 8), 1, EquipmentSlotGroup.HAND))
                .exclusiveWith(mitigationExclusive));
        register(context, SPEnchantments.AEGIS, Enchantment.enchantment(Enchantment.definition(
                shields, 10, 5, Enchantment.dynamicCost(4, 8), Enchantment.dynamicCost(19, 8), 1, EquipmentSlotGroup.HAND))
                .exclusiveWith(mitigationExclusive));
        register(context, SPEnchantments.LIGHTWEIGHT, Enchantment.enchantment(Enchantment.definition(
                shields, 2, 1, Enchantment.constantCost(22), Enchantment.constantCost(44), 4, EquipmentSlotGroup.HAND)));
        register(context, SPEnchantments.FAST_RECOVERY, Enchantment.enchantment(Enchantment.definition(
                shields, 2, 1, Enchantment.constantCost(22), Enchantment.constantCost(44), 4, EquipmentSlotGroup.HAND)));
        register(context, SPEnchantments.CELESTIAL_GUARDIAN, Enchantment.enchantment(Enchantment.definition(
                shields, 1, 1, Enchantment.constantCost(25), Enchantment.constantCost(75), 8, EquipmentSlotGroup.HAND)));

        //Same as vanilla, but with its own supported items tag and working only in armor slots. On shields it's handled by ThornsEnchantmentEffect
        register(context, Enchantments.THORNS, Enchantment.enchantment(Enchantment.definition(
                        items.getOrThrow(SPItemTagProvider.THORNS_ENCHANTABLE), items.getOrThrow(ItemTags.CHEST_ARMOR_ENCHANTABLE),
                        1, 3, Enchantment.dynamicCost(10, 20), Enchantment.dynamicCost(60, 20), 8, EquipmentSlotGroup.ARMOR))
                .withEffect(
                        EnchantmentEffectComponents.POST_ATTACK,
                        EnchantmentTarget.VICTIM,
                        EnchantmentTarget.ATTACKER,
                        AllOf.entityEffects(
                                new DamageEntity(LevelBasedValue.constant(1f), LevelBasedValue.constant(5f), damageTypes.getOrThrow(DamageTypes.THORNS)),
                                new DamageItem(LevelBasedValue.constant(2f))
                        ),
                        LootItemRandomChanceCondition.randomChance(EnchantmentLevelProvider.forEnchantmentLevel(LevelBasedValue.perLevel(0.15f)))
                ));
    }

    private static void register(BootstrapContext<Enchantment> context, ResourceKey<Enchantment> key, Enchantment.Builder builder) {
        context.register(key, builder.build(key.location()));
    }
}

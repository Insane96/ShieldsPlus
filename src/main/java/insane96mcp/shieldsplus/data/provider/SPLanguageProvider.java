package insane96mcp.shieldsplus.data.provider;

import insane96mcp.shieldsplus.ShieldsPlus;
import insane96mcp.shieldsplus.setup.SPEnchantments;
import insane96mcp.shieldsplus.setup.SPItems;
import insane96mcp.shieldsplus.world.item.SPShieldItem;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.item.enchantment.Enchantment;
import net.neoforged.neoforge.common.data.LanguageProvider;
import org.apache.commons.lang3.StringUtils;

import java.util.Arrays;
import java.util.stream.Collectors;

public class SPLanguageProvider extends LanguageProvider {

    public SPLanguageProvider(PackOutput output) {
        super(output, ShieldsPlus.MOD_ID, "en_us");
    }

    @Override
    protected void addTranslations() {
        for (var shield : SPItems.SHIELDS)
            addShield(shield.get(), toName(shield.getId().getPath()));

        add(SPShieldItem.DAMAGE_BLOCKED, "%s damage blocked");
        add(SPShieldItem.BLOCKING_TIME, "%ss lifted");
        add(SPShieldItem.COOLDOWN, "%ss cooldown");

        addEnchantment(SPEnchantments.RECOIL, "Recoil", "Increases knockback when blocking");
        addEnchantment(SPEnchantments.REINFORCED, "Reinforced", "Increases damage blocked");
        addEnchantment(SPEnchantments.AEGIS, "Aegis", "Reduces damage taken that passes the shield");
        addEnchantment(SPEnchantments.ABLAZE, "Ablaze", "Sets attackers on fire");
        addEnchantment(SPEnchantments.LIGHTWEIGHT, "Lightweight", "Reduces slowdown when blocking");
        addEnchantment(SPEnchantments.FAST_RECOVERY, "Fast Recovery", "Reduces cooldown");
        add("enchantment.shieldsplus.perfect_parry", "Perfect Parry");
        add("enchantment.shieldsplus.perfect_parry.desc", "Blocking at the same time as taking damage completely negates the damage and stuns the attacker");
        addEnchantment(SPEnchantments.CELESTIAL_GUARDIAN, "Celestial Guardian", "Getting killed while blocking will give an absorption effect and keep you alive");

        addRune("recoil", "Recoil", "Increases knockback when blocking");
        add("rune.shieldsplus.recoil.info", "Entity knockback: +%s, Projectile knockback: x%s");
        addRune("reinforced", "Reinforced", "Increases damage blocked");
        add("rune.shieldsplus.reinforced.info", "Damage blocked: +%s%%");
        addRune("aegis", "Aegis", "Reduces damage taken that passes the shield");
        add("rune.shieldsplus.aegis.info", "Damage reduction: %s%%");
        add("rune.shieldsplus.flame.shield_info", "When blocking, sets attackers on fire: %ss");
        addRune("lightweight", "Lightweight", "Reduces slowdown when blocking");
        add("rune.shieldsplus.lightweight.info", "Movement speed: +%s%%");
        addRune("fast_recovery", "Fast Recovery", "Reduces cooldown");
        add("rune.shieldsplus.fast_recovery.info", "Cooldown reduction: %s%%");
        addRune("celestial_guardian", "Celestial Guardian", "Getting killed while blocking will give an absorption effect and keep you alive");

        add(SPSoundDefinitionsProvider.CELESTIAL_GUARDIAN_SUBTITLE, "Celestial Guardian activates");

        add(SPEmiInfoProvider.SHIELDS, "Shields block a fixed amount of damage per hit, shown in their tooltip, and the rest goes through. They only block attacks from the front, and Axes disable them for a moment.");
        add(SPEmiInfoProvider.SHIELDS_COOLDOWN, "A shield can stay lifted only for a limited time, then it goes on cooldown, longer the more it was lifted. Raising it right before being hit is a parry, which blocks more damage.");
        add(SPEmiInfoProvider.SHIELDS_CROUCH, "With a shield in the off hand, crouch to block. You can attack while crouch blocking, but each attack puts the shield on cooldown for a moment.");
    }

    /** Shields with a banner have the banner's color appended to the translation key */
    private void addShield(SPShieldItem shield, String name) {
        add(shield, name);
        for (DyeColor color : DyeColor.values())
            add(shield.getDescriptionId() + "." + color.getName(), toName(color.getName()) + " " + name);
    }

    private void addEnchantment(ResourceKey<Enchantment> enchantment, String name, String description) {
        String key = enchantment.location().toLanguageKey("enchantment");
        add(key, name);
        add(key + ".desc", description);
    }

    private void addRune(String id, String name, String description) {
        String key = ShieldsPlus.id(id).toLanguageKey("rune");
        add(key, name);
        add(key + ".description", description);
    }

    /** light_blue -> Light Blue */
    private static String toName(String id) {
        return Arrays.stream(id.split("_")).map(StringUtils::capitalize).collect(Collectors.joining(" "));
    }
}

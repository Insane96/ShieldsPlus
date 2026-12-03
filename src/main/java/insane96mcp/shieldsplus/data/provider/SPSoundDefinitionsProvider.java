package insane96mcp.shieldsplus.data.provider;

import insane96mcp.shieldsplus.ShieldsPlus;
import insane96mcp.shieldsplus.setup.SPSoundEvents;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.common.data.SoundDefinitionsProvider;

public class SPSoundDefinitionsProvider extends SoundDefinitionsProvider {
    public static final String CELESTIAL_GUARDIAN_SUBTITLE = ShieldsPlus.lang("subtitle.celestial_guardian");

    public SPSoundDefinitionsProvider(PackOutput output, ExistingFileHelper helper) {
        super(output, ShieldsPlus.MOD_ID, helper);
    }

    @Override
    public void registerSounds() {
        add(SPSoundEvents.CELESTIAL_GUARDIAN, definition()
                .subtitle(CELESTIAL_GUARDIAN_SUBTITLE)
                .with(sound(SPSoundEvents.CELESTIAL_GUARDIAN.getId())));
    }
}

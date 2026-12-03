package insane96mcp.shieldsplus.data.provider;

import insane96mcp.shieldsplus.ShieldsPlus;
import insane96mcp.shieldsplus.setup.SPItems;
import net.minecraft.client.renderer.block.model.BlockModel;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.ItemDisplayContext;
import net.neoforged.neoforge.client.model.generators.ItemModelBuilder;
import net.neoforged.neoforge.client.model.generators.ItemModelProvider;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

/**
 * Shields are rendered by {@link insane96mcp.shieldsplus.render.ShieldBlockEntityWithoutLevelRenderer}, the models only
 * hold the transforms, so all the shields share the Wooden Shield's ones
 */
public class SPItemModelProvider extends ItemModelProvider {

    public SPItemModelProvider(PackOutput output, ExistingFileHelper existingFileHelper) {
        super(output, ShieldsPlus.MOD_ID, existingFileHelper);
    }

    @Override
    protected void registerModels() {
        ItemModelBuilder blocking = shieldBase("wooden_shield_blocking")
                .transforms()
                .transform(ItemDisplayContext.THIRD_PERSON_RIGHT_HAND).rotation(45, 135, 0).translation(3.51f, 11, -2).scale(1).end()
                .transform(ItemDisplayContext.THIRD_PERSON_LEFT_HAND).rotation(45, 135, 0).translation(13.51f, 3, 5).scale(1).end()
                .transform(ItemDisplayContext.FIRST_PERSON_RIGHT_HAND).rotation(0, 180, -5).translation(-15, 5, -11).scale(1.25f).end()
                .transform(ItemDisplayContext.FIRST_PERSON_LEFT_HAND).rotation(0, 180, -5).translation(5, 5, -11).scale(1.25f).end()
                .transform(ItemDisplayContext.GUI).rotation(15, -25, -5).translation(2, 3, 0).scale(0.65f).end()
                .end();

        ItemModelBuilder wooden = shieldBase("wooden_shield")
                .transforms()
                .transform(ItemDisplayContext.THIRD_PERSON_RIGHT_HAND).rotation(0, 90, 0).translation(10, 6, -4).scale(1).end()
                .transform(ItemDisplayContext.THIRD_PERSON_LEFT_HAND).rotation(0, 90, 0).translation(10, 6, 12).scale(1).end()
                .transform(ItemDisplayContext.FIRST_PERSON_RIGHT_HAND).rotation(0, 180, 5).translation(-10, 2, -10).scale(1.25f).end()
                .transform(ItemDisplayContext.FIRST_PERSON_LEFT_HAND).rotation(0, 180, 5).translation(10, 0, -10).scale(1.25f).end()
                .transform(ItemDisplayContext.GUI).rotation(15, -25, -5).translation(2, 3, 0).scale(0.65f).end()
                .transform(ItemDisplayContext.FIXED).rotation(0, 180, 0).translation(-2, 4, -5).scale(0.5f).end()
                .transform(ItemDisplayContext.GROUND).rotation(0, 0, 0).translation(4, 4, 2).scale(0.25f).end()
                .end();

        for (var shield : SPItems.SHIELDS) {
            ItemModelBuilder model = shield == SPItems.WOODEN_SHIELD ? wooden : getBuilder(shield.getId().getPath()).parent(wooden);
            //Overrides are not inherited from the parent
            model.override().predicate(mcLoc("blocking"), 1).model(blocking).end();
        }
    }

    private ItemModelBuilder shieldBase(String name) {
        return getBuilder(name)
                .parent(new ModelFile.UncheckedModelFile("builtin/entity"))
                .guiLight(BlockModel.GuiLight.FRONT)
                .texture("particle", mcLoc("block/dark_oak_planks"));
    }
}

package insane96mcp.shieldsplus.data.provider;

import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import insane96mcp.shieldsplus.setup.SPItems;
import net.minecraft.data.CachedOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;

import java.util.concurrent.CompletableFuture;

/**
 * Generates the info page shown by EMI for shields
 */
public class SPEmiInfoProvider implements DataProvider {
    public static final String SHIELDS = "emi.info.shieldsplus.shields";
    public static final String SHIELDS_COOLDOWN = "emi.info.shieldsplus.shields.cooldown";
    public static final String SHIELDS_CROUCH = "emi.info.shieldsplus.shields.crouch";

    private final PackOutput.PathProvider pathProvider;

    public SPEmiInfoProvider(PackOutput output) {
        this.pathProvider = output.createPathProvider(PackOutput.Target.RESOURCE_PACK, "recipe/additions");
    }

    @Override
    public CompletableFuture<?> run(CachedOutput output) {
        JsonArray stacks = new JsonArray();
        for (var shield : SPItems.SHIELDS)
            stacks.add("item:" + shield.getId());

        JsonArray text = new JsonArray();
        text.add(SHIELDS);
        text.add(SHIELDS_COOLDOWN);
        text.add(SHIELDS_CROUCH);

        JsonObject json = new JsonObject();
        json.addProperty("type", "emi:info");
        json.add("stacks", stacks);
        json.add("text", text);
        return DataProvider.saveStable(output, json, this.pathProvider.json(ResourceLocation.fromNamespaceAndPath("emi", "shieldsplus_shields")));
    }

    @Override
    public String getName() {
        return "Shields+ EMI Info";
    }
}

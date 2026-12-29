package net.igobyjake.neopianomelettes.item;

import java.nio.file.Files;
import net.minecraftforge.fml.ModList;

// Which omelettes made with another mod's food are added to the game. An omelette whose food isn't there is not
// registered at all: no item, no creative tab entry, no recipe.
// Items are registered before tags and recipes are read, so this looks for the food's files inside the installed mods.
public final class OtherMods {
    // Any mod that brings a common cheese tag. Same tags as data/neopianomelettes/tags/items/cheeses.json.
    public static final boolean CHEESE = hasTag("foods/cheese") || hasTag("cheese") || hasTag("cheeses");
    public static final boolean MOON_CHEESE = hasItem("ad_astra", "cheese");
    public static final boolean AMETHYST_CRAB = hasItem("cataclysm", "amethyst_crab_meat");
    public static final boolean BLESSED_AMETHYST_CRAB = hasItem("cataclysm", "blessed_amethyst_crab_meat");

    private OtherMods() {}

    private static boolean hasTag(String tag) {
        return hasFile("data/c/tags/items/" + tag + ".json") || hasFile("data/forge/tags/items/" + tag + ".json");
    }

    private static boolean hasItem(String mod, String item) {
        return hasFile("assets/" + mod + "/models/item/" + item + ".json");
    }

    private static boolean hasFile(String path) {
        return ModList.get().getModFiles().stream()
                .anyMatch(info -> Files.exists(info.getFile().findResource(path.split("/"))));
    }
}

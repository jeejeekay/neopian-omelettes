package net.igobyjake.neopianomelettes.item;

import net.fabricmc.fabric.api.client.itemgroup.FabricItemGroupBuilder;
import net.igobyjake.neopianomelettes.neopianomelettes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

// Before 1.19.3 an item sits in one creative tab, set in its Item.Properties: the whole omelettes use props(),
// the nibbled/partial stages are in no tab (you get them by eating).
public class ModItemGroups {
    public static final CreativeModeTab NEOPIAN_OMELETTES_TAB = FabricItemGroupBuilder.build(
            new ResourceLocation(neopianomelettes.MOD_ID, "neopian_omelettes_tab"), () -> new ItemStack(ModItems.MEAT_FEAST_OMELETTE));

    public static Item.Properties props() {
        return new Item.Properties().tab(NEOPIAN_OMELETTES_TAB);
    }

    public static void registerItemGroups() {
    }
}

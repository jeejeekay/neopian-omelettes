package net.igobyjake.neopianomelettes.item;

import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

// Before 1.19.3 an item sits in one creative tab, set in its Item.Properties: the whole omelettes use props(),
// the nibbled/partial stages are in no tab (you get them by eating).
public class ModCreativeModeTabs {
    public static final CreativeModeTab NEOPIAN_OMELETTES_TAB = new CreativeModeTab("neopianomelettes.neopian_omelettes_tab") {
        @Override
        public ItemStack makeIcon() {
            return new ItemStack(ModItems.MEAT_FEAST_OMELETTE.get());
        }
    };

    public static Item.Properties props() {
        return new Item.Properties().tab(NEOPIAN_OMELETTES_TAB);
    }
}

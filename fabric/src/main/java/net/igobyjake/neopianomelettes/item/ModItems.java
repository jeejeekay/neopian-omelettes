package net.igobyjake.neopianomelettes.item;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;
import net.igobyjake.neopianomelettes.neopianomelettes;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;

public class ModItems {
    // Every registered item (all three stages of every omelette).
    public static final List<Item> ALL = new ArrayList<>();

    // Each omelette() call registers three items:
    //   <name>_omelette  ->  eat  ->  <name>_omelette_2 ("Nibbled")  ->  eat  ->  <name>_omelette_3 ("Partial")  ->  eat  ->  gone
    public static final Item PLAIN_OMELETTE = omelette("plain", ModFoodProperties::plain);

    public static final Item BACON_OMELETTE = omelette("bacon", ModFoodProperties::oneMeat);
    public static final Item SAUSAGE_OMELETTE = omelette("sausage", ModFoodProperties::oneMeat);
    public static final Item STEAK_OMELETTE = omelette("steak", ModFoodProperties::oneMeat);

    public static final Item SAUSAGE_HAM_OMELETTE = omelette("sausage_ham", ModFoodProperties::twoMeat);
    public static final Item STEAK_HAM_OMELETTE = omelette("steak_ham", ModFoodProperties::twoMeat);
    public static final Item STEAK_SAUSAGE_OMELETTE = omelette("steak_sausage", ModFoodProperties::twoMeat);

    public static final Item MEAT_FEAST_OMELETTE = omelette("meat_feast", ModFoodProperties::threeMeat);

    public static final Item FISHY_OMELETTE = omelette("fishy", ModFoodProperties::fishy);
    public static final Item MUSHROOM_OMELETTE = omelette("mushroom", ModFoodProperties::mushroom);
    public static final Item CHORUS_OMELETTE = omelette("chorus", ModFoodProperties::chorus);
    public static final Item RABBIT_OMELETTE = omelette("rabbit", ModFoodProperties::rabbit);
    public static final Item BEET_OMELETTE = omelette("beet", ModFoodProperties::beet);
    public static final Item GLOW_OMELETTE = omelette("glow", ModFoodProperties::glow);

    public static final Item KELP_OMELETTE = omelette("kelp", ModFoodProperties::kelp);
    public static final Item SWEET_OMELETTE = omelette("sweet", ModFoodProperties::sweet);
    public static final Item NETHER_SHROOM_OMELETTE = omelette("nether_shroom", ModFoodProperties::netherShroom);

    /** Registers the three stages of one omelette and returns the full (uneaten) one. */
    private static Item omelette(String name, Supplier<FoodProperties.Builder> food) {
        Item partial = registerItem(name + "_omelette_3", properties -> new Item(properties.stacksTo(1).food(food.get().build())));
        Item nibbled = registerItem(name + "_omelette_2", properties -> new Item(properties.stacksTo(1).food(food.get().usingConvertsTo(partial).build())));
        return registerItem(name + "_omelette", properties -> new Item(properties.stacksTo(1).food(food.get().usingConvertsTo(nibbled).build())));
    }

    private static Item registerItem(String name, Function<Item.Properties, Item> function) {
        Item item = Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(neopianomelettes.MOD_ID, name), function.apply(new Item.Properties()));
        ALL.add(item);
        return item;
    }

    public static void registerModItems() {
        neopianomelettes.LOGGER.info("You approach the massive omelette...\n... and manage to take a slice!!!");
    }
}

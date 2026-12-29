package net.igobyjake.neopianomelettes.item;

import java.util.function.Supplier;
import net.igobyjake.neopianomelettes.neopianomelettes;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(neopianomelettes.MOD_ID);

    // Each omelette() call registers three items:
    //   <name>_omelette  ->  eat  ->  <name>_omelette_2 ("Nibbled")  ->  eat  ->  <name>_omelette_3 ("Partial")  ->  eat  ->  gone
    public static final DeferredItem<Item> PLAIN_OMELETTE = omelette("plain", ModFoodProperties::plain);

    public static final DeferredItem<Item> BACON_OMELETTE = omelette("bacon", ModFoodProperties::oneMeat);
    public static final DeferredItem<Item> SAUSAGE_OMELETTE = omelette("sausage", ModFoodProperties::oneMeat);
    public static final DeferredItem<Item> STEAK_OMELETTE = omelette("steak", ModFoodProperties::oneMeat);

    public static final DeferredItem<Item> SAUSAGE_HAM_OMELETTE = omelette("sausage_ham", ModFoodProperties::twoMeat);
    public static final DeferredItem<Item> STEAK_HAM_OMELETTE = omelette("steak_ham", ModFoodProperties::twoMeat);
    public static final DeferredItem<Item> STEAK_SAUSAGE_OMELETTE = omelette("steak_sausage", ModFoodProperties::twoMeat);

    public static final DeferredItem<Item> MEAT_FEAST_OMELETTE = omelette("meat_feast", ModFoodProperties::threeMeat);

    public static final DeferredItem<Item> FISHY_OMELETTE = omelette("fishy", ModFoodProperties::fishy);
    public static final DeferredItem<Item> MUSHROOM_OMELETTE = omelette("mushroom", ModFoodProperties::mushroom);
    public static final DeferredItem<Item> CHORUS_OMELETTE = omelette("chorus", ModFoodProperties::chorus);
    public static final DeferredItem<Item> RABBIT_OMELETTE = omelette("rabbit", ModFoodProperties::rabbit);
    public static final DeferredItem<Item> BEET_OMELETTE = omelette("beet", ModFoodProperties::beet);
    public static final DeferredItem<Item> GLOW_OMELETTE = omelette("glow", ModFoodProperties::glow);

    public static final DeferredItem<Item> KELP_OMELETTE = omelette("kelp", ModFoodProperties::kelp);
    public static final DeferredItem<Item> SWEET_OMELETTE = omelette("sweet", ModFoodProperties::sweet);
    public static final DeferredItem<Item> NETHER_SHROOM_OMELETTE = omelette("nether_shroom", ModFoodProperties::netherShroom);

    // Made with other mods' food: null (not in the game) when that food isn't there, see OtherMods.
    public static final DeferredItem<Item> CHEESE_OMELETTE = OtherMods.CHEESE ? omelette("cheese", ModFoodProperties::cheese) : null;
    public static final DeferredItem<Item> MOON_CHEESE_OMELETTE = OtherMods.MOON_CHEESE ? omelette("moon_cheese", ModFoodProperties::moonCheese) : null;
    public static final DeferredItem<Item> AMETHYST_CRAB_OMELETTE = OtherMods.AMETHYST_CRAB ? omelette("amethyst_crab", ModFoodProperties::amethystCrab) : null;
    public static final DeferredItem<Item> BLESSED_AMETHYST_CRAB_OMELETTE = OtherMods.BLESSED_AMETHYST_CRAB ? blessedOmelette("blessed_amethyst_crab", ModFoodProperties::blessedAmethystCrab) : null;

    /** Registers the three stages of one omelette and returns the full (uneaten) one. */
    private static DeferredItem<Item> omelette(String name, Supplier<FoodProperties.Builder> food) {
        DeferredItem<Item> partial = ITEMS.registerItem(name + "_omelette_3",
                properties -> new Item(properties.stacksTo(1).food(food.get().build())));
        DeferredItem<Item> nibbled = ITEMS.registerItem(name + "_omelette_2",
                properties -> new Item(properties.stacksTo(1).food(food.get().usingConvertsTo(partial.get()).build())));
        return ITEMS.registerItem(name + "_omelette",
                properties -> new Item(properties.stacksTo(1).food(food.get().usingConvertsTo(nibbled.get()).build())));
    }

    /** Same three stages, with the shine and the blessing. */
    private static DeferredItem<Item> blessedOmelette(String name, Supplier<FoodProperties.Builder> food) {
        DeferredItem<Item> partial = ITEMS.registerItem(name + "_omelette_3",
                properties -> new BlessedOmeletteItem(properties.stacksTo(1).food(food.get().build())));
        DeferredItem<Item> nibbled = ITEMS.registerItem(name + "_omelette_2",
                properties -> new BlessedOmeletteItem(properties.stacksTo(1).food(food.get().usingConvertsTo(partial.get()).build())));
        return ITEMS.registerItem(name + "_omelette",
                properties -> new BlessedOmeletteItem(properties.stacksTo(1).food(food.get().usingConvertsTo(nibbled.get()).build())));
    }

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}

package net.igobyjake.neopianomelettes.item;

import java.util.function.Supplier;
import net.igobyjake.neopianomelettes.neopianomelettes;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, neopianomelettes.MOD_ID);

    // Each omelette() call registers three items:
    //   <name>_omelette  ->  eat  ->  <name>_omelette_2 ("Nibbled")  ->  eat  ->  <name>_omelette_3 ("Partial")  ->  eat  ->  gone
    public static final RegistryObject<Item> PLAIN_OMELETTE = omelette("plain", ModFoodProperties::plain);

    public static final RegistryObject<Item> BACON_OMELETTE = omelette("bacon", ModFoodProperties::oneMeat);
    public static final RegistryObject<Item> SAUSAGE_OMELETTE = omelette("sausage", ModFoodProperties::oneMeat);
    public static final RegistryObject<Item> STEAK_OMELETTE = omelette("steak", ModFoodProperties::oneMeat);

    public static final RegistryObject<Item> SAUSAGE_HAM_OMELETTE = omelette("sausage_ham", ModFoodProperties::twoMeat);
    public static final RegistryObject<Item> STEAK_HAM_OMELETTE = omelette("steak_ham", ModFoodProperties::twoMeat);
    public static final RegistryObject<Item> STEAK_SAUSAGE_OMELETTE = omelette("steak_sausage", ModFoodProperties::twoMeat);

    public static final RegistryObject<Item> MEAT_FEAST_OMELETTE = omelette("meat_feast", ModFoodProperties::threeMeat);

    public static final RegistryObject<Item> FISHY_OMELETTE = omelette("fishy", ModFoodProperties::fishy);
    public static final RegistryObject<Item> MUSHROOM_OMELETTE = omelette("mushroom", ModFoodProperties::mushroom);
    public static final RegistryObject<Item> CHORUS_OMELETTE = omelette("chorus", ModFoodProperties::chorus);
    public static final RegistryObject<Item> RABBIT_OMELETTE = omelette("rabbit", ModFoodProperties::rabbit);
    public static final RegistryObject<Item> BEET_OMELETTE = omelette("beet", ModFoodProperties::beet);
    public static final RegistryObject<Item> GLOW_OMELETTE = omelette("glow", ModFoodProperties::glow);

    public static final RegistryObject<Item> KELP_OMELETTE = omelette("kelp", ModFoodProperties::kelp);
    public static final RegistryObject<Item> SWEET_OMELETTE = omelette("sweet", ModFoodProperties::sweet);
    public static final RegistryObject<Item> NETHER_SHROOM_OMELETTE = omelette("nether_shroom", ModFoodProperties::netherShroom);

    // Made with other mods' food: null (not in the game) when that food isn't there, see OtherMods.
    public static final RegistryObject<Item> CHEESE_OMELETTE = OtherMods.CHEESE ? omelette("cheese", ModFoodProperties::cheese) : null;
    public static final RegistryObject<Item> MOON_CHEESE_OMELETTE = OtherMods.MOON_CHEESE ? omelette("moon_cheese", ModFoodProperties::moonCheese) : null;
    public static final RegistryObject<Item> AMETHYST_CRAB_OMELETTE = OtherMods.AMETHYST_CRAB ? omelette("amethyst_crab", ModFoodProperties::amethystCrab) : null;
    public static final RegistryObject<Item> BLESSED_AMETHYST_CRAB_OMELETTE = OtherMods.BLESSED_AMETHYST_CRAB ? blessedOmelette("blessed_amethyst_crab", ModFoodProperties::blessedAmethystCrab) : null;

    /** Registers the three stages of one omelette and returns the full (uneaten) one. */
    private static RegistryObject<Item> omelette(String name, Supplier<FoodProperties.Builder> food) {
        RegistryObject<Item> partial = ITEMS.register(name + "_omelette_3",
                () -> new Item(new Item.Properties().stacksTo(1).food(food.get().build())));
        RegistryObject<Item> nibbled = ITEMS.register(name + "_omelette_2",
                () -> new LeftoverFoodItem(new Item.Properties().stacksTo(1).food(food.get().build()), partial));
        return ITEMS.register(name + "_omelette",
                () -> new LeftoverFoodItem(ModCreativeModeTabs.props().stacksTo(1).food(food.get().build()), nibbled));
    }

    /** Same three stages, with the shine and the blessing. */
    private static RegistryObject<Item> blessedOmelette(String name, Supplier<FoodProperties.Builder> food) {
        RegistryObject<Item> partial = ITEMS.register(name + "_omelette_3",
                () -> new BlessedOmeletteItem(new Item.Properties().stacksTo(1).food(food.get().build()), null));
        RegistryObject<Item> nibbled = ITEMS.register(name + "_omelette_2",
                () -> new BlessedOmeletteItem(new Item.Properties().stacksTo(1).food(food.get().build()), partial));
        return ITEMS.register(name + "_omelette",
                () -> new BlessedOmeletteItem(ModCreativeModeTabs.props().stacksTo(1).food(food.get().build()), nibbled));
    }

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }
}

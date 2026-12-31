package net.igobyjake.neopianomelettes.item;

import net.igobyjake.neopianomelettes.neopianomelettes;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeModeTabs {
    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, neopianomelettes.MOD_ID);

    // Only the full omelettes are listed; the nibbled/partial stages appear when you eat them.
    public static final RegistryObject<CreativeModeTab> NEOPIAN_OMELETTES_TAB = CREATIVE_MODE_TABS.register("neopian_omelettes_tab",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemgroup.neopianomelettes.neopian_omelettes_tab"))
                    // "after Combat" isn't enough: the rest is sorted by name, which put this tab before Spawn Eggs, on the first page
                    .withTabsBefore(CreativeModeTabs.SPAWN_EGGS)
                    .icon(() -> new ItemStack(ModItems.MEAT_FEAST_OMELETTE.get()))
                    .displayItems((parameters, output) -> {
                        output.accept(ModItems.PLAIN_OMELETTE.get());

                        output.accept(ModItems.BACON_OMELETTE.get());
                        output.accept(ModItems.SAUSAGE_OMELETTE.get());
                        output.accept(ModItems.STEAK_OMELETTE.get());

                        output.accept(ModItems.SAUSAGE_HAM_OMELETTE.get());
                        output.accept(ModItems.STEAK_HAM_OMELETTE.get());
                        output.accept(ModItems.STEAK_SAUSAGE_OMELETTE.get());

                        output.accept(ModItems.MEAT_FEAST_OMELETTE.get());

                        output.accept(ModItems.FISHY_OMELETTE.get());
                        output.accept(ModItems.MUSHROOM_OMELETTE.get());
                        output.accept(ModItems.CHORUS_OMELETTE.get());
                        output.accept(ModItems.RABBIT_OMELETTE.get());
                        output.accept(ModItems.BEET_OMELETTE.get());
                        output.accept(ModItems.GLOW_OMELETTE.get());

                        output.accept(ModItems.KELP_OMELETTE.get());
                        output.accept(ModItems.SWEET_OMELETTE.get());
                        output.accept(ModItems.NETHER_SHROOM_OMELETTE.get());

                        if (ModItems.CHEESE_OMELETTE != null) output.accept(ModItems.CHEESE_OMELETTE.get());
                        if (ModItems.MOON_CHEESE_OMELETTE != null) output.accept(ModItems.MOON_CHEESE_OMELETTE.get());
                        if (ModItems.AMETHYST_CRAB_OMELETTE != null) output.accept(ModItems.AMETHYST_CRAB_OMELETTE.get());
                        if (ModItems.BLESSED_AMETHYST_CRAB_OMELETTE != null) output.accept(ModItems.BLESSED_AMETHYST_CRAB_OMELETTE.get());
                    }).build());

    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}

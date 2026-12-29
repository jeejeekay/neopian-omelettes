package net.igobyjake.neopianomelettes.item;

import net.igobyjake.neopianomelettes.neopianomelettes;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.CreativeModeTabEvent;
import net.minecraftforge.eventbus.api.IEventBus;

public class ModCreativeModeTabs {
    // Only the full omelettes are listed; the nibbled/partial stages appear when you eat them.
    private static void registerTab(CreativeModeTabEvent.Register event) {
        event.registerCreativeModeTab(new ResourceLocation(neopianomelettes.MOD_ID, "neopian_omelettes_tab"), builder -> builder
                .icon(() -> new ItemStack(ModItems.MEAT_FEAST_OMELETTE.get()))
                .title(Component.translatable("itemgroup.neopianomelettes.neopian_omelettes_tab"))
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
                }));
    }

    public static void register(IEventBus eventBus) {
        eventBus.addListener(ModCreativeModeTabs::registerTab);
    }
}

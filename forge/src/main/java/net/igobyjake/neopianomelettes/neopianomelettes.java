package net.igobyjake.neopianomelettes;

import com.mojang.logging.LogUtils;
import net.igobyjake.neopianomelettes.item.ModCreativeModeTabs;
import net.igobyjake.neopianomelettes.item.ModItems;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

// The value here should match an entry in the META-INF/mods.toml file
@Mod(neopianomelettes.MOD_ID)
public class neopianomelettes {
    public static final String MOD_ID = "neopianomelettes";
    public static final Logger LOGGER = LogUtils.getLogger();

    public neopianomelettes() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();
        ModItems.register(modEventBus);
        ModCreativeModeTabs.register(modEventBus);

        modEventBus.addListener(this::commonSetup);
    }

    private void commonSetup(FMLCommonSetupEvent event) {
        LOGGER.info("You approach the massive omelette...\n... and manage to take a slice!!!");
    }
}

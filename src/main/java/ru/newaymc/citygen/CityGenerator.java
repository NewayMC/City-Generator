package ru.newaymc.citygen;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.loading.FMLPaths;
import net.neoforged.neoforge.event.entity.player.PlayerEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(CityGenerator.MODID)
public class CityGenerator {
    public static final String MODID = "citygen";
    public static final Logger LOGGER = LogManager.getLogger(MODID);

    public static final String MOD_DIR = (FMLPaths.GAMEDIR.get().toString() + "/config/citygen");

    public CityGenerator(IEventBus modEventBus) {

    }

    @EventBusSubscriber
    public static class ModEvents {

        @SubscribeEvent
        public static void onPlayerJoin(PlayerEvent.PlayerLoggedInEvent event) {

        }
    }
}

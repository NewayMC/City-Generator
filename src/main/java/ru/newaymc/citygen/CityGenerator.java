package ru.newaymc.citygen;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(CityGenerator.MODID)
public class CityGenerator {
    public static final String MODID = "citygen";
    public static final Logger LOGGER = LogManager.getLogger(MODID);

    public CityGenerator(IEventBus modEventBus, ModContainer modContainer) {

    }
}

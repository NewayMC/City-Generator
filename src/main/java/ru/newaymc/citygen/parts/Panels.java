package ru.newaymc.citygen.parts;

import lombok.Getter;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.server.ServerStartedEvent;

import ru.newaymc.citygen.building.utils.Color;
import ru.newaymc.citygen.parts.utils.Panel;
import ru.newaymc.citygen.parts.utils.PanelType;

import java.util.ArrayList;
import java.util.List;

@Getter
@EventBusSubscriber
public class Panels {
    private static final List<Panel> panelList = new ArrayList<>();

    @SubscribeEvent
    public static void onServerStartup(ServerStartedEvent event) {
        register();
    }

    private static void register() {

    }

    public static List<Panel> findByType(PanelType type) {
        List<Panel> sorted = new ArrayList<>();

        for (int i = 0; i < panelList.size(); i++) {
            Panel panel = panelList.get(i);
            if (panel.type() == type) {
                sorted.add(i, panel);
            }
        }

        return sorted;
    }

    public static List<Panel> findByColor(Color color) {
        List<Panel> sorted = new ArrayList<>();

        for (int i = 0; i < panelList.size(); i++) {
            Panel panel = panelList.get(i);
            if (panel.color() == color) {
                sorted.add(i, panel);
            }
        }

        return sorted;
    }

    public static ResourceLocation getResourceLocationById(int id) {
        return panelList.get(id).location();
    }
}

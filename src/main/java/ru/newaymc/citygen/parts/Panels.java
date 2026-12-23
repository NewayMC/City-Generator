package ru.newaymc.citygen.parts;

import lombok.Getter;
import net.minecraft.resources.ResourceLocation;

import java.util.HashMap;
import java.util.Map;

@Getter
public class Panels {
    private static final Map<Integer, ResourceLocation> partsMap = new HashMap<>();

    public static ResourceLocation getPartById(int id) {
        return partsMap.get(id);
    }
}

package ru.newaymc.citygen.building.utils;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.phys.Vec3;

public class Utils {

    public static void placeStructure(ServerLevel serverLevel, Vec3 vec3, Rotation rotation) {
        //StructureTemplate template = serverLevel.getStructureManager().getOrCreate();

    }

    public static String colorToString(Color color) {
        return switch (color) {
            case RED -> "red";
            case GRAY -> "gray";
            case WHITE -> "white";
        };
    }
}

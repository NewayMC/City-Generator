package ru.newaymc.citygen.parts.utils;

import net.minecraft.resources.ResourceLocation;
import ru.newaymc.citygen.building.utils.Color;

public record Panel(ResourceLocation location, PanelType type, Color color, int length, int height) { }

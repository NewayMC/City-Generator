package ru.newaymc.citygen.building;

import ru.newaymc.citygen.building.utils.Color;
import ru.newaymc.citygen.math.Pos4;

public record Building(Pos4 pos4, Color color, int panels, int entrances, int floors) {

    public static void build() {

    }
}

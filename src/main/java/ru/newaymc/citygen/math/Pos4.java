package ru.newaymc.citygen.math;

import lombok.Getter;
import lombok.Setter;
import net.minecraft.world.phys.Vec3;

import java.util.Map;

@Getter
@Setter
public class Pos4 {
    private static final int panelSize = 4;

    private final Vec3 basePos;

    /**
     * panel_id:position
     */
    private Map<Integer, Vec3> FRONT;
    private Map<Integer, Vec3> REAR;

    public Pos4(Vec3 basePos) {
        this.basePos = basePos;
    }
}

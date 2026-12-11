package dev.ultreon.motobox.item;

import dev.ultreon.motobox.vehicle.VehicleEngine;

public class VehicleEngineItem extends VehicleComponentItem<VehicleEngine> {
    public VehicleEngineItem(Settings settings) {
        super(settings, "engine", "engine", VehicleEngine.REGISTRY);
    }
}

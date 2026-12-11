package dev.ultreon.motobox.item;

import dev.ultreon.motobox.vehicle.VehicleFrame;

public class VehicleFrameItem extends VehicleComponentItem<VehicleFrame> {
    public VehicleFrameItem(Settings settings) {
        super(settings, "frame", "frame", VehicleFrame.REGISTRY);
    }

    @Override
    protected boolean addToCreative(VehicleFrame component) {
        return super.addToCreative(component);
    }
}

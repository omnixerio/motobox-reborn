package dev.ultreon.motobox.util.duck;

import dev.ultreon.motobox.vehicle.attachment.rear.BaseChestRearAttachment;
import net.minecraft.inventory.EnderChestInventory;

public interface EnderChestInventoryDuck {
    void motobox$setActiveAttachment(BaseChestRearAttachment attachment);

    static EnderChestInventoryDuck of(EnderChestInventory inv) {
        return (EnderChestInventoryDuck) inv;
    }
}

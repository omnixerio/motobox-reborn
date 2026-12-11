package dev.ultreon.motobox.vehicle.attachment.front;

import dev.ultreon.motobox.entity.VehicleEntity;
import dev.ultreon.motobox.vehicle.attachment.FrontAttachmentType;

public class EmptyFrontAttachment extends FrontAttachment {
    public EmptyFrontAttachment(FrontAttachmentType<?> type, VehicleEntity vehicle) {
        super(type, vehicle);
    }
}

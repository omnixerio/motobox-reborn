package dev.ultreon.motobox.vehicle.attachment.rear;

import dev.ultreon.motobox.entity.VehicleEntity;
import dev.ultreon.motobox.vehicle.attachment.RearAttachmentType;

public class EmptyRearAttachment extends RearAttachment {
    public EmptyRearAttachment(RearAttachmentType<?> type, VehicleEntity entity) {
        super(type, entity);
    }

    @Override
    public void tick() {
    }
}

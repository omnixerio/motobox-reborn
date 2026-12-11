package dev.ultreon.motobox.vehicle.render.wheel;

import dev.ultreon.motobox.vehicle.WheelBase;

public interface WheelContextReceiver {
    void provideContext(WheelBase.WheelPos pos);
}

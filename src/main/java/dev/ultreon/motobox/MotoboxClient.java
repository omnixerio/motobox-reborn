package dev.ultreon.motobox;

import dev.ultreon.motobox.block.MotoboxBlocks;
import dev.ultreon.motobox.block.entity.render.VehicleAssemblerBlockEntityRenderer;
import dev.ultreon.motobox.entity.MotoboxEntities;
import dev.ultreon.motobox.entity.VehicleEntity;
import dev.ultreon.motobox.entity.ufo.UfoInput;
import dev.ultreon.motobox.item.MotoboxItems;
import dev.ultreon.motobox.particle.MotoboxParticles;
import dev.ultreon.motobox.render.MotoboxModels;
import dev.ultreon.motobox.resource.MotoboxAssets;
import dev.ultreon.motobox.screen.MechanicTableScreen;
import dev.ultreon.motobox.screen.SingleSlotScreen;
import dev.ultreon.motobox.screen.VehicleHud;
import dev.ultreon.motobox.util.network.PayloadPackets;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.blockrenderlayer.v1.BlockRenderLayerMap;
import net.fabricmc.fabric.api.client.rendering.v1.BlockEntityRendererRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.HandledScreens;
import net.minecraft.client.render.RenderLayer;

public class MotoboxClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        MotoboxModels.init();
        MotoboxBlocks.initClient();
        MotoboxItems.initClient();
        MotoboxEntities.initClient();
        MotoboxParticles.initClient();
        PayloadPackets.initClient();

        MotoboxAssets.setup();

        HandledScreens.register(Motobox.MECHANIC_SCREEN, MechanicTableScreen::new);
        HandledScreens.register(Motobox.SINGLE_SLOT_SCREEN, SingleSlotScreen::new);

        HudRenderCallback.EVENT.register((matrices, delta) -> {
            var player = MinecraftClient.getInstance().player;
            if (player.getVehicle() instanceof VehicleEntity vehicle) {
                VehicleHud.render(matrices, player, vehicle, delta);
            }
        });

        BlockRenderLayerMap.INSTANCE.putBlock(MotoboxBlocks.VEHICLE_ASSEMBLER, RenderLayer.getCutout());

        BlockEntityRendererRegistry.register(MotoboxBlocks.VEHICLE_ASSEMBLER_BLOCK_ENTITY, VehicleAssemblerBlockEntityRenderer::new);

        UfoInput.registerKeybinds();
    }
}

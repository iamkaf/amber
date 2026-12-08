package com.iamkaf.amber.platform;

import com.iamkaf.amber.Constants;
import com.iamkaf.amber.api.event.v1.events.common.client.HudEvents;
import net.minecraft.resources.Identifier;
//? if >=26.4 {
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElement;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.gui.GuiGraphicsExtractor;
//?}
//? if >=26.1 {
import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
//?} else {
/*import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
*///?}

/** Client-only HUD wiring, kept apart from the common handlers so a dedicated server never loads HUD classes. */
final class FabricAmberHud {
    private FabricAmberHud() {}

    static void register() {
        //? if >=26.4 {
        // Fabric updates HUD elements with the frame's delta tracker before extracting them.
        HudElementRegistry.addLast(Identifier.fromNamespaceAndPath(Constants.MOD_ID, "render_hud"), new HudElement() {
            private DeltaTracker deltaTracker = DeltaTracker.ZERO;

            @Override
            public void update(DeltaTracker deltaTracker) {
                this.deltaTracker = deltaTracker;
            }

            @Override
            public void extractRenderState(GuiGraphicsExtractor guiGraphics) {
                HudEvents.RENDER_HUD.invoker().onHudRender(guiGraphics, deltaTracker);
            }
        });
        //?} else if >=26.1 {
        /*HudElementRegistry.addLast(
                Identifier.fromNamespaceAndPath(Constants.MOD_ID, "render_hud"),
                (guiGraphics, tickDelta) -> HudEvents.RENDER_HUD.invoker().onHudRender(guiGraphics, tickDelta)
        );
        *///?} else {
        /*HudRenderCallback.EVENT.register((guiGraphics, tickDelta) -> {
            HudEvents.RENDER_HUD.invoker().onHudRender(guiGraphics, tickDelta);
        });
        *///?}
    }
}

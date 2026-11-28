package bowlikenunchaku.handlers;

import bowlikenunchaku.config.ForgeConfigHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

public class HudRenderer {

    private static long lastChangeTime = 0L;

    // (2000ms = 2 seconds)
    private static final long DISPLAY_DURATION_MS = 2000L;

    public static void triggerDisplay() {
        lastChangeTime = System.currentTimeMillis();
    }

    // Pre bc spartan cancels Pos
    @SubscribeEvent(receiveCanceled = true)
    public static void onRenderOverlayPre(RenderGameOverlayEvent.Pre event) {
        if (event.getType() != RenderGameOverlayEvent.ElementType.CROSSHAIRS) {
            return;
        }

        long timeSinceChange = System.currentTimeMillis() - lastChangeTime;
        if (timeSinceChange > DISPLAY_DURATION_MS) {
            return;
        }

        Minecraft mc = Minecraft.getMinecraft();
        if (mc.player == null || mc.gameSettings.hideGUI) {
            return;
        }

        ScaledResolution res = event.getResolution();
        FontRenderer fontRenderer = mc.fontRenderer;

        int textX = (res.getScaledWidth() / 2) + ForgeConfigHandler.client.hudRenderOffsets.getX();
        int textY = (res.getScaledHeight() / 2) - ForgeConfigHandler.client.hudRenderOffsets.getY();

        fontRenderer.drawStringWithShadow(String.valueOf(KeyHandler.desiredBowReleaseTick), textX, textY, 0xFFFFFF);
    }
}

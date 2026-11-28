package bowlikenunchaku.handlers;

import bowlikenunchaku.config.ForgeConfigHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.settings.KeyBinding;
import net.minecraft.util.math.MathHelper;
import net.minecraft.util.math.Vec3i;
import net.minecraftforge.client.settings.IKeyConflictContext;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.InputEvent;
import org.lwjgl.input.Keyboard;

public class KeyHandler {

    private static final IKeyConflictContext IN_GAME_NO_CONFLICTS = new IKeyConflictContext() {
        @Override
        public boolean isActive() { return Minecraft.getMinecraft().currentScreen == null; }

        @Override
        public boolean conflicts(IKeyConflictContext other) { return false; }
    };

    public static KeyBinding bowTickUp;
    public static KeyBinding bowTickDown;

    public static int desiredBowReleaseTick = 0;

    public static void initKeybind() {
        bowTickUp = new KeyBinding(
                "key.bowlikenunchaku.bowTickUp",
                IN_GAME_NO_CONFLICTS, Keyboard.KEY_NONE,
                "key.bowlikenunchaku.category"
        );
        bowTickDown = new KeyBinding(
                "key.bowlikenunchaku.bowTickDown",
                IN_GAME_NO_CONFLICTS, Keyboard.KEY_NONE,
                "key.bowlikenunchaku.category"
        );
        ClientRegistry.registerKeyBinding(bowTickUp);
        ClientRegistry.registerKeyBinding(bowTickDown);

        MinecraftForge.EVENT_BUS.register(KeyHandler.class);
    }

    public static boolean isKeyDown(KeyBinding keyBinding){
        return isKeyboardKey(keyBinding.getKeyCode()) ? Keyboard.isKeyDown(keyBinding.getKeyCode()) : (keyBinding.isKeyDown() || keyBinding.isPressed());
    }

    public static boolean isKeyboardKeyDown(KeyBinding keyBinding){
        return isKeyboardKey(keyBinding.getKeyCode()) && isKeyDown(keyBinding);
    }

    public static boolean isMouseKeyDown(KeyBinding keyBinding){
        return !isKeyboardKey(keyBinding.getKeyCode()) && isKeyDown(keyBinding);
    }

    public static boolean isKeyboardKey(int keyCode) {
        return keyCode >= 0;
    }

    @SubscribeEvent
    public static void onGameplayKeyPress(InputEvent.KeyInputEvent event) {
        Vec3i config = ForgeConfigHandler.client.fireRateSettings;
        int delta = 0;
        if(isKeyboardKeyDown(bowTickUp)) {
            delta = GuiScreen.isShiftKeyDown() ? config.getY() : config.getX();
        }
        if(isKeyboardKeyDown(bowTickDown)) {
            delta = GuiScreen.isShiftKeyDown() ? config.getY() : config.getX();
            delta *= -1;
        }

        if(delta == 0) return;
        desiredBowReleaseTick = MathHelper.clamp(desiredBowReleaseTick + delta, 0, ForgeConfigHandler.client.fireRateSettings.getZ());
        HudRenderer.triggerDisplay();
    }

    @SubscribeEvent
    public static void onGameplayMousePress(InputEvent.MouseInputEvent event) {
        Vec3i config = ForgeConfigHandler.client.fireRateSettings;
        int delta = 0;
        if(isMouseKeyDown(bowTickUp)) {
            delta = GuiScreen.isShiftKeyDown() ? config.getY() : config.getX();
        }
        if(isMouseKeyDown(bowTickDown)) {
            delta = GuiScreen.isShiftKeyDown() ? config.getY() : config.getX();
            delta *= -1;
        }

        if(delta == 0) return;
        desiredBowReleaseTick = MathHelper.clamp(desiredBowReleaseTick + delta, 0, ForgeConfigHandler.client.fireRateSettings.getZ());
        HudRenderer.triggerDisplay();
    }
}
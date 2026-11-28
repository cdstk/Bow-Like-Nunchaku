package bowlikenunchaku.handlers;

import bowlikenunchaku.compat.BetterSurvivalUtil;
import bowlikenunchaku.compat.ModLoadedUtil;
import bowlikenunchaku.compat.SpartanWeaponryUtil;
import bowlikenunchaku.config.ForgeConfigHandler;
import bowlikenunchaku.config.ForgeConfigProvider;
import net.minecraft.client.Minecraft;
import net.minecraft.client.entity.EntityPlayerSP;
import net.minecraft.entity.Entity;
import net.minecraft.item.IItemPropertyGetter;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;
import net.minecraftforge.event.entity.living.LivingEntityUseItemEvent;
import net.minecraftforge.fml.common.eventhandler.EventPriority;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

public abstract class BowNunchakuHandler {

    // I see Spartan and Better Survival also have a "pulling" property, is this is old MC thing?
    private static final ResourceLocation PULL_PROP_ID = new ResourceLocation("pull");

    private static boolean readyToFire = false; // Used to delay 1 more tick
    private static int realBowHoldTicks = 0;

    @SubscribeEvent
    public static void onLivingEntityUseItemStart(LivingEntityUseItemEvent.Start event) {
        if(event.getEntityLiving() == Minecraft.getMinecraft().player) {
            readyToFire = false;
            realBowHoldTicks = 0;
        }
    }

    @SubscribeEvent(priority = EventPriority.NORMAL, receiveCanceled = true)
    public static void onClientTick(TickEvent.ClientTickEvent event) {
        if(event.phase != TickEvent.Phase.END) return;
        Minecraft mc = Minecraft.getMinecraft();
        EntityPlayerSP player = mc.player;
        Entity rvEntity = mc.getRenderViewEntity();
        if(player == null || rvEntity == null || player.isSpectator()) return;

        ItemStack bowStack = player.getActiveItemStack();
        if(bowStack.isEmpty()) return;

        int itemHoldTicks = bowStack.getMaxItemUseDuration() - player.getItemInUseCount();
        realBowHoldTicks++;
        switch (ForgeConfigHandler.client.attackKeyBehavior) {
            case FAIL: if(KeyHandler.isKeyDown(mc.gameSettings.keyBindAttack)) return; break;
            case SUCCESS: if(!KeyHandler.isKeyDown(mc.gameSettings.keyBindAttack)) return; break;
        }

        if(readyToFire) {
            mc.playerController.onStoppedUsingItem(mc.player);
            readyToFire = false;
            realBowHoldTicks = 0;
        }

        if(ModLoadedUtil.betterSurvival.isLoaded() && BetterSurvivalUtil.isCrossbow(bowStack.getItem())) {
            if(!ForgeConfigHandler.compat.betterSurvivalCrossbow) return;
            // When loaded, Handled by Better Survival
            if(BetterSurvivalUtil.isCrossbowLoaded(bowStack)) {}
            // Needs to load
            else {
                if(itemHoldTicks >= BetterSurvivalUtil.getCrossbowLoadTicks(bowStack)) {
                    readyToFire = true;
                }
            }
        }
        else if(ModLoadedUtil.spartanWeaponry.isLoaded() && SpartanWeaponryUtil.isCrossbow(bowStack.getItem())) {
            if(!ForgeConfigHandler.compat.spartanWeaponryCrossbow) return;
            // Needs to aim
            if(SpartanWeaponryUtil.isCrossbowLoaded(bowStack)) {
                if(fireRateEnabled()) {
                    if(fireRateAttack(realBowHoldTicks)) {
                        HudRenderer.triggerDisplay();
                        readyToFire = true;
                    }
                }
                else {
                    if(itemHoldTicks >= SpartanWeaponryUtil.getCrossbowAimTicks(bowStack)) {
                        readyToFire = true;
                    }
                }

            }
            // Needs to load, Handled by Spartan
        }
        else if(ModLoadedUtil.spartanWeaponry.isLoaded() && SpartanWeaponryUtil.isThrowingWeapon(bowStack.getItem())) {
            if(!ForgeConfigHandler.compat.spartanWeaponryThrowing) return;
            // Has ammo
            if(SpartanWeaponryUtil.isThrowingWeaponLoaded(bowStack)) {
                if(fireRateEnabled()) {
                    if(fireRateAttack(realBowHoldTicks)) {
                        HudRenderer.triggerDisplay();
                        readyToFire = true;
                    }
                }
                else {
                    if(itemHoldTicks >= SpartanWeaponryUtil.getThrowingWeaponAimTicks(bowStack)) {
                        readyToFire = true;
                    }
                }

            }
        }
        else if(ForgeConfigProvider.isBowNunchaku(bowStack.getItem())) {
            if(fireRateEnabled()) {
                if(fireRateAttack(realBowHoldTicks)) {
                    HudRenderer.triggerDisplay();
                    readyToFire = true;
                }
            }
            else {
                IItemPropertyGetter pullProperty = bowStack.getItem().getPropertyGetter(PULL_PROP_ID);
                if(pullProperty == null) return;
                if(pullProperty.apply(bowStack, player.getEntityWorld(), player) >= 1.0F) {
                    readyToFire = true;
                }
            }
        }
    }

    private static boolean fireRateEnabled() {
        return KeyHandler.desiredBowReleaseTick != 0;
    }

    private static boolean fireRateAttack(int realTimeTicks) {
        return realTimeTicks >= KeyHandler.desiredBowReleaseTick - 1;
    }
}

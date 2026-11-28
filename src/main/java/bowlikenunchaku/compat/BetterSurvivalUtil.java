package bowlikenunchaku.compat;

import com.mujmajnkraft.bettersurvival.config.ForgeConfigHandler;
import com.mujmajnkraft.bettersurvival.items.ItemCrossbow;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;

public class BetterSurvivalUtil {

    public static boolean isCrossbow(Item item) {
        return item instanceof ItemCrossbow;
    }

    public static boolean isCrossbowLoaded(ItemStack itemStack) {
        return ((ItemCrossbow) itemStack.getItem()).loadedAmmo(itemStack) != null;
    }

    public static int getCrossbowLoadTicks(ItemStack itemStack) {
        return ForgeConfigHandler.weapons.crossbowSpd + 1;
    }
}

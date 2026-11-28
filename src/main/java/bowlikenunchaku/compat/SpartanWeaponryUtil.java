package bowlikenunchaku.compat;

import com.oblivioussp.spartanweaponry.item.ItemCrossbow;
import com.oblivioussp.spartanweaponry.item.ItemThrowingWeapon;
import net.minecraft.client.Minecraft;
import net.minecraft.item.IItemPropertyGetter;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.util.ResourceLocation;

public class SpartanWeaponryUtil {

    private static final ResourceLocation EMPTY_PROP_ID = new ResourceLocation("empty");

    public static boolean isCrossbow(Item item) {
        return item instanceof ItemCrossbow;
    }

    public static boolean isCrossbowLoaded(ItemStack itemStack) {
        return ((ItemCrossbow) itemStack.getItem()).isLoaded(itemStack);
    }

    public static int getCrossbowAimTicks(ItemStack itemStack) {
        return ((ItemCrossbow) itemStack.getItem()).getAimTicks(itemStack);
    }

    public static boolean isThrowingWeapon(Item item) {
        return item instanceof ItemThrowingWeapon;
    }

    public static boolean isThrowingWeaponLoaded(ItemStack itemStack) {
        IItemPropertyGetter emptyProperty = itemStack.getItem().getPropertyGetter(EMPTY_PROP_ID);
        return emptyProperty != null && emptyProperty.apply(
                itemStack,
                Minecraft.getMinecraft().player.getEntityWorld(),
                Minecraft.getMinecraft().player) == 0.0F;
    }

    public static int getThrowingWeaponAimTicks(ItemStack itemStack) {
        return ((ItemThrowingWeapon) itemStack.getItem()).getMaxChargeTicks(itemStack);
    }
}

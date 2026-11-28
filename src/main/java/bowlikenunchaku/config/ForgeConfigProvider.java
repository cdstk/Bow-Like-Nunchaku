package bowlikenunchaku.config;

import bowlikenunchaku.BowLikeNunchaku;
import net.minecraft.item.Item;
import org.apache.logging.log4j.Level;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import java.util.stream.Collectors;

public class ForgeConfigProvider {

    private static final Set<Class<?>> validNunchakuClasses = new HashSet<>();
    private static final Set<Class<?>> invalidNunchakuClasses = new HashSet<>();

    public static void init(){
        ForgeConfigProvider.initClientNunchakus();
    }


    public static boolean isBowNunchaku(Item item){
        if(ForgeConfigHandler.client.itemIDBlacklist.contains(item.getRegistryName())) return false;
        if(ForgeConfigHandler.client.itemIDWhitelist.contains(item.getRegistryName())) return true;
        for(Class<?> clazz : invalidNunchakuClasses) {
            if(clazz.isInstance(item)) return false;
        }
        for(Class<?> clazz : validNunchakuClasses) {
            if(clazz.isInstance(item)) return true;
        }
        return false;
    }

    public static void initClientNunchakus(){
        ForgeConfigProvider.validNunchakuClasses.clear();
        ForgeConfigProvider.invalidNunchakuClasses.clear();
        ForgeConfigProvider.validNunchakuClasses.addAll(Arrays.stream(ForgeConfigHandler.client.itemClassWhitelist)
                .map(line -> {
                    try {
                        return Class.forName(line.trim());
                    } catch (ClassNotFoundException e) {
                        BowLikeNunchaku.LOGGER.log(Level.WARN, "Whitelist Item Class not found for entry: {}, ignoring", line);
                        return null;
                    }
                })
                .filter(Objects::nonNull)
                .collect(Collectors.toSet()));
        ForgeConfigProvider.invalidNunchakuClasses.addAll(Arrays.stream(ForgeConfigHandler.client.itemClassBlacklist)
                .map(line -> {
                    try {
                        return Class.forName(line.trim());
                    } catch (ClassNotFoundException e) {
                        BowLikeNunchaku.LOGGER.log(Level.WARN, "Blacklist Item Class not found for entry: {}, ignoring", line);
                        return null;
                    }
                })
                .filter(Objects::nonNull)
                .collect(Collectors.toSet()));
    }
}

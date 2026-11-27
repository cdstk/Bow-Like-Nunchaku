package bowlikenunchaku;

import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.Instance;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(
        modid = BowLikeNunchaku.MODID,
        version = BowLikeNunchaku.VERSION,
        name = BowLikeNunchaku.NAME,
        dependencies = "required-after:fermiumbooter@[1.5.2,);",
        clientSideOnly = true
)
public class BowLikeNunchaku {
    public static final String MODID = "bowlikenunchaku";
    public static final String VERSION = "0.0.0";
    public static final String NAME = "Bow Like Nunchaku";
    public static final Logger LOGGER = LogManager.getLogger();
    public static boolean completedLoading = false;
	
	@Instance(MODID)
	public static BowLikeNunchaku instance;
	
	@Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
    }

    @Mod.EventHandler
    public void postInit(FMLPostInitializationEvent event) {
        completedLoading = true;
    }
}
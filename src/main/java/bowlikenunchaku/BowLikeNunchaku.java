package bowlikenunchaku;

import bowlikenunchaku.config.ForgeConfigProvider;
import bowlikenunchaku.handlers.BowNunchakuHandler;
import bowlikenunchaku.handlers.HudRenderer;
import bowlikenunchaku.handlers.KeyHandler;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.Instance;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPostInitializationEvent;
import net.minecraftforge.fml.common.event.FMLPreInitializationEvent;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@Mod(
        modid = Tags.MODID,
        version = Tags.VERSION,
        name = Tags.NAME,
        dependencies = "required-after:betterconfig@[1.3.0,);",
        clientSideOnly = true
)
public class BowLikeNunchaku {
    public static final Logger LOGGER = LogManager.getLogger();
    public static boolean completedLoading = false;
	
	@Instance(Tags.MODID)
	public static BowLikeNunchaku instance;
	
	@Mod.EventHandler
    public void preInit(FMLPreInitializationEvent event) {
        MinecraftForge.EVENT_BUS.register(HudRenderer.class);
        MinecraftForge.EVENT_BUS.register(BowNunchakuHandler.class);
    }

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        KeyHandler.initKeybind();
    }

    @Mod.EventHandler
    public void postInit(FMLPostInitializationEvent event) {
        ForgeConfigProvider.init();
        completedLoading = true;
    }
}
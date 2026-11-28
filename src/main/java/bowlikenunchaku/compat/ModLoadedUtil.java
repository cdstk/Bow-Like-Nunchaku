package bowlikenunchaku.compat;

import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.versioning.DefaultArtifactVersion;
import net.minecraftforge.fml.common.versioning.VersionRange;

import java.util.List;

public abstract class ModLoadedUtil {


    public static final String SPARTAN_WEAPONRY_MODID = "spartanweaponry";
    public static final String BETTER_SURVIVAL_MODID = "mujmajnkraftsbettersurvival";

    public static LoadedContainer spartanWeaponry = new LoadedContainer(SPARTAN_WEAPONRY_MODID);
    public static LoadedContainer betterSurvival = new LoadedContainer(BETTER_SURVIVAL_MODID);

    // Nischhelm style
    public static boolean versionInRange(LoadedContainer container, String version) {
        if (!container.isLoaded()) return false;
        VersionRange range;
        try {
            range = VersionRange.createFromVersionSpec(version);
        } catch (Exception e) {
            return false;
        }
        return range.containsVersion(container.getVersion());
    }

    public static class LoadedContainer{
        private Boolean isLoaded = null;
        private DefaultArtifactVersion version;
        private final String key;
        private String name;
        public List<String> authorList;
        private LoadedContainer(String key){
            this.key = key;
        }
        public boolean isLoaded(){
            if(this.isLoaded == null) isLoaded = Loader.isModLoaded(key);
            return isLoaded;
        }
        public DefaultArtifactVersion getVersion(){
            if(version == null) version = new DefaultArtifactVersion(Loader.instance().getIndexedModList().get(key).getVersion());
            return version;
        }
        public String getName(){
            if(name == null) name = Loader.instance().getIndexedModList().get(key).getName();
            return name;
        }
        public boolean containsAuthor(String author) {
            if(authorList == null) authorList = Loader.instance().getIndexedModList().get(key).getMetadata().authorList;
            return authorList.contains(author);
        }
    }
}

package de.melanx.MoreVanillaTools.compat;

import net.minecraft.resources.Identifier;
import net.neoforged.fml.ModList;

public class FarmersDelightCompat {

    public static final String MODID = "farmersdelight";

    public static Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(MODID, path);
    }

    public static boolean isFarmersDelightLoaded() {
        return ModList.get().isLoaded(MODID);
    }
}

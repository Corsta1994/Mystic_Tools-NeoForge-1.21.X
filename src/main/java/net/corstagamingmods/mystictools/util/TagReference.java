package net.corstagamingmods.mystictools.util;

import net.minecraft.resources.ResourceLocation;

public class TagReference {

    public static final ResourceLocation ORETYPE = location("c:ores/tin");
    public static final ResourceLocation ORETYPE2 = location("c:ores/mystic");

    public static final String MOD_ID = "mystictools";
    public static String tab() {
        return String.format("itemGroup.%s", MOD_ID);
    }
    public static ResourceLocation location(String pathIn) {
        return ResourceLocation.tryParse(pathIn);
    }
    public static ResourceLocation forge(String path) {
        return ResourceLocation.fromNamespaceAndPath("c", path);
    }
//    public static ResourceLocation raw_ores(String path) {
//        return forge("raw_ores/" + path);
//    }
//    public static ResourceLocation material(String path) {
//        return forge("raw_materials/" + path);
//    }
//    public static ResourceLocation ingot(String path) {
//        return forge("ingots/" + path);
//    }
//    public static ResourceLocation dust(String path) {
//        return forge("dusts/" + path);
//    }
//    public static ResourceLocation dirty(String path) {
//        return forge("dirty_dusts/" + path);
//    }
//    public static ResourceLocation shard(String path) {
//        return forge("shards/" + path);
//    }
//    public static ResourceLocation clump(String path) {
//        return forge("clumps/" + path);
//    }
//    public static ResourceLocation crystal(String path) {
//        return forge("crystals/" + path);
//    }
//    public static ResourceLocation nugget(String path) {
//        return forge("nuggets/" + path);
//    }
//    public static ResourceLocation ore(String path) {
//        return forge("ores/" + path);
//    }
//    public static ResourceLocation rod(String path) {
//        return forge("rods/" + path);
//    }
//    public static ResourceLocation plate(String path) {
//        return forge("plates/" + path);
//    }
    public static ResourceLocation block(String path) {
        return forge("storage_blocks/" + path);
    }
//    public static ResourceLocation raw_block(String path) {
//        return forge("raw_blocks/" + path);
//    }
}

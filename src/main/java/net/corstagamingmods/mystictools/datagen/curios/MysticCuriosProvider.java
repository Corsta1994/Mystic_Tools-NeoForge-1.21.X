package net.corstagamingmods.mystictools.datagen.curios;

import net.corstagamingmods.mystictools.MysticTools;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import top.theillusivec4.curios.api.CuriosDataProvider;
import top.theillusivec4.curios.api.type.capability.ICurio;

import java.util.concurrent.CompletableFuture;

public class MysticCuriosProvider extends CuriosDataProvider {
    public MysticCuriosProvider(PackOutput output, ExistingFileHelper fileHelper, CompletableFuture<HolderLookup.Provider> registries) {
        super(MysticTools.MOD_ID, output, fileHelper, registries);
    }

    @Override
    public void generate(HolderLookup.Provider registries, ExistingFileHelper fileHelper) {
        this.createSlot("mystic_ring_slot").size(2).dropRule(ICurio.DropRule.ALWAYS_KEEP).addCosmetic(true);
        this.createSlot("mystic_charm_slot").size(2).dropRule(ICurio.DropRule.ALWAYS_KEEP).addCosmetic(true);
        this.createSlot("mystic_back_slot").size(1).dropRule(ICurio.DropRule.ALWAYS_KEEP).addCosmetic(true);
        this.createSlot("mystic_necklace_slot").size(1).dropRule(ICurio.DropRule.ALWAYS_KEEP).addCosmetic(true);
        this.createSlot("mystic_belt_slot").size(1).dropRule(ICurio.DropRule.ALWAYS_KEEP).addCosmetic(true);
        this.createSlot("mystic_battery_slot").size(1).dropRule(ICurio.DropRule.ALWAYS_KEEP).addCosmetic(true);
        this.createSlot("mystic_plushie_slot").size(1).dropRule(ICurio.DropRule.ALWAYS_KEEP).addCosmetic(true);
        this.createEntities("curio").addPlayer().addSlots("mystic_ring_slot", "mystic_back_slot", "mystic_necklace_slot", "mystic_belt_slot", "mystic_battery_slot", "mystic_plushie_slot", "mystic_charm_slot");
    }
}

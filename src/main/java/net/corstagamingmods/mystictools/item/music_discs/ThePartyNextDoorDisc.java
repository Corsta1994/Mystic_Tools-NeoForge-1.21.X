package net.corstagamingmods.mystictools.item.music_discs;

import net.corstagamingmods.mystictools.sound.ThePartyNextDoorSounds;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public class ThePartyNextDoorDisc extends Item {
    public ThePartyNextDoorDisc() {
        super(new Properties().jukeboxPlayable(ThePartyNextDoorSounds.THE_PARTY_NEXT_DOOR_KEY).stacksTo(1).rarity(Rarity.EPIC).component(DataComponents.ENCHANTMENT_GLINT_OVERRIDE, true));
    }
}

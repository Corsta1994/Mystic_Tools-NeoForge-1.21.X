package net.corstagamingmods.mystictools.block.entity.machine;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.block.entity.CustomBlockEntities;
import net.corstagamingmods.mystictools.config.MachinesConfig;
import net.corstagamingmods.mystictools.item.ItemsRegister;
import net.corstagamingmods.mystictools.screen.custom.MusicSynthesizerMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.Containers;
import net.minecraft.world.SimpleContainer;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.ContainerData;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class MusicSynthesizerBlockEntity extends AbstractMachineBlockEntity {
    public static final int BLANK_DISC_SLOT = 0;
    public static final int OUTPUT_SLOT = 1;
    public static final int UPGRADE_SLOT_1 = 2;
    public static final int UPGRADE_SLOT_2 = 3;
    public static final int UPGRADE_SLOT_3 = 4;

    public static final TagKey<Item> COMMON_MUSIC_DISCS = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("c", "music_discs"));
    public static final TagKey<Item> MOD_MUSIC_DISCS = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "music_discs"));

    private String selectedDiscId = "";
    private int progress = 0;
    private int maxProgress = 100;

    protected final ContainerData data = new ContainerData() {
        @Override
        public int get(int index) {
            long stored = energyStorage.getLongEnergyStored();
            long max = energyStorage.getLongMaxEnergyStored();
            return switch (index) {
                case 0 -> progress;
                case 1 -> maxProgress;
                case 2 -> (int) stored;
                case 3 -> (int) (stored >>> 32);
                case 4 -> (int) max;
                case 5 -> (int) (max >>> 32);
                default -> 0;
            };
        }

        @Override
        public void set(int index, int value) {
            switch (index) {
                case 0 -> progress = value;
                case 1 -> maxProgress = Math.max(1, value);
            }
        }

        @Override
        public int getCount() {
            return 6;
        }
    };

    public MusicSynthesizerBlockEntity(BlockPos pos, BlockState state) {
        super(
                CustomBlockEntities.MUSIC_SYNTHESIZER_BE.get(),
                pos,
                state,
                2,
                new int[]{},
                MachinesConfig.SYNTHESIZER_CAPACITY.get(),
                MachinesConfig.SYNTHESIZER_MAX_TRANSFER.get(),
                0L
        );

        sideModes.put(RelativeSide.TOP, SideMode.INPUT);
        sideModes.put(RelativeSide.LEFT, SideMode.INPUT);
        sideModes.put(RelativeSide.RIGHT, SideMode.INPUT);
        sideModes.put(RelativeSide.FRONT, SideMode.INPUT);
        sideModes.put(RelativeSide.BOTTOM, SideMode.OUTPUT);
        sideModes.put(RelativeSide.BACK, SideMode.OUTPUT);
    }

    /** Dynamically collects all music discs from #c:music_discs & #mystictools:music_discs (excluding blank_disc) */
    public static List<Item> getAllSynthesizableDiscs() {
        Set<Item> found = new LinkedHashSet<>();
        for (Item item : BuiltInRegistries.ITEM) {
            if (item == ItemsRegister.BLANK_DISC.get()) continue;
            ItemStack sample = new ItemStack(item);
            if (sample.is(COMMON_MUSIC_DISCS) || sample.is(MOD_MUSIC_DISCS) || sample.has(DataComponents.JUKEBOX_PLAYABLE)) {
                found.add(item);
            }
        }
        List<Item> sorted = new ArrayList<>(found);
        sorted.sort(Comparator.comparing(i -> BuiltInRegistries.ITEM.getKey(i).toString()));
        return sorted;
    }

    public String getSelectedDiscId() {
        return selectedDiscId;
    }

    public void setSelectedDiscId(String id) {
        this.selectedDiscId = id == null ? "" : id;
        this.progress = 0;
        setChanged();
        if (level != null && !level.isClientSide()) {
            level.sendBlockUpdated(worldPosition, getBlockState(), getBlockState(), 3);
        }
    }

    public ItemStack getSelectedDiscStack() {
        if (!selectedDiscId.isEmpty()) {
            ResourceLocation rl = ResourceLocation.tryParse(selectedDiscId);
            if (rl != null && BuiltInRegistries.ITEM.containsKey(rl)) {
                Item item = BuiltInRegistries.ITEM.get(rl);
                if (isValidTargetDisc(item)) {
                    return new ItemStack(item);
                }
            }
        }
        return ItemStack.EMPTY;
    }

    public static boolean isValidTargetDisc(Item item) {
        if (item == null || item == ItemsRegister.BLANK_DISC.get()) return false;
        ItemStack stack = new ItemStack(item);
        return stack.is(COMMON_MUSIC_DISCS) || stack.is(MOD_MUSIC_DISCS) || stack.has(DataComponents.JUKEBOX_PLAYABLE);
    }

    public static String getDiscSongTitle(ItemStack stack, @Nullable Level level) {
        if (stack.isEmpty()) return "None";
        net.minecraft.world.item.JukeboxPlayable playable = stack.get(DataComponents.JUKEBOX_PLAYABLE);
        if (playable != null && level != null) {
            var songOpt = playable.song().unwrap(level.registryAccess());
            if (songOpt.isPresent()) {
                return songOpt.get().value().description().getString();
            }
        }
        return stack.getHoverName().getString();
    }


    public static void serverTick(Level level, BlockPos pos, BlockState state, MusicSynthesizerBlockEntity synth) {
        boolean dirty = false;

        if (level.getGameTime() % 8 == 0) {
            if (synth.autoInput) synth.pullItemsFromNeighbors();
            if (synth.autoOutput) synth.pushItemsToNeighbors();
        }

        ItemStack blank = synth.inventory.getStackInSlot(BLANK_DISC_SLOT);
        ItemStack target = synth.getSelectedDiscStack();

        if (!blank.isEmpty() && blank.is(ItemsRegister.BLANK_DISC.get()) && !target.isEmpty()
                && synth.canRunWithRedstone() && synth.canAcceptOutput(target)) {

            int baseTime = MachinesConfig.SYNTHESIZER_CRAFT_TICKS.get();
            synth.maxProgress = Math.max(1, (int) Math.round(baseTime / synth.getSpeedMultiplier()));
            long fePerTick = Math.max(1L, Math.round(MachinesConfig.SYNTHESIZER_ENERGY_PER_TICK.get() * synth.getEfficiencyMultiplier()));

            if (synth.energyStorage.getLongEnergyStored() >= fePerTick) {
                synth.energyStorage.consumeEnergyInternal(fePerTick);
                synth.progress++;
                dirty = true;

                if (synth.progress >= synth.maxProgress) {
                    blank.shrink(1);
                    if (blank.isEmpty()) synth.inventory.setStackInSlot(BLANK_DISC_SLOT, ItemStack.EMPTY);
                    synth.insertOutput(target.copy());
                    synth.progress = 0;
                }
            }
        } else if (synth.progress != 0) {
            synth.progress = 0;
            dirty = true;
        }

        if (dirty) synth.setChanged();
    }

    private boolean canAcceptOutput(ItemStack result) {
        ItemStack out = inventory.getStackInSlot(OUTPUT_SLOT);
        if (out.isEmpty()) return true;
        return ItemStack.isSameItemSameComponents(out, result)
                && out.getCount() + result.getCount() <= out.getMaxStackSize();
    }

    private void insertOutput(ItemStack result) {
        ItemStack out = inventory.getStackInSlot(OUTPUT_SLOT);
        if (out.isEmpty()) inventory.setStackInSlot(OUTPUT_SLOT, result.copy());
        else out.grow(result.getCount());
    }

    @Override
    protected boolean isMachineItemValid(int slot, ItemStack stack) {
        return slot == BLANK_DISC_SLOT && stack.is(ItemsRegister.BLANK_DISC.get());
    }

    @Override protected Set<Integer> getInputSlots() { return Set.of(BLANK_DISC_SLOT); }
    @Override protected Set<Integer> getOutputSlots() { return Set.of(OUTPUT_SLOT); }

    public void drops() {
        if (level == null) return;
        SimpleContainer container = new SimpleContainer(inventory.getSlots());
        for (int i = 0; i != inventory.getSlots(); i++) container.setItem(i, inventory.getStackInSlot(i));
        Containers.dropContents(level, worldPosition, container);
    }

    @Override public Component getDisplayName() { return Component.translatable("block.mystictools.music_synthesizer"); }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory playerInventory, Player player) {
        return new MusicSynthesizerMenu(containerId, playerInventory, this, this.data);
    }

    @Override
    protected void saveAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.saveAdditional(tag, registries);
        tag.putString("SelectedDisc", selectedDiscId);
        tag.putInt("Progress", progress);
        tag.putInt("MaxProgress", maxProgress);
    }

    @Override
    protected void loadAdditional(CompoundTag tag, HolderLookup.Provider registries) {
        super.loadAdditional(tag, registries);
        selectedDiscId = tag.getString("SelectedDisc");
        progress = tag.getInt("Progress");
        maxProgress = Math.max(1, tag.getInt("MaxProgress"));
    }
}

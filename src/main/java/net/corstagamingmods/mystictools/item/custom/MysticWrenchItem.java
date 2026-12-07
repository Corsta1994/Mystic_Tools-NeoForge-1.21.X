package net.corstagamingmods.mystictools.item.custom;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.block.custom.PipeBlock;
import net.corstagamingmods.mystictools.block.entity.crystal.EnergyCrystalBlockEntity;
import net.corstagamingmods.mystictools.block.entity.machine.AbstractMachineBlockEntity;
import net.corstagamingmods.mystictools.block.entity.machine.MysticAltarBlockEntity;
import net.corstagamingmods.mystictools.block.entity.machine.RelativeSide;
import net.corstagamingmods.mystictools.block.entity.machine.SideMode;
import net.corstagamingmods.mystictools.block.entity.pipe.PipeBlockEntity;
import net.corstagamingmods.mystictools.block.entity.pipe.PipeEndpointConfig;
import net.corstagamingmods.mystictools.screen.custom.PipeMenu;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.CustomData;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.util.TriState;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import org.jetbrains.annotations.Nullable;

import java.util.List;

@EventBusSubscriber(modid = MysticTools.MOD_ID)
public class MysticWrenchItem extends Item {

    public enum WrenchMode {
        WRENCH(0, 0.0F, "Wrench", ChatFormatting.AQUA, "Sneak + Right-Click machines or pipes to dismantle."),
        ROTATE(1, 1.0F, "Rotate", ChatFormatting.GOLD, "Right-Click machines to rotate facing direction."),
        CONFIGURE(2, 2.0F, "Configure", ChatFormatting.GREEN, "Configure pipe ends or toggle altar/crystal modes."),
        BIND(3, 3.0F, "Bind", ChatFormatting.LIGHT_PURPLE, "Sneak + Right-Click Crystal to bind; Right-Click targets to link.");

        public final int id;
        public final float modelPredicateValue;
        public final String displayName;
        public final ChatFormatting color;
        public final String description;

        WrenchMode(int id, float modelPredicateValue, String displayName, ChatFormatting color, String description) {
            this.id = id;
            this.modelPredicateValue = modelPredicateValue;
            this.displayName = displayName;
            this.color = color;
            this.description = description;
        }

        public WrenchMode next(boolean reverse) {
            WrenchMode[] vals = values();
            int idx = (this.ordinal() + (reverse ? -1 : 1) + vals.length) % vals.length;
            return vals[idx];
        }

        public static WrenchMode byId(int id) {
            for (WrenchMode m : values()) {
                if (m.id == id) return m;
            }
            return WRENCH;
        }
    }

    public MysticWrenchItem(Properties properties) {
        super(properties.stacksTo(1));
    }

    // Prevent machine GUIs from opening when right-clicking in BIND, ROTATE, or CONFIGURE mode
    @SubscribeEvent
    public static void onRightClickBlock(PlayerInteractEvent.RightClickBlock event) {
        ItemStack stack = event.getItemStack();
        if (stack.getItem() instanceof MysticWrenchItem) {
            WrenchMode mode = getMode(stack);
            if (mode == WrenchMode.BIND || mode == WrenchMode.ROTATE || mode == WrenchMode.CONFIGURE) {
                event.setUseBlock(TriState.FALSE);
                event.setUseItem(TriState.TRUE);
            }
        }
    }

    // --- Mode & Bound Crystal Data Helpers ---
    public static WrenchMode getMode(ItemStack stack) {
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        if (data == null || data.isEmpty()) return WrenchMode.WRENCH;
        return WrenchMode.byId(data.copyTag().getInt("WrenchMode"));
    }

    public static void setMode(ItemStack stack, WrenchMode mode) {
        CustomData existing = stack.get(DataComponents.CUSTOM_DATA);
        CompoundTag tag = existing != null ? existing.copyTag() : new CompoundTag();
        tag.putInt("WrenchMode", mode.id);
        CustomData.set(DataComponents.CUSTOM_DATA, stack, tag);
    }

    public static void cycleMode(ItemStack stack, Player player, boolean reverse) {
        WrenchMode next = getMode(stack).next(reverse);
        setMode(stack, next);
        player.displayClientMessage(
                Component.literal("Wrench Mode: ")
                        .withStyle(ChatFormatting.GRAY)
                        .append(Component.literal(next.displayName).withStyle(next.color, ChatFormatting.BOLD)),
                true
        );
    }

    public static void setBoundCrystalPos(ItemStack stack, @Nullable BlockPos pos) {
        CustomData existing = stack.get(DataComponents.CUSTOM_DATA);
        CompoundTag tag = existing != null ? existing.copyTag() : new CompoundTag();
        if (pos == null) {
            tag.remove("BoundCrystal");
            tag.remove("BoundCrystalX");
            tag.remove("BoundCrystalY");
            tag.remove("BoundCrystalZ");
        } else {
            tag.putInt("BoundCrystalX", pos.getX());
            tag.putInt("BoundCrystalY", pos.getY());
            tag.putInt("BoundCrystalZ", pos.getZ());
        }
        CustomData.set(DataComponents.CUSTOM_DATA, stack, tag);
    }

    public static @Nullable BlockPos getBoundCrystalPos(ItemStack stack) {
        CustomData data = stack.get(DataComponents.CUSTOM_DATA);
        if (data == null || data.isEmpty()) return null;
        CompoundTag tag = data.copyTag();
        if (!tag.contains("BoundCrystalX")) return null;
        return new BlockPos(
                tag.getInt("BoundCrystalX"),
                tag.getInt("BoundCrystalY"),
                tag.getInt("BoundCrystalZ")
        );
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand usedHand) {
        ItemStack stack = player.getItemInHand(usedHand);
        if (player.isShiftKeyDown()) {
            if (!level.isClientSide()) {
                cycleMode(stack, player, false);
                level.playSound(null, player.blockPosition(), SoundEvents.UI_BUTTON_CLICK.value(), SoundSource.PLAYERS, 0.5F, 1.4F);
            }
            return InteractionResultHolder.sidedSuccess(stack, level.isClientSide());
        }
        return InteractionResultHolder.pass(stack);
    }

    @Override
    public InteractionResult useOn(UseOnContext context) {
        Level level = context.getLevel();
        BlockPos pos = context.getClickedPos();
        Player player = context.getPlayer();
        if (player == null) return InteractionResult.PASS;

        ItemStack wrench = context.getItemInHand();
        WrenchMode mode = getMode(wrench);
        BlockState state = level.getBlockState(pos);
        Direction clickedFace = context.getClickedFace();

        // 1. BIND Mode (Wireless Crystals, I/O Crystals & Draconic Evolution Crystals)
        if (mode == WrenchMode.BIND) {
            if (level.isClientSide()) return InteractionResult.SUCCESS;

            if (player.isShiftKeyDown()) {
                var be = level.getBlockEntity(pos);
                if (be instanceof EnergyCrystalBlockEntity
                        || be instanceof net.corstagamingmods.mystictools.block.entity.machine.AutoJukeboxBlockEntity
                        || net.corstagamingmods.mystictools.compat.draconic.DraconicCrystalCompat.isDraconicCrystal(be)) {
                    setBoundCrystalPos(wrench, pos);
                    level.playSound(null, pos, SoundEvents.EXPERIENCE_ORB_PICKUP, SoundSource.BLOCKS, 0.8F, 1.4F);
                    String label = (be instanceof net.corstagamingmods.mystictools.block.entity.machine.AutoJukeboxBlockEntity)
                            ? "Auto Jukebox" : "Crystal";
                    player.displayClientMessage(
                            Component.literal("Bound Wrench to " + label + " at [" + pos.getX() + ", " + pos.getY() + ", " + pos.getZ() + "]")
                                    .withStyle(ChatFormatting.LIGHT_PURPLE, ChatFormatting.BOLD),
                            true
                    );
                } else {
                    setBoundCrystalPos(wrench, null);
                    player.displayClientMessage(Component.literal("Cleared Binding").withStyle(ChatFormatting.GRAY), true);
                }
                return InteractionResult.CONSUME;
            }


            BlockPos boundPos = getBoundCrystalPos(wrench);
            if (boundPos == null) {
                player.displayClientMessage(
                        Component.literal("Sneak + Right-Click a Crystal first to bind this wrench!").withStyle(ChatFormatting.YELLOW),
                        true
                );
                return InteractionResult.CONSUME;
            }

            var boundBe = level.getBlockEntity(boundPos);

            // Case 0: Bound to an Auto Jukebox -> link/unlink Wireless Speakers!
            if (boundBe instanceof net.corstagamingmods.mystictools.block.entity.machine.AutoJukeboxBlockEntity boundJukebox) {
                if (level.getBlockState(pos).getBlock() instanceof net.corstagamingmods.mystictools.block.custom.WirelessSpeakerBlock) {
                    boundJukebox.toggleSpeakerLink(pos, player);
                    level.playSound(null, pos, SoundEvents.UI_BUTTON_CLICK.value(), SoundSource.BLOCKS, 0.7F, 1.3F);
                } else {
                    player.displayClientMessage(Component.literal("Right-Click a Wireless Speaker to link it to the Auto Jukebox!")
                            .withStyle(ChatFormatting.YELLOW), true);
                }
                return InteractionResult.CONSUME;
            }


            // Case A: Bound to one of our Mystic/Mythic Crystals
            if (boundBe instanceof EnergyCrystalBlockEntity boundCrystal) {
                boundCrystal.toggleLink(pos, clickedFace, player);
                level.playSound(null, pos, SoundEvents.UI_BUTTON_CLICK.value(), SoundSource.BLOCKS, 0.7F, 1.3F);
                return InteractionResult.CONSUME;

            }


            // Case B: Bound to a Draconic Evolution Crystal
            if (net.corstagamingmods.mystictools.compat.draconic.DraconicCrystalCompat.isDraconicCrystal(boundBe)) {
                if (level.getBlockEntity(pos) instanceof EnergyCrystalBlockEntity targetMysticCrystal) {
                    targetMysticCrystal.toggleLink(boundPos, clickedFace, player);
                    level.playSound(null, pos, SoundEvents.UI_BUTTON_CLICK.value(), SoundSource.BLOCKS, 0.7F, 1.3F);
                } else if (net.corstagamingmods.mystictools.compat.draconic.DraconicCrystalCompat.tryLinkDraconicCrystals(level, boundPos, pos, clickedFace, player)) {
                    level.playSound(null, pos, SoundEvents.UI_BUTTON_CLICK.value(), SoundSource.BLOCKS, 0.7F, 1.3F);
                } else {
                    player.displayClientMessage(
                            Component.literal("Could not link Draconic Crystal to this target.").withStyle(ChatFormatting.RED),
                            true
                    );
                }
                return InteractionResult.CONSUME;
            }

            setBoundCrystalPos(wrench, null);
            player.displayClientMessage(Component.literal("Bound Crystal no longer exists — binding cleared.").withStyle(ChatFormatting.RED), true);
            return InteractionResult.CONSUME;
        }


        // 2. Energy Crystal Interactions (CONFIGURE / WRENCH)
        if (level.getBlockEntity(pos) instanceof EnergyCrystalBlockEntity crystal) {
            if (level.isClientSide()) return InteractionResult.SUCCESS;
            if (mode == WrenchMode.CONFIGURE && crystal.getKind() == EnergyCrystalBlockEntity.CrystalKind.IO) {
                crystal.toggleIoMode(player);
                level.playSound(null, pos, SoundEvents.UI_BUTTON_CLICK.value(), SoundSource.BLOCKS, 0.6F, 1.2F);
                return InteractionResult.CONSUME;
            }
            if (mode == WrenchMode.WRENCH && player.isShiftKeyDown()) {
                crystal.clearAllLinks();
                ItemStack drop = new ItemStack(state.getBlock().asItem());
                level.removeBlock(pos, false);
                level.playSound(null, pos, SoundEvents.ANVIL_PLACE, SoundSource.BLOCKS, 0.5F, 1.5F);
                if (!player.getInventory().add(drop)) {
                    Block.popResource(level, pos, drop);
                }
                return InteractionResult.CONSUME;
            }
        }
// 3. Mystic Altar Interactions (CONFIGURE / WRENCH)
        if (level.getBlockEntity(pos) instanceof MysticAltarBlockEntity altar) {
            if (level.isClientSide()) return InteractionResult.SUCCESS;
            if (mode == WrenchMode.CONFIGURE) {
                altar.toggleAutoStart(player);
                level.playSound(null, pos, SoundEvents.UI_BUTTON_CLICK.value(), SoundSource.BLOCKS, 0.6F, 1.2F);
                return InteractionResult.CONSUME;
            }
            if (mode == WrenchMode.WRENCH && player.isShiftKeyDown()) {
                altar.drops();
                altar.setPickedUpByWrench(true);
                ItemStack drop = new ItemStack(state.getBlock().asItem());
                level.removeBlock(pos, false);
                level.playSound(null, pos, SoundEvents.ANVIL_PLACE, SoundSource.BLOCKS, 0.5F, 1.5F);
                if (!player.getInventory().add(drop)) {
                    Block.popResource(level, pos, drop);
                }
                return InteractionResult.CONSUME;
            }
        }
// 4. Pipe & Cable Interactions
        if (level.getBlockEntity(pos) instanceof PipeBlockEntity pipe) {
            if (level.isClientSide()) return InteractionResult.SUCCESS;
            if (mode == WrenchMode.WRENCH && player.isShiftKeyDown()) {
                for (Direction dir : Direction.values()) {
                    var upg = pipe.getSideConfig(dir).upgrades;
                    for (int i = 0; i != upg.getSlots(); i++) {
                        ItemStack upgStack = upg.getStackInSlot(i);
                        if (!upgStack.isEmpty()) {
                            if (!player.getInventory().add(upgStack.copy())) {
                                Block.popResource(level, pos, upgStack.copy());
                            }
                            upg.setStackInSlot(i, ItemStack.EMPTY);
                        }
                    }
                }
                pipe.setPickedUpByWrench(true);
                ItemStack cleanPipe = new ItemStack(state.getBlock().asItem());
                level.removeBlock(pos, false);
                level.playSound(null, pos, SoundEvents.ANVIL_PLACE, SoundSource.BLOCKS, 0.5F, 1.5F);
                if (!player.getInventory().add(cleanPipe)) {
                    Block.popResource(level, pos, cleanPipe);
                }
                return InteractionResult.CONSUME;
            }
            if (mode == WrenchMode.CONFIGURE) {
                Direction clickedArm = PipeBlock.getClickedArm(pos, context.getClickLocation());
                Direction targetSide = pipe.resolveConfigureSide(clickedArm, clickedFace);
                var endpoint = pipe.getSideConfig(targetSide);
                boolean hasEndpoint = pipe.hasValidMachineEndpoint(targetSide);
                if (hasEndpoint
                        && player.isShiftKeyDown()
                        && pipe.getKind() != PipeBlockEntity.PipeKind.ENERGY) {
                    if (player instanceof ServerPlayer serverPlayer) {
                        final Direction menuSide = targetSide;
                        serverPlayer.openMenu(
                                new SimpleMenuProvider(
                                        (id, inv, p) -> new PipeMenu(id, inv, pipe, menuSide),
                                        Component.literal("Pipe Configuration (" + menuSide.getName().toUpperCase() + ")")
                                ),
                                buf -> {
                                    buf.writeBlockPos(pos);
                                    buf.writeInt(menuSide.get3DDataValue());
                                }
                        );
                    }
                    return InteractionResult.CONSUME;
                }
                if (hasEndpoint && clickedArm != null) {
                    endpoint.connectionMode = switch (endpoint.connectionMode) {
                        case NORMAL -> PipeEndpointConfig.ConnectionMode.INPUT;
                        case INPUT -> PipeEndpointConfig.ConnectionMode.OUTPUT;
                        case OUTPUT -> PipeEndpointConfig.ConnectionMode.DISCONNECTED;
                        case DISCONNECTED -> PipeEndpointConfig.ConnectionMode.NORMAL;
                    };
                } else {
                    Direction toggleSide = (clickedArm != null) ? clickedArm : clickedFace;
                    endpoint = pipe.getSideConfig(toggleSide);
                    targetSide = toggleSide;
                    endpoint.connectionMode = (endpoint.connectionMode == PipeEndpointConfig.ConnectionMode.DISCONNECTED)
                            ? PipeEndpointConfig.ConnectionMode.NORMAL
                            : PipeEndpointConfig.ConnectionMode.DISCONNECTED;
                }
                if (state.getBlock() instanceof PipeBlock pb) {
                    level.setBlock(pos, pb.computeConnections(level, pos, state), 3);
                }
                pipe.syncToClient();
                level.playSound(null, pos, SoundEvents.UI_BUTTON_CLICK.value(), SoundSource.BLOCKS, 0.6F, 1.2F);
                Component modeText = switch (endpoint.connectionMode) {
                    case NORMAL -> Component.literal("Normal").withStyle(ChatFormatting.AQUA, ChatFormatting.BOLD);
                    case INPUT -> Component.literal("Extract").withStyle(ChatFormatting.GOLD, ChatFormatting.BOLD);
                    case OUTPUT -> Component.literal("Insert").withStyle(ChatFormatting.BLUE, ChatFormatting.BOLD);
                    case DISCONNECTED -> Component.literal("Disabled").withStyle(ChatFormatting.RED, ChatFormatting.BOLD);
                };
                player.displayClientMessage(
                        Component.literal("Pipe [" + targetSide.getName().toUpperCase() + "]: ")
                                .withStyle(ChatFormatting.GRAY)
                                .append(modeText),
                        true
                );
                return InteractionResult.CONSUME;
            }
        }
// 5. Machine BlockEntity Interactions (WRENCH / ROTATE / CONFIGURE)
        if (level.getBlockEntity(pos) instanceof AbstractMachineBlockEntity machine) {
            if (level.isClientSide()) return InteractionResult.SUCCESS;
            if (mode == WrenchMode.WRENCH && player.isShiftKeyDown()) {
                dismantleMachine(level, pos, state, machine, player);
                return InteractionResult.CONSUME;
            }
            if (mode == WrenchMode.ROTATE && state.hasProperty(BlockStateProperties.HORIZONTAL_FACING)) {
                Direction current = state.getValue(BlockStateProperties.HORIZONTAL_FACING);
                Direction nextFacing = player.isShiftKeyDown() ? current.getCounterClockWise() : current.getClockWise();
                level.setBlock(pos, state.setValue(BlockStateProperties.HORIZONTAL_FACING, nextFacing), 3);
                level.playSound(null, pos, SoundEvents.ITEM_FRAME_ROTATE_ITEM, SoundSource.BLOCKS, 0.8F, 1.0F);
                return InteractionResult.CONSUME;
            }
            if (mode == WrenchMode.CONFIGURE) {
                Direction facing = state.getOptionalValue(BlockStateProperties.HORIZONTAL_FACING).orElse(Direction.NORTH);
                RelativeSide relSide = RelativeSide.fromWorldDirection(facing, clickedFace);
                machine.cycleSideMode(relSide);
                SideMode newMode = machine.getSideMode(relSide);
                level.playSound(null, pos, SoundEvents.UI_BUTTON_CLICK.value(), SoundSource.BLOCKS, 0.6F, 1.2F);
                player.displayClientMessage(
                        Component.literal(relSide.name() + " (" + clickedFace.getName().toUpperCase() + "): ")
                                .withStyle(ChatFormatting.GRAY)
                                .append(Component.literal(newMode.name()).withStyle(ChatFormatting.AQUA, ChatFormatting.BOLD)),
                        true
                );
                return InteractionResult.CONSUME;
            }
        }
        // 6. Creative Drawer Interactions (WRENCH / ROTATE)
        if (level.getBlockEntity(pos) instanceof net.corstagamingmods.mystictools.block.entity.machine.CreativeDrawerBlockEntity drawer) {
            if (level.isClientSide()) return InteractionResult.SUCCESS;
            if (mode == WrenchMode.WRENCH && player.isShiftKeyDown()) {
                ItemStack drop = new ItemStack(state.getBlock().asItem());
                drawer.saveToItem(drop, level.registryAccess());
                level.removeBlock(pos, false);
                level.playSound(null, pos, SoundEvents.ANVIL_PLACE, SoundSource.BLOCKS, 0.5F, 1.5F);
                if (!player.getInventory().add(drop)) {
                    Block.popResource(level, pos, drop);
                }
                return InteractionResult.CONSUME;
            }
            if (mode == WrenchMode.ROTATE && state.hasProperty(BlockStateProperties.HORIZONTAL_FACING)) {
                Direction current = state.getValue(BlockStateProperties.HORIZONTAL_FACING);
                Direction nextFacing = player.isShiftKeyDown() ? current.getCounterClockWise() : current.getClockWise();
                level.setBlock(pos, state.setValue(BlockStateProperties.HORIZONTAL_FACING, nextFacing), 3);
                level.playSound(null, pos, SoundEvents.ITEM_FRAME_ROTATE_ITEM, SoundSource.BLOCKS, 0.8F, 1.0F);
                return InteractionResult.CONSUME;
            }
        }

        return InteractionResult.PASS;
    }

    public static void dismantleMachine(Level level, BlockPos pos, BlockState state, AbstractMachineBlockEntity machine, Player player) {
        ItemStack drop = new ItemStack(state.getBlock().asItem());
        machine.saveToItem(drop, level.registryAccess());
        machine.setPickedUpByWrench(true);
        level.removeBlock(pos, false);
        level.playSound(null, pos, SoundEvents.ANVIL_PLACE, SoundSource.BLOCKS, 0.5F, 1.5F);
        if (!player.getInventory().add(drop)) {
            Block.popResource(level, pos, drop);
        }
    }
    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, List tooltipComponents, TooltipFlag tooltipFlag) {
        WrenchMode mode = getMode(stack);
        tooltipComponents.add(Component.literal("Mode: ").withStyle(ChatFormatting.GRAY)
                .append(Component.literal(mode.displayName).withStyle(mode.color, ChatFormatting.BOLD)));
        tooltipComponents.add(Component.literal(mode.description).withStyle(ChatFormatting.WHITE));
        BlockPos bound = getBoundCrystalPos(stack);
        if (bound != null) {
            tooltipComponents.add(Component.literal("Bound Crystal: [" + bound.getX() + ", " + bound.getY() + ", " + bound.getZ() + "]")
                    .withStyle(ChatFormatting.LIGHT_PURPLE));
        }
        tooltipComponents.add(Component.literal("Sneak + Scroll or Sneak + Right-Click air to switch mode.")
                .withStyle(ChatFormatting.DARK_GRAY));
    }
}
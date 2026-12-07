package net.corstagamingmods.mystictools.block.custom;

import net.corstagamingmods.mystictools.screen.custom.MysticAnvilMenu;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.AnvilBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraft.world.phys.BlockHitResult;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.function.BooleanSupplier;
import java.util.function.DoubleSupplier;
import java.util.function.IntSupplier;
import java.util.function.Supplier;

public class MysticAnvilBlock extends AnvilBlock {
    private final Component menuTitle;
    private final BooleanSupplier unbreakable;
    private final DoubleSupplier xpMultiplier;
    private final IntSupplier maxLevelCap;
    private final BooleanSupplier preserveRepairCost;
    private final Supplier<List<Component>> tooltipSupplier;

    public MysticAnvilBlock(
            Component menuTitle,
            BooleanSupplier unbreakable,
            DoubleSupplier xpMultiplier,
            IntSupplier maxLevelCap,
            BooleanSupplier preserveRepairCost,
            Supplier<List<Component>> tooltipSupplier
    ) {
        super(BlockBehaviour.Properties.of()
                .mapColor(MapColor.METAL)
                .requiresCorrectToolForDrops()
                .strength(5.0F, 1200.0F)
                .sound(SoundType.ANVIL)
                .pushReaction(PushReaction.BLOCK));
        this.menuTitle = menuTitle;
        this.unbreakable = unbreakable;
        this.xpMultiplier = xpMultiplier;
        this.maxLevelCap = maxLevelCap;
        this.preserveRepairCost = preserveRepairCost;
        this.tooltipSupplier = tooltipSupplier;
    }
    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hitResult) {
        if (!level.isClientSide() && player instanceof ServerPlayer serverPlayer) {
            double mult = xpMultiplier.getAsDouble();
            serverPlayer.openMenu(getMenuProvider(state, level, pos), buf -> buf.writeDouble(mult));
        }
        return InteractionResult.sidedSuccess(level.isClientSide());
    }


    @Override
    @Nullable
    public MenuProvider getMenuProvider(BlockState state, Level level, BlockPos pos) {
        return new SimpleMenuProvider(
                (containerId, playerInventory, player) -> new MysticAnvilMenu(
                        containerId,
                        playerInventory,
                        ContainerLevelAccess.create(level, pos),
                        unbreakable,
                        xpMultiplier,
                        maxLevelCap,
                        preserveRepairCost
                ),
                menuTitle
        );
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltipComponents, TooltipFlag tooltipFlag) {
        tooltipComponents.addAll(tooltipSupplier.get());
        super.appendHoverText(stack, context, tooltipComponents, tooltipFlag);
    }
}

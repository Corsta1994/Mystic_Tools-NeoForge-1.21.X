package net.corstagamingmods.mystictools.fluid;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.block.BlocksRegister;
import net.corstagamingmods.mystictools.item.ItemsRegister;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.client.extensions.common.IClientFluidTypeExtensions;
import net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent;
import net.neoforged.neoforge.common.SoundActions;
import net.neoforged.neoforge.fluids.BaseFlowingFluid;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

import java.util.function.Supplier;

public class ModFluids {

    public static final DeferredRegister<FluidType> FLUID_TYPES =
            DeferredRegister.create(NeoForgeRegistries.Keys.FLUID_TYPES, MysticTools.MOD_ID);
    public static final DeferredRegister<Fluid> FLUIDS =
            DeferredRegister.create(Registries.FLUID, MysticTools.MOD_ID);

    public record FluidBundle(
            String name,
            int tintColor,
            DeferredHolder<FluidType, FluidType> type,
            DeferredHolder<Fluid, FlowingFluid> source,
            DeferredHolder<Fluid, FlowingFluid> flowing,
            DeferredBlock<LiquidBlock> block,
            DeferredItem<Item> bucket
    ) {}

    public static final FluidBundle LIQUID_REDSTONE = registerFluid("liquid_redstone", 0xFFDC2626, 7, 1500,
            CustomLiquidBlocks.LiquidRedstoneBlock::new, true);
    public static final FluidBundle LIQUID_GLOWSTONE = registerFluid("liquid_glowstone", 0xFFFACC15, 15, -500,
            CustomLiquidBlocks.LiquidGlowstoneBlock::new, false);
    public static final FluidBundle LIQUID_ENDER = registerFluid("liquid_ender", 0xFF0D9488, 5, 2000,
            CustomLiquidBlocks.LiquidEnderBlock::new, false);
    public static final FluidBundle LIQUID_MYSTIC = registerFluid("liquid_mystic", 0xFFD946EF, 12, 1200,
            CustomLiquidBlocks.LiquidMysticBlock::new, false);
    public static final FluidBundle LIQUID_EXPERIENCE = registerFluid("liquid_experience", 0xFF84CC16, 10, 900,
            CustomLiquidBlocks.LiquidExperienceBlock::new, false);
    public static final FluidBundle DRAGONS_BLOOD = registerFluid("dragons_blood", 0xFF7E22CE, 12, 1800,
            CustomLiquidBlocks.DragonsBloodBlock::new, false);

    private static FluidBundle registerFluid(
            String name,
            int tintColor,
            int lightLevel,
            int density,
            java.util.function.Function<Supplier<? extends FlowingFluid>, LiquidBlock> blockFactory,
            boolean protectRedstone
    ) {
        DeferredHolder<FluidType, FluidType> fluidType = FLUID_TYPES.register(name, () -> new FluidType(
                FluidType.Properties.create()
                        .lightLevel(lightLevel)
                        .density(density)
                        .viscosity(Math.abs(density))
                        .sound(SoundActions.BUCKET_FILL, SoundEvents.BUCKET_FILL)
                        .sound(SoundActions.BUCKET_EMPTY, SoundEvents.BUCKET_EMPTY)
        ));

        final BaseFlowingFluid.Properties[] propsHolder = new BaseFlowingFluid.Properties[1];

        DeferredHolder<Fluid, FlowingFluid> source = FLUIDS.register(name, () ->
                protectRedstone
                        ? new RedstoneSafeSourceFluid(propsHolder[0])
                        : new BaseFlowingFluid.Source(propsHolder[0]));

        DeferredHolder<Fluid, FlowingFluid> flowing = FLUIDS.register(name + "_flowing", () ->
                protectRedstone
                        ? new RedstoneSafeFlowingFluid(propsHolder[0])
                        : new BaseFlowingFluid.Flowing(propsHolder[0]));

        DeferredBlock<LiquidBlock> block = BlocksRegister.BLOCKS.register(name + "_block",
                () -> blockFactory.apply(source));

        DeferredItem<Item> bucket = ItemsRegister.ITEMS.register(name + "_bucket",
                () -> new BucketItem(source.get(), new Item.Properties().craftRemainder(Items.BUCKET).stacksTo(1)));

        propsHolder[0] = new BaseFlowingFluid.Properties(fluidType, source, flowing)
                .block(block)
                .bucket(bucket)
                .slopeFindDistance(4)
                .levelDecreasePerBlock(1);

        return new FluidBundle(name, tintColor, fluidType, source, flowing, block, bucket);
    }

    /** Prevents Liquid Redstone from breaking vanilla & modded Redstone components when spreading */
    private static class RedstoneSafeSourceFluid extends BaseFlowingFluid.Source {
        public RedstoneSafeSourceFluid(Properties properties) { super(properties); }

        @Override
        protected boolean canSpreadTo(BlockGetter level, BlockPos fromPos, BlockState fromBlockState, Direction direction, BlockPos toPos, BlockState toBlockState, FluidState toFluidState, Fluid fluid) {
            if (CustomLiquidBlocks.LiquidRedstoneBlock.isProtectedRedstone(toBlockState)) return false;
            return super.canSpreadTo(level, fromPos, fromBlockState, direction, toPos, toBlockState, toFluidState, fluid);
        }

        @Override
        protected void spreadTo(net.minecraft.world.level.LevelAccessor level, BlockPos pos, BlockState state, Direction dir, FluidState fluidState) {
            if (CustomLiquidBlocks.LiquidRedstoneBlock.isProtectedRedstone(state)) return;
            super.spreadTo(level, pos, state, dir, fluidState);
        }
    }

    private static class RedstoneSafeFlowingFluid extends BaseFlowingFluid.Flowing {
        public RedstoneSafeFlowingFluid(Properties properties) { super(properties); }

        @Override
        protected boolean canSpreadTo(BlockGetter level, BlockPos fromPos, BlockState fromBlockState, Direction direction, BlockPos toPos, BlockState toBlockState, FluidState toFluidState, Fluid fluid) {
            if (CustomLiquidBlocks.LiquidRedstoneBlock.isProtectedRedstone(toBlockState)) return false;
            return super.canSpreadTo(level, fromPos, fromBlockState, direction, toPos, toBlockState, toFluidState, fluid);
        }

        @Override
        protected void spreadTo(net.minecraft.world.level.LevelAccessor level, BlockPos pos, BlockState state, Direction dir, FluidState fluidState) {
            if (CustomLiquidBlocks.LiquidRedstoneBlock.isProtectedRedstone(state)) return;
            super.spreadTo(level, pos, state, dir, fluidState);
        }
    }



    public static void registerClientExtensions(RegisterClientExtensionsEvent event) {
        for (FluidBundle bundle : new FluidBundle[]{
                LIQUID_REDSTONE, LIQUID_GLOWSTONE, LIQUID_ENDER, LIQUID_MYSTIC, LIQUID_EXPERIENCE, DRAGONS_BLOOD
        }) {
            event.registerFluidType(new IClientFluidTypeExtensions() {
                @Override
                public ResourceLocation getStillTexture() {
                    return ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "block/fluid_still");
                }

                @Override
                public ResourceLocation getFlowingTexture() {
                    return ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "block/fluid_flow");
                }

                @Override
                public int getTintColor() {
                    return bundle.tintColor();
                }
            }, bundle.type().get());
        }
    }

    public static void register(IEventBus eventBus) {
        FLUID_TYPES.register(eventBus);
        FLUIDS.register(eventBus);
    }
}

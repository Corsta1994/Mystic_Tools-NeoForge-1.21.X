package net.corstagamingmods.mystictools;

import net.corstagamingmods.mystictools.block.BlocksRegister;
import net.corstagamingmods.mystictools.block.entity.CustomBlockEntities;
import net.corstagamingmods.mystictools.block.entity.crystal.EnergyCrystalBlockEntity;
import net.corstagamingmods.mystictools.block.entity.machine.AbstractMachineBlockEntity;
import net.corstagamingmods.mystictools.block.entity.machine.CatalystReplicatorBlockEntity;
import net.corstagamingmods.mystictools.block.entity.machine.FluidTankBlockEntity;
import net.corstagamingmods.mystictools.block.entity.machine.MysticAltarBlockEntity;
import net.corstagamingmods.mystictools.block.entity.pipe.PipeBlockEntity;
import net.corstagamingmods.mystictools.block.entity.renderer.MysticAltarBlockEntityRenderer;
import net.corstagamingmods.mystictools.block.entity.renderer.PedestalBlockEntityRenderer;
import net.corstagamingmods.mystictools.client.renderer.CreativeDrawerRenderer;
import net.corstagamingmods.mystictools.client.renderer.DiscRackRenderer;
import net.corstagamingmods.mystictools.client.renderer.MusicSynthesizerRenderer;
import net.corstagamingmods.mystictools.config.MachinesConfig;
import net.corstagamingmods.mystictools.item.armor.ModArmorMaterials;
import net.corstagamingmods.mystictools.screen.custom.MagnetRingScreen;
import net.corstagamingmods.mystictools.client.model.WardingCloakModel;
import net.corstagamingmods.mystictools.compat.curios.CuriosCapHandler;
import net.corstagamingmods.mystictools.compat.curios.CuriosClientCompat;
import net.corstagamingmods.mystictools.compat.curios.CuriosCompat;
import net.corstagamingmods.mystictools.compat.curios.CuriosSetBonusHandler;
import net.corstagamingmods.mystictools.component.ModDataComponents;
import net.corstagamingmods.mystictools.effect.ModEffects;
import net.corstagamingmods.mystictools.fluid.ModFluids;
import net.corstagamingmods.mystictools.item.custom.BatteryItem;
import net.corstagamingmods.mystictools.item.custom.MysticTomeItem;
import net.corstagamingmods.mystictools.item.custom.MysticWrenchItem;
import net.corstagamingmods.mystictools.item.custom.WarpLinkerItem;
import net.corstagamingmods.mystictools.loot.CustomLootModifier;
import net.corstagamingmods.mystictools.network.payloads.CycleWrenchModePayload;
import net.corstagamingmods.mystictools.recipe.CustomRecipes;
import net.corstagamingmods.mystictools.recipe.ModRecipes;
import net.corstagamingmods.mystictools.recipe.MysticRecipes;
import net.corstagamingmods.mystictools.screen.custom.AlloySmelterScreen;
import net.corstagamingmods.mystictools.screen.CustomMenuTypes;
import net.corstagamingmods.mystictools.screen.custom.SolarPanelScreen;
import net.corstagamingmods.mystictools.screen.custom.*;
import net.corstagamingmods.mystictools.util.CustomCreativeModeTabs;
import net.corstagamingmods.mystictools.item.ItemsRegister;
import net.corstagamingmods.mystictools.sound.ThePartyNextDoorSounds;
import net.corstagamingmods.mystictools.util.CustomItemProperties;
import net.corstagamingmods.mystictools.config.ModClientConfig;
import net.corstagamingmods.mystictools.worldgen.ModConfiguredFeatures;
import net.corstagamingmods.mystictools.worldgen.ModWorldGen;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.client.event.EntityRenderersEvent;
import net.neoforged.neoforge.client.event.RegisterMenuScreensEvent;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BuildCreativeModeTabContentsEvent;
import net.neoforged.neoforge.event.server.ServerStartingEvent;

import java.util.List;


@Mod(MysticTools.MOD_ID)
public class MysticTools {
    public static final String MOD_ID = "mystictools";
    public static final Logger LOGGER = LogUtils.getLogger();
    public static MysticTools instance;

    // The constructor for the mod class is the first code that is run when your mod is loaded.
    // FML will recognize some parameter types like IEventBus or ModContainer and pass them in automatically.
    public MysticTools(IEventBus modEventBus, ModContainer modContainer) {
        // Register the commonSetup method for modloading
        modEventBus.addListener(this::commonSetup);
        modEventBus.addListener(this::registerCapabilities);
        if (net.neoforged.fml.loading.FMLEnvironment.dist.isClient()) {
            modEventBus.addListener(this::registerSnugArmorExtensions);
            modEventBus.addListener(this::registerCelestialItemExtensions);
            modEventBus.addListener(this::registerCelestialAdditionalModels);

        }

        // Register ourselves for server and other game events we are interested in.
        // Note that this is necessary if and only if we want *this* class (ExampleMod) to respond directly to events.
        // Do not add this line if there are no @SubscribeEvent-annotated functions in this class, like onServerStarting() below.
        NeoForge.EVENT_BUS.register(this);
        // Inside MysticTools.java constructor:
        if (CuriosCompat.isLoaded()) {
            modEventBus.addListener(CuriosCapHandler::registerCapabilities);
            NeoForge.EVENT_BUS.addListener(CuriosSetBonusHandler::onPlayerTick);
        }


        //CustomCreativeModeTabs.register(modEventBus);
        ItemsRegister.register(modEventBus);
        ModArmorMaterials.register(modEventBus);
        BlocksRegister.register(modEventBus);
        ThePartyNextDoorSounds.register(modEventBus);
        // Register the item to a creative tab
        modEventBus.addListener(this::addCreative);
        CustomCreativeModeTabs.register(modEventBus);
        CustomLootModifier.register(modEventBus);
        CustomBlockEntities.register(modEventBus);
        ModDataComponents.register(modEventBus);
        CustomMenuTypes.register(modEventBus);
        MysticRecipes.register(modEventBus);
        CustomRecipes.register(modEventBus);
        ModConfiguredFeatures.BLOODWOOD_KEY.registryKey();
        ModConfiguredFeatures.BOW_ELDER_KEY.registryKey();
        ModConfiguredFeatures.PURPLE_HEART_KEY.registryKey();
        ModConfiguredFeatures.ENCHANTED_MYSTIC_KEY.registryKey();
        ModRecipes.register(modEventBus);
        ModEffects.register(modEventBus);
        ModFluids.register(modEventBus);
        ModWorldGen.register(modEventBus);
        modEventBus.addListener(ModFluids::registerClientExtensions);



        // Register our mod's ModConfigSpec so that FML can create and load the config file for us
        modContainer.registerConfig(net.neoforged.fml.config.ModConfig.Type.CLIENT, ModClientConfig.CLIENT_SPEC, "mystictools/client.toml");
        modContainer.registerConfig(net.neoforged.fml.config.ModConfig.Type.COMMON, net.corstagamingmods.mystictools.config.MachinesConfig.SPEC, "mystictools/machines.toml");
        modContainer.registerConfig(net.neoforged.fml.config.ModConfig.Type.COMMON, net.corstagamingmods.mystictools.config.ArmorConfig.SPEC, "mystictools/armor_and_shields.toml");
        modContainer.registerConfig(net.neoforged.fml.config.ModConfig.Type.COMMON, net.corstagamingmods.mystictools.config.ToolsConfig.SPEC, "mystictools/tools_and_weapons.toml");
        modContainer.registerConfig(net.neoforged.fml.config.ModConfig.Type.COMMON, net.corstagamingmods.mystictools.config.CuriosAndUtilityConfig.SPEC, "mystictools/curios_and_utility.toml");
        modContainer.registerConfig(net.neoforged.fml.config.ModConfig.Type.COMMON, net.corstagamingmods.mystictools.config.WorldAndCommandsConfig.SPEC, "mystictools/world_and_commands.toml");
        modContainer.registerConfig(net.neoforged.fml.config.ModConfig.Type.COMMON, net.corstagamingmods.mystictools.config.CreativeBlocksConfig.SPEC, "mystictools/creative_blocks.toml");

        net.corstagamingmods.mystictools.entity.CustomEntities.register(modEventBus);
        modEventBus.addListener(this::registerEntityAttributes);
        modEventBus.addListener(this::registerExtraPayloads);
    }
    private static final String[] CELESTIAL_ITEM_NAMES = {
            "celestial_sword", "celestial_pickaxe", "celestial_axe",
            "celestial_shovel", "celestial_hoe", "celestial_paxel",
            "celestial_mace", "celestial_trident",
            "celestial_plasma_igniter", "celestial_shears", "celestial_fishing_rod",
            "celestial_bow", "celestial_bow_pulling_0", "celestial_bow_pulling_1", "celestial_bow_pulling_2",
            "celestial_crossbow", "celestial_crossbow_pulling_0", "celestial_crossbow_pulling_1", "celestial_crossbow_pulling_2",
            "celestial_crossbow_arrow", "celestial_crossbow_firework",
            "builders_wand", "exchange_wand",
            "mystic_wrench", "mystic_wrench_rotate", "mystic_wrench_configure", "mystic_wrench_bind"
    };


    private void registerCelestialItemExtensions(net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent event) {
        event.registerItem(
                net.corstagamingmods.mystictools.client.renderer.CelestialItemRenderer.EXTENSION,
                (Item) ItemsRegister.CELESTIAL_SWORD.get(),
                (Item) ItemsRegister.CELESTIAL_PICKAXE.get(),
                (Item) ItemsRegister.CELESTIAL_AXE.get(),
                (Item) ItemsRegister.CELESTIAL_SHOVEL.get(),
                (Item) ItemsRegister.CELESTIAL_HOE.get(),
                (Item) ItemsRegister.CELESTIAL_PAXEL.get(),
                (Item) ItemsRegister.CELESTIAL_MACE.get(),
                (Item) ItemsRegister.CELESTIAL_TRIDENT.get(),
                (Item) ItemsRegister.CELESTIAL_CROSSBOW.get(),
                ItemsRegister.CELESTIAL_BOW.get(),
                (Item) ItemsRegister.CELESTIAL_PLASMA_IGNITER.get(),
                (Item) ItemsRegister.CELESTIAL_SHEARS.get(),
                (Item) ItemsRegister.CELESTIAL_FISHING_ROD.get(),
                (Item) ItemsRegister.BUILDERS_WAND.get(),
                (Item) ItemsRegister.EXCHANGE_WAND.get(),
                ItemsRegister.MYSTIC_WRENCH.get()
        );
    }

    private void registerCelestialAdditionalModels(net.neoforged.neoforge.client.event.ModelEvent.RegisterAdditional event) {
        for (String name : CELESTIAL_ITEM_NAMES) {
            event.register(net.minecraft.client.resources.model.ModelResourceLocation.standalone(
                    ResourceLocation.fromNamespaceAndPath(MOD_ID, "item/" + name + "_core")));
            event.register(net.minecraft.client.resources.model.ModelResourceLocation.standalone(
                    ResourceLocation.fromNamespaceAndPath(MOD_ID, "item/" + name + "_frame")));
        }
    }

    private void registerExtraPayloads(net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent event) {
        var registrar = event.registrar("1");
        registrar.playToClient(
                net.corstagamingmods.mystictools.network.payloads.ShieldSyncPayload.TYPE,
                net.corstagamingmods.mystictools.network.payloads.ShieldSyncPayload.STREAM_CODEC,
                net.corstagamingmods.mystictools.network.payloads.ShieldSyncPayload::handleClient
        );
    }

    private void registerEntityAttributes(net.neoforged.neoforge.event.entity.EntityAttributeCreationEvent event) {
        event.put(
                net.corstagamingmods.mystictools.entity.CustomEntities.KIT_FOX.get(),
                net.corstagamingmods.mystictools.entity.custom.KitFoxEntity.createAttributes().build()
        );
    }

    private void commonSetup(FMLCommonSetupEvent event) {
    }

    private void addCreative(BuildCreativeModeTabContentsEvent event) {
        if(event.getTabKey() == CreativeModeTabs.INGREDIENTS) {

        }
        if(event.getTabKey() == CreativeModeTabs.BUILDING_BLOCKS) {

        }
        if(event.getTabKey() == CreativeModeTabs.NATURAL_BLOCKS){

        }
        if(event.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES){

        }
        if
        (event.getTabKey() == CreativeModeTabs.COMBAT){

        }
        if
        (event.getTabKey() == CreativeModeTabs.FOOD_AND_DRINKS){

        }
    }


    // Add inside MysticTools.java (Game Bus event):
    @SubscribeEvent
    public void onMachinePlaced(net.neoforged.neoforge.event.level.BlockEvent.EntityPlaceEvent event) {
        if (event.getLevel().isClientSide()) return;
        if (event.getEntity() instanceof net.minecraft.world.entity.LivingEntity living) {
            ItemStack held = living.getMainHandItem();
            if (held.isEmpty()) held = living.getOffhandItem();

            if (event.getLevel().getBlockEntity(event.getPos()) instanceof AbstractMachineBlockEntity machine) {
                machine.loadFromItem(held, event.getLevel().registryAccess());
            }
            else if (event.getLevel().getBlockEntity(event.getPos()) instanceof PipeBlockEntity pipe) { pipe.loadFromItem(held, event.getLevel().registryAccess());
            }
        }
    }
    // Add inside MysticTools.java (Game Bus event):
    private static final net.minecraft.tags.TagKey<net.minecraft.world.item.Item> COMMON_WRENCH_TAG =
            net.minecraft.tags.ItemTags.create(net.minecraft.resources.ResourceLocation.fromNamespaceAndPath("c", "tools/wrench"));

    @SubscribeEvent
    public void onUniversalWrenchUse(net.neoforged.neoforge.event.entity.player.PlayerInteractEvent.RightClickBlock event) {
        ItemStack held = event.getItemStack();
        // Skip MysticWrenchItem since its own useOn() already handles it
        if (held.getItem() instanceof net.corstagamingmods.mystictools.item.custom.MysticWrenchItem) return;

        if (held.is(COMMON_WRENCH_TAG) && event.getEntity().isShiftKeyDown()) {
            Level level = event.getLevel();
            BlockPos pos = event.getPos();
            if (level.getBlockEntity(pos) instanceof AbstractMachineBlockEntity machine) {
                if (!level.isClientSide()) {
                    net.corstagamingmods.mystictools.item.custom.MysticWrenchItem.dismantleMachine(
                            level, pos, level.getBlockState(pos), machine, event.getEntity()
                    );
                }
                event.setCanceled(true);
                event.setCancellationResult(net.minecraft.world.InteractionResult.sidedSuccess(level.isClientSide()));
            }
        }
    }


    public void registerCapabilities(RegisterCapabilitiesEvent event) {
        event.registerBlockEntity(
                Capabilities.ItemHandler.BLOCK,
                CustomBlockEntities.PEDESTAL_BE.get(),
                (pedestal, side) -> new net.neoforged.neoforge.items.IItemHandler() {
                    @Override
                    public int getSlots() {
                        return 1;
                    }

                    @Override
                    public ItemStack getStackInSlot(int slot) {
                        return pedestal.inventory.getStackInSlot(0);
                    }

                    @Override
                    public ItemStack insertItem(int slot, ItemStack stack, boolean simulate) {
                        if (stack.isEmpty() || !pedestal.inventory.getStackInSlot(0).isEmpty()) {
                            return stack;
                        }
                        if (!simulate) {
                            pedestal.inventory.setStackInSlot(0, stack.copyWithCount(1));
                            pedestal.setChanged();
                            if (pedestal.getLevel() != null) {
                                pedestal.getLevel().sendBlockUpdated(pedestal.getBlockPos(), pedestal.getBlockState(), pedestal.getBlockState(), 3);
                            }
                        }
                        return stack.copyWithCount(stack.getCount() - 1);
                    }

                    @Override
                    public ItemStack extractItem(int slot, int amount, boolean simulate) {
                        ItemStack existing = pedestal.inventory.getStackInSlot(0);
                        if (existing.isEmpty() || amount <= 0) {
                            return ItemStack.EMPTY;
                        }
                        ItemStack extracted = existing.copyWithCount(1);
                        if (!simulate) {
                            pedestal.inventory.setStackInSlot(0, ItemStack.EMPTY);
                            pedestal.setChanged();
                            if (pedestal.getLevel() != null) {
                                pedestal.getLevel().sendBlockUpdated(pedestal.getBlockPos(), pedestal.getBlockState(), pedestal.getBlockState(), 3);
                            }
                        }
                        return extracted;
                    }

                    @Override
                    public int getSlotLimit(int slot) {
                        return 1;
                    }

                    @Override
                    public boolean isItemValid(int slot, ItemStack stack) {
                        return true;
                    }
                }
        );
        // Safely registers Energy & Sided Item capabilities ONLY for AbstractMachineBlockEntity subclasses!
        for (var entry : CustomBlockEntities.BLOCK_ENTITIES.getEntries()) {
            String path = entry.getId().getPath();
            if (path.contains("pipe") || path.contains("crystal") || path.contains("tank") || path.contains("inhibitor")) {
                continue;
            }
            @SuppressWarnings("unchecked")
            BlockEntityType rawType =
                    (BlockEntityType) entry.get();
            event.registerBlockEntity(
                    Capabilities.EnergyStorage.BLOCK,
                    rawType,
                    (be, side) -> (be instanceof AbstractMachineBlockEntity m) ? m.getSidedEnergy(side) : null
            );
            event.registerBlockEntity(
                    Capabilities.ItemHandler.BLOCK,
                    rawType,
                    (be, side) -> (be instanceof AbstractMachineBlockEntity m) ? m.getSidedItems(side) : null
            );
        }


        // Arcane Harvester Capabilities (Energy + Sided Items)
        event.registerBlockEntity(
                Capabilities.EnergyStorage.BLOCK,
                CustomBlockEntities.ARCANE_HARVESTER_BE.get(),
                (be, side) -> be.getSidedEnergy(side)
        );
        event.registerBlockEntity(
                Capabilities.ItemHandler.BLOCK,
                CustomBlockEntities.ARCANE_HARVESTER_BE.get(),
                (be, side) -> be.getSidedItems(side)
        );

        // Arcane Planter Capabilities (Energy + Sided Items + Water Fluid Tank)
        event.registerBlockEntity(
                Capabilities.EnergyStorage.BLOCK,
                CustomBlockEntities.ARCANE_PLANTER_BE.get(),
                (be, side) -> be.getSidedEnergy(side)
        );
        event.registerBlockEntity(
                Capabilities.ItemHandler.BLOCK,
                CustomBlockEntities.ARCANE_PLANTER_BE.get(),
                (be, side) -> be.getSidedItems(side)
        );
        event.registerBlockEntity(
                Capabilities.FluidHandler.BLOCK,
                CustomBlockEntities.ARCANE_PLANTER_BE.get(),
                (be, side) -> be.waterTank
        );

        event.registerBlockEntity(
                Capabilities.EnergyStorage.BLOCK,
                CustomBlockEntities.RED_COAL_GENERATOR_BE.get(),
                AbstractMachineBlockEntity::getSidedEnergy
        );
        event.registerBlockEntity(
                Capabilities.ItemHandler.BLOCK,
                CustomBlockEntities.RED_COAL_GENERATOR_BE.get(),
                AbstractMachineBlockEntity::getSidedItems
        );
        event.registerBlockEntity(
                Capabilities.EnergyStorage.BLOCK,
                CustomBlockEntities.POWERED_MYSTIC_CRUSHER_BE.get(),
                AbstractMachineBlockEntity::getSidedEnergy
        );
        event.registerBlockEntity(
                Capabilities.ItemHandler.BLOCK,
                CustomBlockEntities.POWERED_MYSTIC_CRUSHER_BE.get(),
                AbstractMachineBlockEntity::getSidedItems
        );
        event.registerBlockEntity(
                Capabilities.ItemHandler.BLOCK,
                CustomBlockEntities.PLAYER_CHARGING_CRYSTAL_BE.get(),
                AbstractMachineBlockEntity::getSidedItems
        );
        event.registerBlockEntity(
                Capabilities.ItemHandler.BLOCK,
                CustomBlockEntities.PIPE_BE.get(),
                PipeBlockEntity::getSidedItemHandler
        );
        event.registerBlockEntity(
                Capabilities.FluidHandler.BLOCK,
                CustomBlockEntities.PIPE_BE.get(),
                PipeBlockEntity::getSidedFluidHandler
        );
        event.registerBlockEntity(
                Capabilities.EnergyStorage.BLOCK,
                CustomBlockEntities.PIPE_BE.get(),
                PipeBlockEntity::getSidedEnergyStorage
        );
        event.registerBlockEntity(
                Capabilities.EnergyStorage.BLOCK,
                CustomBlockEntities.ENERGY_CRYSTAL_BE.get(),
                EnergyCrystalBlockEntity::getSidedEnergy
        );
        // Electric Smelter Capabilities (Energy + Sided Items)
        event.registerBlockEntity(
                Capabilities.EnergyStorage.BLOCK,
                CustomBlockEntities.ELECTRIC_SMELTER_BE.get(),
                (be, side) -> be.getSidedEnergy(side)
        );
        event.registerBlockEntity(
                Capabilities.ItemHandler.BLOCK,
                CustomBlockEntities.ELECTRIC_SMELTER_BE.get(),
                (be, side) -> be.getSidedItems(side)
        );

        // Alloy Smelter Capabilities (Energy + Sided Items)
        event.registerBlockEntity(
                Capabilities.EnergyStorage.BLOCK,
                CustomBlockEntities.ALLOY_SMELTER_BE.get(),
                (be, side) -> be.getSidedEnergy(side)
        );
        event.registerBlockEntity(
                Capabilities.ItemHandler.BLOCK,
                CustomBlockEntities.ALLOY_SMELTER_BE.get(),
                (be, side) -> be.getSidedItems(side)
        );
        event.registerBlockEntity(
                Capabilities.FluidHandler.BLOCK,
                CustomBlockEntities.FLUID_MELTER_BE.get(),
                (be, side) -> be.outputTank
        );
        event.registerBlockEntity(
                Capabilities.FluidHandler.BLOCK,
                CustomBlockEntities.FLUID_BOTTLER_BE.get(),
                (be, side) -> be.tank
        );
        event.registerItem(Capabilities.EnergyStorage.ITEM, (stack, ctx) -> WarpLinkerItem.getItemEnergy(stack),
                ItemsRegister.BASIC_WARP_LINKER.get(), ItemsRegister.MYSTIC_WARP_LINKER.get(), ItemsRegister.MYTHIC_WARP_LINKER.get());

        event.registerItem(Capabilities.EnergyStorage.ITEM, (stack, ctx) -> MysticTomeItem.getItemEnergy(stack),
                ItemsRegister.MYSTIC_TOME.get(), ItemsRegister.MYTHIC_TOME.get(), ItemsRegister.CELESTIAL_TOME.get());

        event.registerBlockEntity(
                Capabilities.EnergyStorage.BLOCK,
                CustomBlockEntities.PLAYER_CHARGING_CRYSTAL_BE.get(),
                (be, side) -> be.getSidedEnergy(side)
        );
        event.registerItem(
                Capabilities.EnergyStorage.ITEM,
                (stack, ctx) -> ((net.corstagamingmods.mystictools.item.armor.MysticArmorItem) stack.getItem()).createEnergyCapability(stack),
                ItemsRegister.RED_STEEL_HELMET.get(), ItemsRegister.RED_STEEL_CHESTPLATE.get(),
                ItemsRegister.RED_STEEL_LEGGINGS.get(), ItemsRegister.RED_STEEL_BOOTS.get(),
                ItemsRegister.MYSTIC_STEEL_HELMET.get(), ItemsRegister.MYSTIC_STEEL_CHESTPLATE.get(),
                ItemsRegister.MYSTIC_STEEL_LEGGINGS.get(), ItemsRegister.MYSTIC_STEEL_BOOTS.get(),
                ItemsRegister.MYTHIC_MYSTIC_HELMET.get(), ItemsRegister.MYTHIC_MYSTIC_CHESTPLATE.get(),
                ItemsRegister.MYTHIC_MYSTIC_LEGGINGS.get(), ItemsRegister.MYTHIC_MYSTIC_BOOTS.get(),
                ItemsRegister.CELESTIAL_HELMET.get(), ItemsRegister.CELESTIAL_CHESTPLATE.get(),
                ItemsRegister.CELESTIAL_LEGGINGS.get(), ItemsRegister.CELESTIAL_BOOTS.get()
        );
        for (var collection : List.of(
                ItemsRegister.TOOLS.getEntries(),
                ItemsRegister.BOWS.getEntries(),
                ItemsRegister.CROSSBOWS.getEntries()
        )) {
            for (var holder : collection) {
                if (holder.get() instanceof net.corstagamingmods.mystictools.item.tool.MysticToolHelper.IMysticPoweredTool) {
                    event.registerItem(
                            Capabilities.EnergyStorage.ITEM,
                            (stack, ctx) -> net.corstagamingmods.mystictools.item.tool.MysticToolHelper.createEnergyCapability(stack),
                            holder.get()
                    );
                }
            }
        }


        event.registerBlockEntity(Capabilities.EnergyStorage.BLOCK, CustomBlockEntities.CATALYST_REPLICATOR_BE.get(), AbstractMachineBlockEntity::getSidedEnergy);
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, CustomBlockEntities.CATALYST_REPLICATOR_BE.get(), AbstractMachineBlockEntity::getSidedItems);
        event.registerBlockEntity(Capabilities.FluidHandler.BLOCK, CustomBlockEntities.CATALYST_REPLICATOR_BE.get(), CatalystReplicatorBlockEntity::getSidedFluid);
        event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, CustomBlockEntities.MYSTIC_ALTAR_BE.get(), MysticAltarBlockEntity::getItemHandler);
        event.registerBlockEntity(Capabilities.EnergyStorage.BLOCK, CustomBlockEntities.MYSTIC_ALTAR_BE.get(), MysticAltarBlockEntity::getEnergyStorage);


        for (var tankBe : List.of(CustomBlockEntities.FLUID_TANK_BE.get(), CustomBlockEntities.CREATIVE_FLUID_TANK_BE.get())) {
            event.registerBlockEntity(Capabilities.FluidHandler.BLOCK, tankBe, FluidTankBlockEntity::getSidedFluid);
            event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, tankBe, AbstractMachineBlockEntity::getSidedItems);
        }

        for (var cellBe : List.of(
                CustomBlockEntities.ENERGY_STORAGE_BE.get(),
                CustomBlockEntities.RED_STEEL_ENERGY_CELL_BE.get(),
                CustomBlockEntities.MYSTIC_ENERGY_CELL_BE.get(),
                CustomBlockEntities.MYTHIC_ENERGY_CELL_BE.get(),
                CustomBlockEntities.CREATIVE_ENERGY_CELL_BE.get()
        )) {
            event.registerBlockEntity(Capabilities.EnergyStorage.BLOCK, cellBe, AbstractMachineBlockEntity::getSidedEnergy);
            event.registerBlockEntity(Capabilities.ItemHandler.BLOCK, cellBe, AbstractMachineBlockEntity::getSidedItems);
        }

        for (var battery : List.of(
                ItemsRegister.RED_STEEL_BATTERY.get(),
                ItemsRegister.MYSTIC_BATTERY.get(),
                ItemsRegister.MYTHIC_BATTERY.get(),
                ItemsRegister.CREATIVE_BATTERY.get()
        )) {
            event.registerItem(Capabilities.EnergyStorage.ITEM, (stack, ctx) -> ((BatteryItem) stack.getItem()).createEnergyCapability(stack), battery);
        }
    }
    @SubscribeEvent
    public void onMouseScroll(net.neoforged.neoforge.client.event.InputEvent.MouseScrollingEvent event) {
        var mc = net.minecraft.client.Minecraft.getInstance();
        if (mc.player == null || mc.screen != null || !mc.player.isShiftKeyDown()) return;
        if (!ModClientConfig.WRENCH_SCROLL_WHEEL_SWITCH.get()) return;

        ItemStack main = mc.player.getMainHandItem();
        ItemStack off = mc.player.getOffhandItem();
        if (main.getItem() instanceof MysticWrenchItem || off.getItem() instanceof MysticWrenchItem) {
            boolean reverse = event.getScrollDeltaY() < 0;
            net.neoforged.neoforge.network.PacketDistributor.sendToServer(
                    new CycleWrenchModePayload(reverse)
            );
            event.setCanceled(true);
        }
    }

    @EventBusSubscriber(modid = MOD_ID, value = Dist.CLIENT)
    public static class ClientModEvents {
        @SubscribeEvent
        public static void onClientSetup(FMLClientSetupEvent event) {
            event.enqueueWork(() -> {
                if (CuriosCompat.isLoaded()) {
                    CuriosClientCompat.registerRenderers();
                }
                CustomItemProperties.addCustomItemProperties();
//                net.minecraft.client.renderer.item.ItemProperties.register(
//                        ItemsRegister.MYSTIC_WRENCH.get(),
//                        ResourceLocation.fromNamespaceAndPath(MOD_ID, "wrench_mode"),
//                        (stack, level, entity, seed) -> MysticWrenchItem.getMode(stack).modelPredicateValue
//                );

                if (net.neoforged.fml.ModList.get().isLoaded("curios")) {
                    net.corstagamingmods.mystictools.compat.curios.PlushieCuriosCompat.registerRenderers();

                }
                ItemProperties.register(ItemsRegister.MYSTIC_WRENCH.get(), ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "wrench_mode"), (stack, level, entity, seed) -> MysticWrenchItem.getMode(stack).ordinal() * 0.25F);
            });
        }

        // Add inside MysticTools.java (Client/Game Bus event):
        @SubscribeEvent
        public static void onMachineItemTooltip(net.neoforged.neoforge.event.entity.player.ItemTooltipEvent event) {
            ItemStack stack = event.getItemStack();
            if (!(stack.getItem() instanceof net.minecraft.world.item.BlockItem blockItem)) return;

            var block = blockItem.getBlock();
            var customData = stack.get(net.minecraft.core.component.DataComponents.CUSTOM_DATA);
            net.minecraft.nbt.CompoundTag tag = (customData != null) ? customData.copyTag() : new net.minecraft.nbt.CompoundTag();
            boolean shiftHeld = net.minecraft.client.gui.screens.Screen.hasShiftDown();

            // 1. Energy Storage Cells Only
            if (block instanceof net.corstagamingmods.mystictools.block.custom.EnergyStorageBlock cellBlock) {
                if (cellBlock == BlocksRegister.CREATIVE_ENERGY_CELL.get()) {
                    event.getToolTip().add(net.minecraft.network.chat.Component.literal("Stored Energy: INFINITE (Creative)")
                            .withStyle(net.minecraft.ChatFormatting.LIGHT_PURPLE, net.minecraft.ChatFormatting.BOLD));
                } else {
                    long fe = tag.getLong("Energy");
                    event.getToolTip().add(net.minecraft.network.chat.Component.literal(String.format("Stored Energy: %,d FE", fe))
                            .withStyle(net.minecraft.ChatFormatting.GREEN));
                }
                return;
            }

            // 2. Fluid Tanks Only (No Energy line!)
            if (block instanceof net.corstagamingmods.mystictools.block.custom.FluidTankBlock) {
                boolean isCreativeTank = (block == BlocksRegister.CREATIVE_FLUID_TANK.get());

                // Creative Tank: read fluid from its saved bucket item in Inventory
                if (isCreativeTank) {
                    net.neoforged.neoforge.fluids.FluidStack creativeFluid = net.neoforged.neoforge.fluids.FluidStack.EMPTY;
                    if (tag.contains("Inventory") && event.getContext().registries() != null) {
                        var invHandler = new net.neoforged.neoforge.items.ItemStackHandler(1);
                        invHandler.deserializeNBT(event.getContext().registries(), tag.getCompound("Inventory"));
                        ItemStack bucket = invHandler.getStackInSlot(0);
                        if (!bucket.isEmpty()) {
                            creativeFluid = net.neoforged.neoforge.fluids.FluidUtil.getFluidContained(bucket)
                                    .orElse(net.neoforged.neoforge.fluids.FluidStack.EMPTY);
                        }
                    }

                    if (creativeFluid.isEmpty()) {
                        event.getToolTip().add(net.minecraft.network.chat.Component.literal("Stored Fluid: None (Void Mode)")
                                .withStyle(net.minecraft.ChatFormatting.RED));
                    } else {
                        String fluidName = creativeFluid.getHoverName().getString();
                        event.getToolTip().add(net.minecraft.network.chat.Component.literal("Stored Fluid: " + fluidName)
                                .withStyle(net.minecraft.ChatFormatting.AQUA));
                        event.getToolTip().add(net.minecraft.network.chat.Component.literal("Stored Amount: INFINITE (Creative)")
                                .withStyle(net.minecraft.ChatFormatting.LIGHT_PURPLE));
                    }
                    return;
                }

                // Standard Mystic Fluid Tank: parse saved FluidStack + calculate upgraded capacity
                net.neoforged.neoforge.fluids.FluidStack storedFluid = net.neoforged.neoforge.fluids.FluidStack.EMPTY;
                if (event.getContext().registries() != null) {
                    if (tag.contains("Fluid")) {
                        storedFluid = net.neoforged.neoforge.fluids.FluidStack.parseOptional(event.getContext().registries(), tag.getCompound("Fluid"));
                    } else if (tag.contains("id")) {
                        storedFluid = net.neoforged.neoforge.fluids.FluidStack.parseOptional(event.getContext().registries(), tag);
                    }
                }

                // Calculate capacity including any Capacity Upgrades saved inside the tank
                int capUpgrades = 0;
                if (tag.contains("Inventory")) {
                    var itemsList = tag.getCompound("Inventory").getList("Items", 10);
                    for (int i = 0; i < itemsList.size(); i++) {
                        var itemTag = itemsList.getCompound(i);
                        if (itemTag.getInt("Slot") == 2) {
                            capUpgrades = itemTag.contains("count") ? itemTag.getInt("count") : itemTag.getByte("Count");
                        }
                    }
                }
                double mult = 1.0 + (capUpgrades * MachinesConfig.FLUID_TANK_CAPACITY_MULTIPLIER.get());
                int maxCapMb = Math.max(1000, (int) Math.round(MachinesConfig.FLUID_TANK_BASE_CAPACITY.get() * mult));
                int amountMb = storedFluid.getAmount();

                String fluidLabel = storedFluid.isEmpty() ? "None" : storedFluid.getHoverName().getString();
                event.getToolTip().add(net.minecraft.network.chat.Component.literal("Stored Fluid: " + fluidLabel)
                        .withStyle(storedFluid.isEmpty() ? net.minecraft.ChatFormatting.GRAY : net.minecraft.ChatFormatting.AQUA));

                if (shiftHeld) {
                    event.getToolTip().add(net.minecraft.network.chat.Component.literal(
                                    String.format("Stored Amount: %,d / %,d mB", amountMb, maxCapMb))
                            .withStyle(net.minecraft.ChatFormatting.WHITE));
                } else {
                    java.text.DecimalFormat bucketFmt = new java.text.DecimalFormat("0.##");
                    event.getToolTip().add(net.minecraft.network.chat.Component.literal(
                                    "Stored Amount: " + bucketFmt.format(amountMb / 1000.0) + "/" + bucketFmt.format(maxCapMb / 1000.0) + " Buckets")
                            .withStyle(net.minecraft.ChatFormatting.WHITE));
                    event.getToolTip().add(net.minecraft.network.chat.Component.literal("Hold [Shift] for exact mB")
                            .withStyle(net.minecraft.ChatFormatting.DARK_GRAY));
                }

            }
        }

        @SubscribeEvent
        public static void registerLayerDefinitions(EntityRenderersEvent.RegisterLayerDefinitions event) {
            if (CuriosCompat.isLoaded()) {
                event.registerLayerDefinition(WardingCloakModel.LAYER_LOCATION, WardingCloakModel::createBodyLayer);

            };
        }

        @SubscribeEvent
        public static void registerBER(EntityRenderersEvent.RegisterRenderers event) {
            event.registerBlockEntityRenderer(CustomBlockEntities.PEDESTAL_BE.get(), PedestalBlockEntityRenderer::new);
            event.registerBlockEntityRenderer(
                    CustomBlockEntities.FLUID_TANK_BE.get(),
                    net.corstagamingmods.mystictools.block.entity.renderer.FluidTankBlockEntityRenderer::new
            );
            event.registerBlockEntityRenderer(
                    CustomBlockEntities.CREATIVE_FLUID_TANK_BE.get(),
                    net.corstagamingmods.mystictools.block.entity.renderer.FluidTankBlockEntityRenderer::new
            );
            event.registerBlockEntityRenderer(CustomBlockEntities.MUSIC_SYNTHESIZER_BE.get(), MusicSynthesizerRenderer::new);
            event.registerBlockEntityRenderer(CustomBlockEntities.DISC_RACK_BE.get(), DiscRackRenderer::new);

            event.registerBlockEntityRenderer(CustomBlockEntities.MYSTIC_ALTAR_BE.get(), MysticAltarBlockEntityRenderer::new);
            event.registerBlockEntityRenderer(CustomBlockEntities.CREATIVE_DRAWER_BE.get(), CreativeDrawerRenderer::new);

        }
        @SubscribeEvent
        public static void registerScreens(RegisterMenuScreensEvent event) {
            event.register(CustomMenuTypes.PEDESTAL_MENU.get(), PedestalScreen::new);
            event.register(CustomMenuTypes.MYSTIC_ANVIL_MENU.get(), MysticAnvilScreen::new);
            event.register(CustomMenuTypes.RED_COAL_GENERATOR_MENU.get(), RedCoalGeneratorScreen::new);
            event.register(CustomMenuTypes.POWERED_MYSTIC_CRUSHER_MENU.get(), PoweredMysticCrusherScreen::new);
            event.register(CustomMenuTypes.ENERGY_STORAGE_MENU.get(), EnergyStorageScreen::new);
            event.register(CustomMenuTypes.BATTERY_MENU.get(), BatteryScreen::new);
            event.register(CustomMenuTypes.FLUID_TANK_MENU.get(), FluidTankScreen::new);
            event.register(CustomMenuTypes.PIPE_MENU.get(), PipeScreen::new);
            event.register(CustomMenuTypes.CATALYST_REPLICATOR_MENU.get(), CatalystReplicatorScreen::new);
            event.register(CustomMenuTypes.MAGNET_RING_MENU.get(), MagnetRingScreen::new);
            event.register(CustomMenuTypes.MAGNET_INHIBITOR_MENU.get(), MagnetInhibitorScreen::new);
            event.register(CustomMenuTypes.SOLAR_PANEL_MENU.get(), SolarPanelScreen::new);
            event.register(CustomMenuTypes.ELECTRIC_SMELTER_MENU.get(), ElectricSmelterScreen::new);
            event.register(CustomMenuTypes.ALLOY_SMELTER_MENU.get(), AlloySmelterScreen::new);
            event.register(CustomMenuTypes.ARCANE_HARVESTER_MENU.get(), ArcaneHarvesterScreen::new);
            event.register(CustomMenuTypes.ARCANE_PLANTER_MENU.get(), ArcanePlanterScreen::new);
            event.register(CustomMenuTypes.WIRELESS_REDSTONE_MENU.get(), WirelessRedstoneScreen::new);
            event.register(CustomMenuTypes.FLUID_MELTER_MENU.get(), FluidMelterScreen::new);
            event.register(CustomMenuTypes.FLUID_BOTTLER_MENU.get(), FluidBottlerScreen::new);
            event.register(CustomMenuTypes.MUSIC_SYNTHESIZER_MENU.get(), MusicSynthesizerScreen::new);
            event.register(CustomMenuTypes.AUTO_JUKEBOX_MENU.get(), AutoJukeboxScreen::new);
            event.register(CustomMenuTypes.DISC_RACK_MENU.get(), DiscRackScreen::new);
            event.register(CustomMenuTypes.PLAYER_CHARGING_CRYSTAL_MENU.get(), PlayerChargingCrystalScreen::new);
            event.register(CustomMenuTypes.TOME_MENU.get(), TomeScreen::new);
            event.register(CustomMenuTypes.CREATIVE_DRAWER_MENU.get(), CreativeDrawerScreen::new);
            event.register(CustomMenuTypes.ARMOR_CONFIG_MENU.get(), ArmorConfigScreen::new);
            event.register(CustomMenuTypes.TOOL_CONFIG_MENU.get(), ToolConfigScreen::new);
        }
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
    }
    private void registerSnugArmorExtensions(net.neoforged.neoforge.client.extensions.common.RegisterClientExtensionsEvent event) {
        var armorExt = new net.neoforged.neoforge.client.extensions.common.IClientItemExtensions() {
            @Override
            public net.minecraft.client.model.Model getGenericArmorModel(
                    net.minecraft.world.entity.LivingEntity livingEntity, ItemStack itemStack,
                    EquipmentSlot equipmentSlot, net.minecraft.client.model.HumanoidModel<?> original) {
                return net.corstagamingmods.mystictools.client.renderer.MysticArmorClientRenderer.getSnugArmorModel(equipmentSlot, original);
            }
        };
        event.registerItem(armorExt,
                ItemsRegister.RED_STEEL_HELMET.get(), ItemsRegister.RED_STEEL_CHESTPLATE.get(),
                ItemsRegister.RED_STEEL_LEGGINGS.get(), ItemsRegister.RED_STEEL_BOOTS.get(),
                ItemsRegister.MYSTIC_STEEL_HELMET.get(), ItemsRegister.MYSTIC_STEEL_CHESTPLATE.get(),
                ItemsRegister.MYSTIC_STEEL_LEGGINGS.get(), ItemsRegister.MYSTIC_STEEL_BOOTS.get(),
                ItemsRegister.MYTHIC_MYSTIC_HELMET.get(), ItemsRegister.MYTHIC_MYSTIC_CHESTPLATE.get(),
                ItemsRegister.MYTHIC_MYSTIC_LEGGINGS.get(), ItemsRegister.MYTHIC_MYSTIC_BOOTS.get(),
                ItemsRegister.CELESTIAL_HELMET.get(), ItemsRegister.CELESTIAL_CHESTPLATE.get(),
                ItemsRegister.CELESTIAL_LEGGINGS.get(), ItemsRegister.CELESTIAL_BOOTS.get()
        );
    }
}
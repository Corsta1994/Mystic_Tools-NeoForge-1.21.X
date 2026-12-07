package net.corstagamingmods.mystictools.network;

import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.network.payloads.*;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

@EventBusSubscriber(modid = MysticTools.MOD_ID)
public class ModNetworking {

    @SubscribeEvent
    public static void registerPayloads(RegisterPayloadHandlersEvent event) {
        final PayloadRegistrar registrar = event.registrar("1");
        registrar.playToServer(
                ToggleMachineSidePayload.TYPE,
                ToggleMachineSidePayload.STREAM_CODEC,
                ToggleMachineSidePayload::handleOnServer
        );
        registrar.playToServer(
                ToggleRedstoneModePayload.TYPE,
                ToggleRedstoneModePayload.STREAM_CODEC,
                ToggleRedstoneModePayload::handleOnServer
        );
        registrar.playToServer(
                ToggleAutoTransferPayload.TYPE,
                ToggleAutoTransferPayload.STREAM_CODEC,
                ToggleAutoTransferPayload::handleOnServer
        );
        registrar.playToServer(
                ToggleChargeModePayload.TYPE,
                ToggleChargeModePayload.STREAM_CODEC,
                ToggleChargeModePayload::handleOnServer
        );
        registrar.playToServer(
                ToggleBatteryPayload.TYPE,
                ToggleBatteryPayload.STREAM_CODEC,
                ToggleBatteryPayload::handleOnServer
        );
        registrar.playToServer(
                CycleWrenchModePayload.TYPE,
                CycleWrenchModePayload.STREAM_CODEC,
                CycleWrenchModePayload::handleOnServer
        );
        registrar.playToServer(
                PipeActionPayload.TYPE,
                PipeActionPayload.STREAM_CODEC,
                PipeActionPayload::handleOnServer
        );
        registrar.playToServer(
                CurioConfigPayload.TYPE,
                CurioConfigPayload.STREAM_CODEC,
                CurioConfigPayload::handleServer
        );
        registrar.playToServer(
                MagnetRingPayload.TYPE,
                MagnetRingPayload.STREAM_CODEC,
                MagnetRingPayload::handleServer
        );
        registrar.playToServer(
                MagnetInhibitorPayload.TYPE,
                MagnetInhibitorPayload.STREAM_CODEC,
                MagnetInhibitorPayload::handleServer
        );
        registrar.playToServer(
                WirelessRedstonePayload.TYPE,
                WirelessRedstonePayload.STREAM_CODEC,
                WirelessRedstonePayload::handleServer
        );
        registrar.playToServer(WrenchInspectRequestPayload.TYPE,
                WrenchInspectRequestPayload.STREAM_CODEC,
                WrenchInspectRequestPayload::handleServer
        );
        registrar.playToClient(WrenchInspectPayload.TYPE,
                WrenchInspectPayload.STREAM_CODEC,
                WrenchInspectPayload::handleClient
        );
        registrar.playToServer(WarpLinkerPayload.TYPE,
                WarpLinkerPayload.STREAM_CODEC,
                WarpLinkerPayload::handleServer
        );
        registrar.playToServer(MusicSynthesizerPayload.TYPE,
                MusicSynthesizerPayload.STREAM_CODEC,
                MusicSynthesizerPayload::handleServer
        );
        registrar.playToServer(AutoJukeboxControlPayload.TYPE,
                AutoJukeboxControlPayload.STREAM_CODEC,
                AutoJukeboxControlPayload::handleServer
        );
        registrar.playToClient(AutoJukeboxAudioPayload.TYPE,
                AutoJukeboxAudioPayload.STREAM_CODEC,
                AutoJukeboxAudioPayload::handleClient
        );
        registrar.playToServer(WirelessControllerPayload.TYPE,
                WirelessControllerPayload.STREAM_CODEC,
                WirelessControllerPayload::handleServer
        );
        registrar.playToServer(JukeboxRemotePayload.TYPE,
                JukeboxRemotePayload.STREAM_CODEC,
                JukeboxRemotePayload::handleServer
        );
        registrar.playToClient(JukeboxRemoteStatusPayload.TYPE,
                JukeboxRemoteStatusPayload.STREAM_CODEC,
                JukeboxRemoteStatusPayload::handleClient
        );
        registrar.playToServer(RemoteScrollPayload.TYPE,
                RemoteScrollPayload.STREAM_CODEC,
                RemoteScrollPayload::handleServer
        );
        registrar.playToServer(TomeActionPayload.TYPE,
                TomeActionPayload.STREAM_CODEC,
                TomeActionPayload::handleServer
        );
        registrar.playToServer(
                net.corstagamingmods.mystictools.network.payloads.KitCharmActionPayload.TYPE,
                net.corstagamingmods.mystictools.network.payloads.KitCharmActionPayload.STREAM_CODEC,
                net.corstagamingmods.mystictools.network.payloads.KitCharmActionPayload::handle
        );
        registrar.playToServer(
                net.corstagamingmods.mystictools.network.payloads.OpenItemConfigPayload.TYPE,
                net.corstagamingmods.mystictools.network.payloads.OpenItemConfigPayload.STREAM_CODEC,
                net.corstagamingmods.mystictools.network.payloads.OpenItemConfigPayload::handle
        );
        registrar.playToServer(
                net.corstagamingmods.mystictools.network.payloads.ArmorOptionPayload.TYPE,
                net.corstagamingmods.mystictools.network.payloads.ArmorOptionPayload.STREAM_CODEC,
                net.corstagamingmods.mystictools.network.payloads.ArmorOptionPayload::handleServer
        );
    }
}

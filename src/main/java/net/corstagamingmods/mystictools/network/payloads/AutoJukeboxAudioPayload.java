package net.corstagamingmods.mystictools.network.payloads;

import com.mojang.blaze3d.audio.Channel;
import io.netty.buffer.ByteBuf;
import net.corstagamingmods.mystictools.MysticTools;
import net.corstagamingmods.mystictools.config.MachinesConfig;
import net.minecraft.client.Minecraft;
import net.minecraft.client.resources.sounds.AbstractTickableSoundInstance;
import net.minecraft.client.resources.sounds.SoundInstance;
import net.minecraft.client.sounds.ChannelAccess;
import net.minecraft.client.sounds.SoundEngine;
import net.minecraft.client.sounds.SoundManager;
import net.minecraft.core.BlockPos;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.JukeboxPlayable;
import net.neoforged.neoforge.network.handling.IPayloadContext;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public record AutoJukeboxAudioPayload(
        BlockPos jukeboxPos,
        String discItemId,
        float volume,
        boolean stopOnly,
        List<BlockPos> emitterPositions,
        float elapsedSeconds
) implements CustomPacketPayload {

    public AutoJukeboxAudioPayload(BlockPos jukeboxPos, String discItemId, float volume, boolean stopOnly, List<BlockPos> emitterPositions) {
        this(jukeboxPos, discItemId, volume, stopOnly, emitterPositions, 0.0F);
    }

    public static final Type<AutoJukeboxAudioPayload> TYPE =
            new Type<>(ResourceLocation.fromNamespaceAndPath(MysticTools.MOD_ID, "auto_jukebox_audio"));

    public static final StreamCodec<ByteBuf, AutoJukeboxAudioPayload> STREAM_CODEC = StreamCodec.composite(
            BlockPos.STREAM_CODEC, AutoJukeboxAudioPayload::jukeboxPos,
            ByteBufCodecs.STRING_UTF8, AutoJukeboxAudioPayload::discItemId,
            ByteBufCodecs.FLOAT, AutoJukeboxAudioPayload::volume,
            ByteBufCodecs.BOOL, AutoJukeboxAudioPayload::stopOnly,
            BlockPos.STREAM_CODEC.apply(ByteBufCodecs.list()), AutoJukeboxAudioPayload::emitterPositions,
            ByteBufCodecs.FLOAT, AutoJukeboxAudioPayload::elapsedSeconds,
            AutoJukeboxAudioPayload::new
    );

    private static final Map<BlockPos, JukeboxSpeakerSoundInstance> ACTIVE_SOUNDS = new HashMap<>();

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void updateEmittersOnly(BlockPos jukeboxPos, float volume, List<BlockPos> newEmitters) {
        JukeboxSpeakerSoundInstance active = ACTIVE_SOUNDS.get(jukeboxPos);
        if (active != null && !active.isStopped()) {
            active.updateEmitters(volume, newEmitters);
        }
    }

    public static void handleClient(AutoJukeboxAudioPayload payload, IPayloadContext context) {
        context.enqueueWork(() -> {
            Minecraft mc = Minecraft.getInstance();
            if (mc.level == null || mc.player == null) return;

            if ("__SYNC__".equals(payload.discItemId())) {
                updateEmittersOnly(payload.jukeboxPos(), payload.volume(), payload.emitterPositions());
                return;
            }

            JukeboxSpeakerSoundInstance existing = ACTIVE_SOUNDS.get(payload.jukeboxPos());
            if (!payload.stopOnly()
                    && existing != null
                    && !existing.isStopped()
                    && payload.discItemId().equals(existing.discItemId)
                    && mc.getSoundManager().isActive(existing)) {
                existing.updateEmitters(payload.volume(), payload.emitterPositions());
                return;
            }

            JukeboxSpeakerSoundInstance prev = ACTIVE_SOUNDS.remove(payload.jukeboxPos());
            if (prev != null) {
                prev.stopNow();
                mc.getSoundManager().stop(prev);
            }
            if (payload.stopOnly() || payload.discItemId().isEmpty()) return;

            ResourceLocation itemRl = ResourceLocation.tryParse(payload.discItemId());
            if (itemRl == null || !BuiltInRegistries.ITEM.containsKey(itemRl)) return;

            Item item = BuiltInRegistries.ITEM.get(itemRl);
            ItemStack stack = new ItemStack(item);
            JukeboxPlayable playable = stack.get(DataComponents.JUKEBOX_PLAYABLE);
            if (playable == null) return;

            var songOpt = playable.song().unwrap(mc.level.registryAccess());
            if (songOpt.isEmpty()) return;

            SoundEvent soundEvent = songOpt.get().value().soundEvent().value();
            JukeboxSpeakerSoundInstance instance = new JukeboxSpeakerSoundInstance(
                    soundEvent,
                    payload.jukeboxPos(),
                    payload.discItemId(),
                    payload.volume(),
                    payload.emitterPositions(),
                    payload.elapsedSeconds()
            );
            ACTIVE_SOUNDS.put(payload.jukeboxPos(), instance);
            mc.getSoundManager().play(instance);
            if (payload.elapsedSeconds() > 0.25F) {
                triggerAsyncSeek(instance, payload.elapsedSeconds());
            }
        });
    }


    private static void triggerAsyncSeek(JukeboxSpeakerSoundInstance instance, float targetSeconds) {
        if (targetSeconds <= 0.25F) {
            instance.seekDone = true;
            return;
        }
        try {
            SoundManager sm = Minecraft.getInstance().getSoundManager();
            SoundEngine engine = null;
            for (Field f : SoundManager.class.getDeclaredFields()) {
                if (SoundEngine.class.isAssignableFrom(f.getType())) {
                    f.setAccessible(true);
                    engine = (SoundEngine) f.get(sm);
                    break;
                }
            }
            if (engine == null) return;

            Map<?, ?> instanceToChannel = null;
            for (Field f : SoundEngine.class.getDeclaredFields()) {
                if (Map.class.isAssignableFrom(f.getType())) {
                    f.setAccessible(true);
                    Map<?, ?> candidate = (Map<?, ?>) f.get(engine);
                    if (candidate != null && candidate.containsKey(instance)) {
                        instanceToChannel = candidate;
                        break;
                    }
                }
            }
            if (instanceToChannel == null) return;

            Object handle = instanceToChannel.get(instance);
            if (handle instanceof ChannelAccess.ChannelHandle ch) {
                ch.execute(channel -> {
                    if (instance.seekDone) return;
                    try {
                        int sourceId = 0;
                        for (Field cf : Channel.class.getDeclaredFields()) {
                            if (cf.getType() == int.class) {
                                cf.setAccessible(true);
                                int val = cf.getInt(channel);
                                if (val > 0) {
                                    sourceId = val;
                                    break;
                                }
                            }
                        }
                        if (sourceId > 0) {
                            org.lwjgl.openal.AL10.alSourcef(sourceId, org.lwjgl.openal.AL10.AL_GAIN, 0.0F);
                        }

                        net.minecraft.client.sounds.AudioStream attachedStream = null;
                        for (Field cf : Channel.class.getDeclaredFields()) {
                            if (net.minecraft.client.sounds.AudioStream.class.isAssignableFrom(cf.getType())) {
                                cf.setAccessible(true);
                                attachedStream = (net.minecraft.client.sounds.AudioStream) cf.get(channel);
                                break;
                            }
                        }
                        if (attachedStream == null) return;


                        // Skip targetSeconds of decoded PCM audio directly on the AudioStream (44100 Hz * 2 channels * 2 bytes = 176,400 bytes/sec)
                        javax.sound.sampled.AudioFormat fmt = attachedStream.getFormat();
                        int bytesPerSec = Math.max(1, (int) (fmt.getSampleRate() * fmt.getFrameSize()));
                        int bytesToSkip = (int) (targetSeconds * bytesPerSec);
                        int skipped = 0;
                        while (skipped < bytesToSkip) {
                            int chunk = Math.min(16384, bytesToSkip - skipped);
                            java.nio.ByteBuffer buf = attachedStream.read(chunk);
                            if (buf == null || buf.remaining() <= 0) break;
                            skipped += buf.remaining();
                        }

                        if (sourceId > 0) {
                            int processed = org.lwjgl.openal.AL10.alGetSourcei(sourceId, org.lwjgl.openal.AL10.AL_BUFFERS_PROCESSED);
                            while (processed-- > 0) {
                                org.lwjgl.openal.AL10.alSourceUnqueueBuffers(sourceId);
                            }
                            java.lang.reflect.Method pumpMethod = Channel.class.getDeclaredMethod("pumpBuffers", int.class);
                            pumpMethod.setAccessible(true);
                            pumpMethod.invoke(channel, 4);
                            if (org.lwjgl.openal.AL10.alGetSourcei(sourceId, org.lwjgl.openal.AL10.AL_SOURCE_STATE) != org.lwjgl.openal.AL10.AL_PLAYING) {
                                org.lwjgl.openal.AL10.alSourcePlay(sourceId);
                            }
                        }
                        instance.seekDone = true;
                        instance.updatePositionAndVolume();

                    } catch (Throwable ignored) {}
                });
            }
        } catch (Throwable ignored) {}
    }


    /** Tickable sound instance that follows the closest linked Speaker/Jukebox and seeks to live playback time */
    public static class JukeboxSpeakerSoundInstance extends AbstractTickableSoundInstance {
        private final BlockPos jukeboxPos;
        public final String discItemId;
        private float baseVolume;
        private List<BlockPos> emitters;
        private final float pendingSeekSeconds;
        boolean seekDone = false;
        private int seekTicks = 0;

        public JukeboxSpeakerSoundInstance(SoundEvent event, BlockPos jukeboxPos, String discItemId, float baseVolume,
                                           List<BlockPos> emitters, float pendingSeekSeconds) {
            super(event, SoundSource.RECORDS, SoundInstance.createUnseededRandom());
            this.jukeboxPos = jukeboxPos;
            this.discItemId = discItemId;
            this.baseVolume = baseVolume;
            this.emitters = new ArrayList<>(emitters);
            this.pendingSeekSeconds = pendingSeekSeconds;
            this.looping = false;
            this.delay = 0;
            this.attenuation = Attenuation.NONE;
            updatePositionAndVolume();
        }

        public void updateEmitters(float newVolume, List<BlockPos> newEmitters) {
            this.baseVolume = newVolume;
            this.emitters = new ArrayList<>(newEmitters);
            updatePositionAndVolume();
        }

        public void stopNow() {
            this.stop();
        }

        @Override
        public void tick() {
            Minecraft mc = Minecraft.getInstance();
            if (mc.level == null || mc.player == null) {
                this.stop();
                return;
            }
            if (!seekDone && pendingSeekSeconds > 0.25F) {
                if (seekTicks++ < 15) {
                    triggerAsyncSeek(this, pendingSeekSeconds);
                } else {
                    seekDone = true;
                }
            }
            updatePositionAndVolume();
        }

        private void updatePositionAndVolume() {
            Minecraft mc = Minecraft.getInstance();
            if (mc.player == null) return;

            if (!seekDone && pendingSeekSeconds > 0.25F) {
                this.volume = 0.0001F;
                return;
            }

            BlockPos closest = jukeboxPos;
            double bestDistSq = closest.distSqr(mc.player.blockPosition());
            for (BlockPos emitter : emitters) {
                double dSq = emitter.distSqr(mc.player.blockPosition());
                if (dSq < bestDistSq) {
                    bestDistSq = dSq;
                    closest = emitter;
                }
            }

            this.x = closest.getX() + 0.5;
            this.y = closest.getY() + 0.5;
            this.z = closest.getZ() + 0.5;

            double maxRange = Math.max(8.0, MachinesConfig.AUTO_JUKEBOX_RANGE.get());
            double dist = Math.sqrt(bestDistSq);
            float distanceFactor = (float) Math.max(0.0, 1.0 - (dist / maxRange));

            // Smooth perceptual volume across 0% (0.0) -> 100% (1.0) -> 200% (2.0), never hitting a false 50% ceiling
            float normalized = Math.max(0.0F, Math.min(2.0F, this.baseVolume)) / 2.0F;
            float smoothCurve = (float) Math.pow(normalized, 1.35);
            this.volume = Math.max(0.0001F, smoothCurve * distanceFactor);
        }
    }

}

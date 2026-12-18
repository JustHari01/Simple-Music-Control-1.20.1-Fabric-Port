package me.pajic.simple_music_control.mixin.client;

//? <1.21.2 {

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import me.pajic.simple_music_control.util.JukeboxTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvent;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(LevelRenderer.class)
public class LevelRendererMixin {

    @Shadow @Nullable private ClientLevel level;
    @Shadow @Final private Minecraft minecraft;

    @WrapMethod(method = "playStreamingMusic")
    private void onJukeboxPlay(SoundEvent sound, BlockPos pos, Operation<Void> original) {
        original.call(sound, pos);
        if (sound == null) JukeboxTracker.onJukeboxStop(pos);
        else JukeboxTracker.onJukeboxPlay(level, minecraft, pos);
    }
}
//?}

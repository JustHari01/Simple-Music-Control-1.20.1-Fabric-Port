package me.pajic.simple_music_control.mixin.client;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import me.pajic.simple_music_control.gui.NowPlayingWidget;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.PauseScreen;
import org.spongepowered.asm.mixin.Mixin;

//? >=1.21.6
//import me.pajic.simple_music_control.SMC;

@Mixin(PauseScreen.class)
public class PauseScreenMixin {

    @WrapMethod(method = {"extractRenderState", "render"})
    //~ if >26.3 'graphics, int mouseX, int mouseY, float a,' -> 'graphics,' {
    private void renderNowPlayingWidget(GuiGraphics graphics, int mouseX, int mouseY, float a, Operation<Void> original) {
    //~}
        //~ if >26.3 'graphics, mouseX, mouseY, a' -> 'graphics'
        original.call(graphics, mouseX, mouseY, a);
        NowPlayingWidget.displayPauseScreenWidget(graphics);
    }

    //? >=1.21.6 {
    /*@WrapMethod(method = "rendersNowPlayingToast")
    private boolean dontRenderIfModWidgetEnabled(Operation<Boolean> original) {
        if (!SMC.CONFIG.showNowPlayingWidgetInPauseMenu.get()) return original.call();
        return false;
    }
    *///?}
}

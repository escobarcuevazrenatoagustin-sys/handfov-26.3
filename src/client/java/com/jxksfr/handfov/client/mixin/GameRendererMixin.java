package com.jxksfr.handfov.client.mixin;

import com.jxksfr.handfov.client.HandFOVClient;
import net.minecraft.client.Camera;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Camera.class)
public class GameRendererMixin {
    @Inject(method = "calculateHudFov", at = @At("RETURN"), cancellable = true)
    private void handfov$modify(CallbackInfoReturnable<Float> cir) {
        cir.setReturnValue(HandFOVClient.HAND_FOV);
    }
}

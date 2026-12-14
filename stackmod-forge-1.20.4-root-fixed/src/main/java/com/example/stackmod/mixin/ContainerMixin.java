package com.example.stackmod.mixin;

import com.example.stackmod.StackConfig;
import net.minecraft.world.Container;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(Container.class)
public interface ContainerMixin {
    /** Mặc định mọi ô chứa (túi đồ, rương, thùng...) giới hạn 64 => nâng lên MAX_STACK. */
    @Inject(method = "getMaxStackSize()I", at = @At("HEAD"), cancellable = true)
    private void stackmod$containerMax(CallbackInfoReturnable<Integer> cir) {
        cir.setReturnValue(StackConfig.MAX_STACK);
    }
}

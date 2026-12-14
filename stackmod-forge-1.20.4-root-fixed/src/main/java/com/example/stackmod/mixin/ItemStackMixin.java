package com.example.stackmod.mixin;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Vanilla lưu số lượng item dạng BYTE (tối đa 127) => stack 9000 sẽ hỏng khi lưu/tải thế giới.
 * Ta lưu thêm một tag INT riêng và đọc lại.
 */
@Mixin(ItemStack.class)
public abstract class ItemStackMixin {
    @Shadow private int count;

    @Shadow protected abstract void updateEmptyCacheFlag();

    @Inject(method = "save(Lnet/minecraft/nbt/CompoundTag;)Lnet/minecraft/nbt/CompoundTag;", at = @At("RETURN"))
    private void stackmod$saveCount(CompoundTag tag, CallbackInfoReturnable<CompoundTag> cir) {
        tag.putInt("StackModCount", this.count);
    }

    @Inject(method = "<init>(Lnet/minecraft/nbt/CompoundTag;)V", at = @At("RETURN"))
    private void stackmod$loadCount(CompoundTag tag, CallbackInfo ci) {
        if (tag.contains("StackModCount", 99)) {
            this.count = tag.getInt("StackModCount");
            this.updateEmptyCacheFlag();
        }
    }
}

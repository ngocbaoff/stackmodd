
package com.example.stackmod.mixin;

import com.example.stackmod.StackConfig;
import net.minecraft.world.Container;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

@Mixin(Container.class)
public interface ContainerMixin {

    /**
     * Tăng giới hạn stack mặc định của Container.
     */
    @Overwrite
    default int getMaxStackSize() {
        return StackConfig.MAX_STACK;
    }
}

package dev.zprestige.prestige.api.mixin;

import net.minecraft.class_304;
import net.minecraft.class_3675;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_304.class})
public interface IKeyBinding {
   @Accessor("boundKey")
   class_3675.class_306 getBoundKey();
}

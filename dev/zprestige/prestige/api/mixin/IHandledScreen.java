package dev.zprestige.prestige.api.mixin;

import net.minecraft.class_1735;
import net.minecraft.class_465;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_465.class})
public interface IHandledScreen {
   @Accessor("focusedSlot")
   class_1735 getFocusedSlot();
}

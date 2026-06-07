package dev.zprestige.prestige.api.mixin;

import java.util.List;
import net.minecraft.class_1937;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_1937.class})
public interface IWorld {
   @Accessor("blockEntityTickers")
   List getBlockEntityTickers();
}

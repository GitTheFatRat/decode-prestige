package dev.zprestige.prestige.api.mixin;

import java.util.Map;
import net.minecraft.class_5944;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin({class_5944.class})
public interface IShaderProgram {
   @Accessor("loadedUniforms")
   Map getUniformsHook();
}

package xyz.nucleoid.stimuli.mixin.world;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.CrackingIceBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(CrackingIceBlock.class)
public class CrackingIceBlockMixin {
    @WrapMethod(method = "slightlyMelt")
    protected boolean overrideForFrostedIceBlock(BlockState state, Level level, BlockPos pos, Operation<Boolean> original) {
        return original.call(state, level, pos);
    }
}

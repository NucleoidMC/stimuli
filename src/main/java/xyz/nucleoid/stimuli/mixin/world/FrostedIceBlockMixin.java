package xyz.nucleoid.stimuli.mixin.world;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.FrostedIceBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import xyz.nucleoid.stimuli.Stimuli;
import xyz.nucleoid.stimuli.event.EventResult;
import xyz.nucleoid.stimuli.event.world.IceMeltEvent;

@Mixin(FrostedIceBlock.class)
public class FrostedIceBlockMixin extends CrackingIceBlockMixin {
    @Override
    protected boolean overrideForFrostedIceBlock(BlockState state, Level level, BlockPos pos, Operation<Boolean> original) {
        if (!level.isClientSide()) {
            try (var invokers = Stimuli.select().at(level, pos)) {
                var result = invokers.get(IceMeltEvent.EVENT).onIceMelt((ServerLevel) level, pos);
                if (result == EventResult.DENY) {
                    return false;
                }
            }
        }
        return super.overrideForFrostedIceBlock(state, level, pos, original);
    }
}

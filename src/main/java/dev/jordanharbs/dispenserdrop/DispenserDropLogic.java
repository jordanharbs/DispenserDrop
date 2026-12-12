package dev.jordanharbs.dispenserdrop;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DirectionalBlock;
import net.minecraft.world.level.block.entity.DispenserBlockEntity;
import net.minecraft.world.level.block.state.BlockState;

public final class DispenserDropLogic {
    private DispenserDropLogic() {
    }

    /**
     * The lever is expected to sit between two dispensers.
     * The dispenser on the lever's left (viewed along the lever's facing direction)
     * is the only one affected by Rig Mode.
     */
    public static boolean isLeftDispenser(DispenserBlockEntity dispenser) {
        Level level = dispenser.getLevel();
        if (level == null) {
            return false;
        }

        BlockPos dispenserPos = dispenser.getBlockPos();

        for (int x = -1; x <= 1; x++) {
            for (int y = -1; y <= 1; y++) {
                for (int z = -1; z <= 1; z++) {
                    BlockPos leverPos = dispenserPos.offset(x, y, z);
                    BlockState leverState = level.getBlockState(leverPos);

                    if (!leverState.is(Blocks.LEVER)
                            || !leverState.hasProperty(DirectionalBlock.FACING)) {
                        continue;
                    }

                    Direction facing = leverState.getValue(DirectionalBlock.FACING);
                    if (!facing.getAxis().isHorizontal()) {
                        continue;
                    }

                    BlockPos leftDispenserPos = leverPos.relative(facing.getCounterClockWise());
                    if (leftDispenserPos.equals(dispenserPos)) {
                        return true;
                    }
                }
            }
        }

        return false;
    }
}

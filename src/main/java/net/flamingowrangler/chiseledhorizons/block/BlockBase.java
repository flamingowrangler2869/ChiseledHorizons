package net.flamingowrangler.chiseledhorizons.block;

import net.flamingowrangler.chiseledhorizons.utils.CHUtils;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.Shapes;
import net.minecraft.world.phys.shapes.VoxelShape;

import java.util.Arrays;
import java.util.EnumSet;

import static net.flamingowrangler.chiseledhorizons.block.BlockBase.CHFlags.TRANSLUCENT;

@SuppressWarnings("deprecation")
public class BlockBase extends Block {

    final EnumSet<CHFlags> flags;

    public BlockBase(CHFlags... flagsVA) {
        super(CHUtils.makeProperties(flagsVA));
        this.flags = flagsVA.length > 0 ? EnumSet.copyOf(Arrays.stream(flagsVA).toList()) : EnumSet.noneOf(CHFlags.class);
    }

    // glass functions
    public boolean propagatesSkylightDown(BlockState pState, BlockGetter pLevel, BlockPos pPos) {
        return flag(TRANSLUCENT) || super.propagatesSkylightDown(pState, pLevel, pPos);
    }
    public float getShadeBrightness(BlockState pState, BlockGetter pLevel, BlockPos pPos) {
        return flag(TRANSLUCENT) ? 1.0F : super.getShadeBrightness(pState, pLevel, pPos);
    }
    public VoxelShape getVisualShape(BlockState pState, BlockGetter pLevel, BlockPos pPos, CollisionContext pContext) {
        return flag(TRANSLUCENT) ? Shapes.empty() : this.getCollisionShape(pState, pLevel, pPos, pContext);
    }
    public boolean skipRendering(BlockState pState, BlockState pAdjacentBlockState, Direction pSide) {
        return (flag(TRANSLUCENT) && pAdjacentBlockState.is(this)) || super.skipRendering(pState, pAdjacentBlockState, pSide);
    }

    public boolean flag(CHFlags... flags) {
        return this.flags.containsAll(Arrays.stream(flags).toList());
    }

    public enum CHFlags {
        CONNECTING,
        TRANSLUCENT,
        TOGGLED;
    }
}

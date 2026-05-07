package net.flamingowrangler.chiseledhorizons.block;

import net.minecraft.core.BlockPos;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;

import javax.annotation.Nullable;

public class BlockToggled extends BlockBase {

    public static final BooleanProperty LIT = BlockStateProperties.LIT;

    public BlockToggled(CHFlags... flagsVA) {
        super(flagsVA);
        this.registerDefaultState(this.defaultBlockState().setValue(LIT, false));
    }

    @Nullable
    public BlockState getStateForPlacement(BlockPlaceContext pContext) {
        return this.defaultBlockState().setValue(LIT, pContext.getLevel().hasNeighborSignal(pContext.getClickedPos()));
    }

    public void flipState(BlockState state, Level level, BlockPos pos) {
        level.setBlock(pos, state.cycle(LIT), 2);
    }

    public void setState(BlockState state, Level level, BlockPos pos, boolean lit) {
        level.setBlock(pos, state.setValue(LIT, lit), 2);
    }

    @Override
    @SuppressWarnings("deprecation")
    public void neighborChanged(BlockState state, Level level, BlockPos pos, Block neighborBlock, BlockPos neighborPos, boolean movedByPiston) {
        setState(state, level, pos, level.hasNeighborSignal(pos));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> pBuilder) {
        pBuilder.add(LIT);
    }
}

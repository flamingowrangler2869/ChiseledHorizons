package net.flamingowrangler.chiseledhorizons.block;

import net.flamingowrangler.chiseledhorizons.datagen.ModBlockStateProvider.SharedSide;
import net.flamingowrangler.chiseledhorizons.utils.CHUtils;
import net.minecraft.core.Direction;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.EnumProperty;

public class BlockAxial extends BlockBase {
    public static final EnumProperty<Direction.Axis> AXIS = BlockStateProperties.AXIS;
    public SharedSide sharedSide;
    public CHUtils.PooledTexture sharedTexture;

    public BlockAxial(SharedSide sharedSide, CHUtils.PooledTexture sharedTexture, CHFlags... flags) {
        super(flags);
        this.registerDefaultState(this.defaultBlockState().setValue(AXIS, Direction.Axis.Y));
        this.sharedSide = sharedSide;
        this.sharedTexture = sharedTexture;
    }

    public BlockAxial(CHFlags... flags) {
        super(flags);
        this.registerDefaultState(this.defaultBlockState().setValue(AXIS, Direction.Axis.Y));
        this.sharedSide = null;
        this.sharedTexture = null;
    }

    public BlockAxial setSharedSideAndTexture(SharedSide sharedSide, CHUtils.PooledTexture sharedTexture) {
        this.sharedSide = sharedSide;
        this.sharedTexture = sharedTexture;
        return this;
    }

    @SuppressWarnings("deprecation")
    public BlockState rotate(BlockState pState, Rotation pRot) {
        return rotatePillar(pState, pRot);
    }

    public static BlockState rotatePillar(BlockState pState, Rotation pRotation) {
        return switch (pRotation) {
            case COUNTERCLOCKWISE_90, CLOCKWISE_90 -> switch (pState.getValue(AXIS)) {
                case X -> pState.setValue(AXIS, Direction.Axis.Z);
                case Z -> pState.setValue(AXIS, Direction.Axis.X);
                default -> pState;
            };
            default -> pState;
        };
    }

    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> pBuilder) {
        pBuilder.add(AXIS);
    }

    public BlockState getStateForPlacement(BlockPlaceContext pContext) {
        return this.defaultBlockState().setValue(AXIS, pContext.getClickedFace().getAxis());
    }
}

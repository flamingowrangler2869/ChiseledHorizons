package net.flamingowrangler.chiseledhorizons.block;

import net.flamingowrangler.chiseledhorizons.utils.CHUtils;
import net.flamingowrangler.chiseledhorizons.utils.CHUtils.PooledTexture;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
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

    private final EnumSet<CHFlags> flags;
    private final PooledTexture pooledTexture;


    public BlockBase(CHFlags... flagsVA) {
        this(null, flagsVA);
    }

    public BlockBase(PooledTexture pooledTexture, CHFlags... flagsVA) {
        super(CHUtils.makeProperties(flagsVA));
        this.flags = flagsVA.length > 0 ? EnumSet.copyOf(Arrays.stream(flagsVA).toList()) : EnumSet.noneOf(CHFlags.class);
        this.pooledTexture = pooledTexture;
    }

    public boolean hasPooledTexture() {
        return this.pooledTexture != null;
    }

    public ResourceLocation getPooledTexture() {
        return this.pooledTexture.get();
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

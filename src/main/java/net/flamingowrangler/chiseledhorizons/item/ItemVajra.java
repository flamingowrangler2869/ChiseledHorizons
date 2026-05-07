package net.flamingowrangler.chiseledhorizons.item;

import net.flamingowrangler.chiseledhorizons.block.BlockToggled;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

import javax.annotation.Nullable;

public class ItemVajra extends ItemBase {

    boolean purple = false;

    public ItemVajra() {
        super(new Properties().stacksTo(1));
    }

    @Override
    public boolean onBlockStartBreak(ItemStack itemstack, BlockPos pos, Player player) {
        return true;
    }

    @Override
    public InteractionResult useOn(UseOnContext pContext) {
        Level level = pContext.getLevel();
        BlockPos pos = pContext.getClickedPos();
        BlockState state = level.getBlockState(pos);
        if (state.getBlock() instanceof BlockToggled)
            state.setValue(BlockToggled.LIT, true);
        return super.useOn(pContext);
    }

    public void flipPurple() {
        purple = !purple;
    }

    public static float call(ItemStack stack, @Nullable ClientLevel level, @Nullable LivingEntity living, int seed) {
        assert living != null;
        float output = (living.isUsingItem() && living.getUseItem() == stack) ? 1.0F : 0.0F;
        if (output == 1.0f) {
            System.out.println("gay");
            if (stack.getItem() instanceof ItemVajra) ((ItemVajra) stack.getItem()).flipPurple();
        }
        return output;
    }
}

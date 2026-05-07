package net.flamingowrangler.chiseledhorizons.utils;

import net.flamingowrangler.chiseledhorizons.block.BlockBase;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.client.model.generators.ModelProvider;

import java.util.Arrays;
import java.util.HashSet;

import static net.flamingowrangler.chiseledhorizons.ChiseledHorizons.MODID;
import static net.flamingowrangler.chiseledhorizons.block.BlockBase.CHFlags.TRANSLUCENT;

public class CHUtils {

    public static boolean never(BlockState blockState, BlockGetter blockGetter, BlockPos blockPos) {
        return false;
    }

    public static boolean flag(BlockBase.CHFlags[] flagsArray, BlockBase.CHFlags... flagsToCatch) {
        return new HashSet<>(Arrays.asList(flagsArray)).containsAll(Arrays.asList(flagsToCatch));
    }

    public static BlockBehaviour.Properties makeProperties(BlockBase.CHFlags... flags) {
        BlockBehaviour.Properties blockProperties = BlockBehaviour.Properties.of().sound(SoundType.METAL);
        if (flag(flags, TRANSLUCENT)) blockProperties = blockProperties.noOcclusion().isViewBlocking(CHUtils::never);
        return blockProperties;
    }

    public enum PooledTexture {
        GODFORGE_MAIN_CASING,
        ;

        @Override
        public String toString() {
            return super.toString().toLowerCase();
        }

        public ResourceLocation get() {
            return ResourceLocation.fromNamespaceAndPath(MODID, ModelProvider.BLOCK_FOLDER + "/" + this);
        }

//        public static HashMap<String, ResourceLocation> sharedTexturePool = new HashMap<>();
//        static {
//          List.of(
//            "godforge_main_casing"
//          ).forEach(key -> sharedTexturePool.put(key, ResourceLocation.parse(key)));
//        }
    }
}

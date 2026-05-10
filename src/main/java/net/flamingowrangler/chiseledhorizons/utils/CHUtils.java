package net.flamingowrangler.chiseledhorizons.utils;

import net.flamingowrangler.chiseledhorizons.block.BlockBase;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.client.model.generators.ModelProvider;
import org.apache.commons.lang3.tuple.Pair;

import java.util.Arrays;
import java.util.HashSet;

import static net.flamingowrangler.chiseledhorizons.ChiseledHorizons.MODID;
import static net.flamingowrangler.chiseledhorizons.block.BlockBase.CHFlags.TRANSLUCENT;

public class CHUtils {

    /**
     * bifurcates a string at a specified delimiter;
     * essentially a wrapper for String.split that
     * automatically puts the result back into strings
     *
     * <p> input string is mutated into the 1st substring,
     * returned value is 2nd substring
     *
     * <p> example: if {@code input = "one/two"}, then
     * {@code splitAt(input, "/")} will set {@code input == "one"}
     * and will return {@code "two"}.
     *
     * @param input full string, mutated into substring
     *              before delimiter
     * @param delim delimiter
     * @return substring after delimiter
     */
    public static Pair<String, String> splitAt(String input, String delim) {
        if (input.contains(delim)) {
            String[] parts = input.split(delim);
            return Pair.of(parts[0], parts[1]);
        } else {
            return Pair.of("", input);
        }
    }

    /**
     * "/" if empty, "/input/" otherwise <p>
     * Used for resource locators
     */
    public static String slashes(String input) {
        return input == null || input.isEmpty() ? "/" : "/" + input + "/";
    }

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

        // "__" separates file name and subdir
        NO_POOLED_TEXTURE,
        GODFORGE__MAIN_CASING("godforge/transcendentally_amplified_magnetic_confinement_casing"),
        ;

        private final ResourceLocation location;

        PooledTexture() {
            Pair<String, String> locParts = CHUtils.splitAt(this.toString(), "__");
            this.location = ResourceLocation.fromNamespaceAndPath(MODID, ModelProvider.BLOCK_FOLDER+CHUtils.slashes(locParts.getLeft())+locParts.getRight());
        }

        PooledTexture(String path) {
            this.location = ResourceLocation.fromNamespaceAndPath(MODID, ModelProvider.BLOCK_FOLDER+"/"+path);
        }

        public String getSubdir() {
            String str = this.toString();
            return this.toString().substring(0, str.indexOf("__"));
        }

        public ResourceLocation get() {
            return location;
        }

        @Override
        public String toString() {
            return super.toString().toLowerCase();
        }
    }
}

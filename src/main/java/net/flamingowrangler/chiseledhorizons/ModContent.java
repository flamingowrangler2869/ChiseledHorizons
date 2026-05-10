package net.flamingowrangler.chiseledhorizons;

import net.flamingowrangler.chiseledhorizons.block.BlockAxial;
import net.flamingowrangler.chiseledhorizons.block.BlockBase;
import net.flamingowrangler.chiseledhorizons.block.BlockToggled;
import net.flamingowrangler.chiseledhorizons.item.ItemVajra;
import net.flamingowrangler.chiseledhorizons.utils.CHUtils;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.packs.resources.Resource;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.client.model.generators.ModelProvider;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.RegistryObject;
import org.apache.commons.lang3.tuple.Pair;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Supplier;

import static net.flamingowrangler.chiseledhorizons.ChiseledHorizons.*;
import static net.flamingowrangler.chiseledhorizons.block.BlockBase.CHFlags;
import static net.flamingowrangler.chiseledhorizons.block.BlockBase.CHFlags.*;
import static net.flamingowrangler.chiseledhorizons.utils.CHUtils.PooledTexture.*;
import static net.flamingowrangler.chiseledhorizons.datagen.ModBlockStateProvider.SharedSide.*;

public final class ModContent {

    public static final RegistryObject<Item> CHI_VAJRA = registerItem("vajra", ItemVajra::new);
    static { RegisteredBlocks.init(); }

    public static <I extends Item> RegistryObject<I> registerItem(String id, Supplier<I> item) {
        return ModItems.register(id, item);
    }

    public static void register(IEventBus eventBus) {
        ModBlocks.register(eventBus);
        ModItems.register(eventBus);
    }

    public enum RegisteredBlocks {
        CHB_FAST("fastblock", BlockBase::new),
        CHB_PILLAR("pillarblock", BlockAxial::new),
        CHB_REDSTONE_TEST("redstone_test", BlockToggled::new),
        CHB_REINFORCED_GLASS("reinforced_glass", BlockBase::new, TRANSLUCENT),
        CHB_FORCE_FIELD_GLASS("force_field_glass", BlockAxial::new, TRANSLUCENT),
        CHB_SPEEDING_PIPE_CASING("speeding_pipe_casing", BlockAxial::new),
        CHB_SOLID_STEEL_CASING("solid_steel_casing", BlockBase::new),
        CHB_FROST_PROOF_CASING("frost_proof_casing", BlockBase::new),
        CHB_CLEAN_STAINLESS_STEEL_CASING("clean_stainless_steel_casing", BlockBase::new),
        CHB_STABLE_TITANIUM_CASING("stable_titanium_casing", BlockBase::new),
        CHB_ROBUST_TUNGSTENSTEEL_CASING("robust_tungstensteel_casing", BlockBase::new),
        CHB_HEAT_PROOF_CASING("heat_proof_casing", BlockBase::new),
        CHB_CHEMICALLY_INERT_CASING("chemically_inert_casing", BlockBase::new),
        CHB_ADVANCED_IRIDIUM_PLATED_CASING("advanced_iridium_plated_casing", BlockBase::new),
        CHB_LASER_CONTAINMENT_CASING("laser_containment_casing", BlockBase::new),
        CHB_MULTI_USE_CASING("multi_use_casing", BlockBase::new),
        CHB_PRESSURE_CONTAINMENT_CASING("pressure_containment_casing", BlockBase::new),
        CHB_SUPERCONDUCTING_COIL("superconducting_coil", BlockBase::new),

        CHB_TRANSCENDENTALLY_AMPLIFIED_MAGNETIC_CONFINEMENT_CASING("godforge/transcendentally_amplified_magnetic_confinement_casing", BlockBase::new),
        CHB_HARMONIC_PHONON_TRANSMISSION_CONDUIT("godforge/harmonic_phonon_transmission_conduit", BlockBase::new),
        CHB_REMOTE_GRAVITON_FLOW_MODULATOR("godforge/remote_graviton_flow_modulator", () -> new BlockAxial().setSharedSideAndTexture(END, GODFORGE__MAIN_CASING)),
        CHB_MEDIAL_GRAVITON_FLOW_MODULATOR("godforge/medial_graviton_flow_modulator", () -> new BlockAxial().setSharedSideAndTexture(END, GODFORGE__MAIN_CASING)),
        CHB_CENTRAL_GRAVITON_FLOW_MODULATOR("godforge/central_graviton_flow_modulator", () -> new BlockAxial().setSharedSideAndTexture(END, GODFORGE__MAIN_CASING)),


        CHB_CRUDE_SPACETIME_COMPRESSION_FIELD_GENERATOR("eoh/crude_spacetime_compression_field_generator", BlockBase::new),
        CHB_CRUDE_TIME_DILATION_FIELD_GENERATOR("eoh/crude_time_dilation_field_generator", BlockBase::new),
        CHB_CRUDE_STABILIZATION_FIELD_GENERATOR("eoh/crude_stabilization_field_generator", BlockBase::new),
        CHB_PRIMITIVE_SPACETIME_COMPRESSION_FIELD_GENERATOR("eoh/primitive_spacetime_compression_field_generator", BlockBase::new),
        CHB_PRIMITIVE_TIME_DILATION_FIELD_GENERATOR("eoh/primitive_time_dilation_field_generator", BlockBase::new),
        CHB_PRIMITIVE_STABILIZATION_FIELD_GENERATOR("eoh/primitive_stabilization_field_generator", BlockBase::new),
        CHB_STABLE_SPACETIME_COMPRESSION_FIELD_GENERATOR("eoh/stable_spacetime_compression_field_generator", BlockBase::new),
        CHB_STABLE_TIME_DILATION_FIELD_GENERATOR("eoh/stable_time_dilation_field_generator", BlockBase::new),
        CHB_STABLE_STABILIZATION_FIELD_GENERATOR("eoh/stable_stabilization_field_generator", BlockBase::new),
        CHB_ADVANCED_SPACETIME_COMPRESSION_FIELD_GENERATOR("eoh/advanced_spacetime_compression_field_generator", BlockBase::new),
        CHB_ADVANCED_TIME_DILATION_FIELD_GENERATOR("eoh/advanced_time_dilation_field_generator", BlockBase::new),
        CHB_ADVANCED_STABILIZATION_FIELD_GENERATOR("eoh/advanced_stabilization_field_generator", BlockBase::new),
        CHB_SUPERB_SPACETIME_COMPRESSION_FIELD_GENERATOR("eoh/superb_spacetime_compression_field_generator", BlockBase::new),
        CHB_SUPERB_TIME_DILATION_FIELD_GENERATOR("eoh/superb_time_dilation_field_generator", BlockBase::new),
        CHB_SUPERB_STABILIZATION_FIELD_GENERATOR("eoh/superb_stabilization_field_generator", BlockBase::new),
        CHB_EXOTIC_SPACETIME_COMPRESSION_FIELD_GENERATOR("eoh/exotic_spacetime_compression_field_generator", BlockBase::new),
        CHB_EXOTIC_TIME_DILATION_FIELD_GENERATOR("eoh/exotic_time_dilation_field_generator", BlockBase::new),
        CHB_EXOTIC_STABILIZATION_FIELD_GENERATOR("eoh/exotic_stabilization_field_generator", BlockBase::new),
        CHB_PERFECT_SPACETIME_COMPRESSION_FIELD_GENERATOR("eoh/perfect_spacetime_compression_field_generator", BlockBase::new),
        CHB_PERFECT_TIME_DILATION_FIELD_GENERATOR("eoh/perfect_time_dilation_field_generator", BlockBase::new),
        CHB_PERFECT_STABILIZATION_FIELD_GENERATOR("eoh/perfect_stabilization_field_generator", BlockBase::new),
        CHB_TIPLER_SPACETIME_COMPRESSION_FIELD_GENERATOR("eoh/tipler_spacetime_compression_field_generator", BlockBase::new),
        CHB_TIPLER_TIME_DILATION_FIELD_GENERATOR("eoh/tipler_time_dilation_field_generator", BlockBase::new),
        CHB_TIPLER_STABILIZATION_FIELD_GENERATOR("eoh/tipler_stabilization_field_generator", BlockBase::new),
        CHB_GALLIFREYAN_SPACETIME_COMPRESSION_FIELD_GENERATOR("eoh/gallifreyan_spacetime_compression_field_generator", BlockBase::new),
        CHB_GALLIFREYAN_TIME_DILATION_FIELD_GENERATOR("eoh/gallifreyan_time_dilation_field_generator", BlockBase::new),
        CHB_GALLIFREYAN_STABILIZATION_FIELD_GENERATOR("eoh/gallifreyan_stabilization_field_generator", BlockBase::new),

        CHB_CUPRONICKEL_COIL("coils/cupronickel_coil", BlockToggled::new),
        CHB_KANTHAL_COIL("coils/kanthal_coil", BlockToggled::new),
        CHB_NICHROME_COIL("coils/nichrome_coil", BlockToggled::new),
        CHB_TPV_ALLOY_COIL("coils/tpv_alloy_coil", BlockToggled::new),
        CHB_HSSG_COIL("coils/hssg_coil", BlockToggled::new),
        CHB_HSSS_COIL("coils/hsss_coil", BlockToggled::new),
        CHB_NAQUADAH_COIL("coils/naquadah_coil", BlockToggled::new),
        CHB_NAQUADAH_ALLOY_COIL("coils/naquadah_alloy_coil", BlockToggled::new),
        CHB_TRINIUM_COIL("coils/trinium_coil", BlockToggled::new),
        CHB_FLUXED_ELECTRUM_COIL("coils/fluxed_electrum_coil", BlockToggled::new),
        CHB_AWAKENED_DRACONIUM_COIL("coils/awakened_draconium_coil", BlockToggled::new),
        CHB_INFINITY_COIL("coils/infinity_coil", BlockToggled::new),
        CHB_HYPOGEN_COIL("coils/hypogen_coil", BlockToggled::new),
        CHB_ETERNAL_COIL("coils/eternal_coil", BlockToggled::new),
        ;

        private final RegistryObject<? extends BlockBase> registeryObject;
        private final String name;
        private final String subdir;
        private final ResourceLocation mainTexture;

        RegisteredBlocks(String id, Function<CHFlags[], ? extends BlockBase> ctor, CHFlags... flagsVA) {
            this(id, () -> ctor.apply(flagsVA));
        }

        RegisteredBlocks(String id, Supplier<? extends BlockBase> supplier) {
            Pair<String, String> idParts = CHUtils.splitAt(id, "/");
            String subdir = idParts.getLeft();
            String name = idParts.getRight();
            this.registeryObject = ModBlocks.register(name, supplier);
            this.name = name;
            this.subdir = subdir;

            BlockBase block = supplier.get();
            if (block.hasPooledTexture()) this.mainTexture = block.getPooledTexture();
            else this.mainTexture =  ResourceLocation.fromNamespaceAndPath(MODID, ModelProvider.BLOCK_FOLDER + CHUtils.slashes(this.subdir) + this.name);

            ModItems.register(name, () -> new BlockItem(registeryObject.get(), new Item.Properties()));
        }

        public ResourceLocation getMainTexture() {
            return this.mainTexture;
        }

        public ResourceLocation getTextureWithExt(String extension) {
            return ResourceLocation.fromNamespaceAndPath(mainTexture.getNamespace(), mainTexture.getPath() + extension);
        }

        public BlockBase getBlock() { return this.registeryObject.get(); }
        public String getName() { return this.name; }

        public Class<?> getBlockClass() {
            return this.getClass();
        }

        public static void forEach(Consumer<RegisteredBlocks> action) {
            for (RegisteredBlocks block : RegisteredBlocks.values()) {
                action.accept(block);
            }
        }

        private static void init() {}
    }

    public static void init() {}
}
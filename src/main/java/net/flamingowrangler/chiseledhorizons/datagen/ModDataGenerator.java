package net.flamingowrangler.chiseledhorizons.datagen;

import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import static net.flamingowrangler.chiseledhorizons.ChiseledHorizons.MODID;

@Mod.EventBusSubscriber(modid = MODID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public class ModDataGenerator {

    @SubscribeEvent
    public static void onGatherData(GatherDataEvent event) {
        var gen = event.getGenerator();
        var pack = gen.getVanillaPack(true);
        ExistingFileHelper efh = event.getExistingFileHelper();

        pack.addProvider(output -> new ModBlockStateProvider(output, efh));
        pack.addProvider(output -> new ModItemModelProvider(output, efh));
    }
}

package net.flamingowrangler.chiseledhorizons.datagen;

import net.flamingowrangler.chiseledhorizons.ModContent;
import net.flamingowrangler.chiseledhorizons.ModContent.RegisteredBlocks;
import net.flamingowrangler.chiseledhorizons.block.BlockAxial;
import net.flamingowrangler.chiseledhorizons.block.BlockBase;
import net.flamingowrangler.chiseledhorizons.block.BlockToggled;
import net.flamingowrangler.chiseledhorizons.utils.CHUtils;
import net.minecraft.core.Direction;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.common.data.ExistingFileHelper;

import static net.flamingowrangler.chiseledhorizons.ChiseledHorizons.MODID;
import static net.flamingowrangler.chiseledhorizons.block.BlockBase.CHFlags.TRANSLUCENT;

public class ModBlockStateProvider extends BlockStateProvider {

    public ModBlockStateProvider(PackOutput output, ExistingFileHelper exFileHelper) {
        super(output, MODID, exFileHelper);
    }

    @Override
    protected void registerStatesAndModels() {
        ModContent.RegisteredBlocks.forEach(this::modBlock);
    }

//    protected void modBlock(Block block) {
//        if (block instanceof BlockAxial) {
//            if (((BlockAxial) block).sharedTexture != null)
//                axialBlockAndItemSharedTexture(block);
//            else axialBlockAndItem(block);
//        }
//        else if (block instanceof BlockToggled) simpleBlockAndItemToggled(block);
//        else if (block instanceof BlockBase) simpleBlockAndItem(block);
//    }

    public void modBlock(RegisteredBlocks block) {
        BlockBase blockObj = block.getBlock();
        String renderType = "solid";
        if (blockObj.flag(TRANSLUCENT)) renderType = "translucent";
        if (blockObj instanceof BlockAxial) {
            SharedSide sharedSide = ((BlockAxial) blockObj).sharedSide;
            CHUtils.PooledTexture sharedTexture = ((BlockAxial) blockObj).sharedTexture;
            ResourceLocation side, end;
            if (sharedSide == null) {
                side = block.getMainTexture();
                end = block.getTextureWithExt("_end");
            } else {
                end = switch (sharedSide) {
                    case SIDE -> {
                        side = sharedTexture.get();
                        yield block.getTextureWithExt("_end");
                    }
                    case END -> {
                        side = block.getMainTexture();
                        yield sharedTexture.get();
                    }
                };
            }
            ModelFile modelVertical   = models().cubeColumn(block.getName(), side, end).renderType(renderType);
            ModelFile modelHorizontal = models().cubeColumnHorizontal(block.getName()+"_horizontal", side, end).renderType(renderType);
            getVariantBuilder(blockObj)
                    .partialState().with(BlockAxial.AXIS, Direction.Axis.Y)
                    .modelForState().modelFile(modelVertical).addModel()
                    .partialState().with(BlockAxial.AXIS, Direction.Axis.Z)
                    .modelForState().modelFile(modelHorizontal).rotationX(90).addModel()
                    .partialState().with(BlockAxial.AXIS, Direction.Axis.X)
                    .modelForState().modelFile(modelHorizontal).rotationX(90).rotationY(90).addModel();
            simpleBlockItem(blockObj, modelVertical);
        } else if (blockObj instanceof BlockToggled) {
            ModelFile model = models().cubeAll(block.getName(), block.getMainTexture());
            ModelFile modelOn  = models().cubeAll(block.getName()+"_on", block.getTextureWithExt("_on"));
            getVariantBuilder(blockObj)
                    .partialState().with(BlockToggled.LIT, false)
                    .modelForState().modelFile(model).addModel()
                    .partialState().with(BlockToggled.LIT, true)
                    .modelForState().modelFile(modelOn).addModel();
            simpleBlockItem(blockObj, model);
        } else {
            ModelFile model = models().cubeAll(block.getName(), block.getMainTexture()).renderType(renderType);
            simpleBlock(blockObj, model);
            simpleBlockItem(blockObj, model);
        }
    }

    public enum SharedSide {
        SIDE, END
    }
}

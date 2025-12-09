package net.foxmcloud.realisticstart.datagen;

import static net.minecraft.core.Direction.*;

import java.util.function.Function;
import java.util.function.Supplier;

import net.foxmcloud.realisticstart.RealisticStart;
import net.minecraft.core.Direction;
import net.minecraft.data.DataGenerator;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.client.model.generators.ConfiguredModel;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.client.model.generators.MultiPartBlockStateBuilder;
import net.minecraftforge.client.model.generators.VariantBlockStateBuilder;
import net.minecraftforge.common.data.ExistingFileHelper;

/**
 * Created by brandon3055 on 28/2/20.
 */
public class BlockStateGenerator extends BlockStateProvider {

	public BlockStateGenerator(DataGenerator gen, ExistingFileHelper exFileHelper) {
		super(gen.getPackOutput(), RealisticStart.MODID, exFileHelper);
	}

	@Override
	protected void registerStatesAndModels() {
	}

	public void directionalFromNorth(Supplier<? extends Block> block, ModelFile model) {
		directionalFromNorth(block, model, 180);
	}

	public void directionalFromNorth(Supplier<? extends Block> block, ModelFile model, int angleOffset) {
		directionalFromNorth(block, $ -> model, angleOffset);
	}

	public void directionalFromNorth(Supplier<? extends Block> block, Function<BlockState, ModelFile> modelFunc) {
		directionalFromNorth(block, modelFunc, 180);
	}

	public void directionalFromNorth(Supplier<? extends Block> block, Function<BlockState, ModelFile> modelFunc, int angleOffset) {
		getVariantBuilder(block.get())
		.forAllStates(state -> {
			Direction dir = state.getValue(BlockStateProperties.FACING);
			return ConfiguredModel.builder()
					.modelFile(modelFunc.apply(state))
					.rotationX(dir == DOWN ? 90 : dir == UP ? -90 : 0)
					.rotationY(dir.getAxis().isVertical() ? 0 : (((int) dir.toYRot()) + angleOffset) % 360)
					.build();
		});
	}

	public void multiLayerBlock(Supplier<? extends Block> block, ResourceLocation solid, ResourceLocation overlay) {
	}

	public MultiPartBlockStateBuilder getMultipartBuilder(Supplier<? extends Block> b) {
		return super.getMultipartBuilder(b.get());
	}

	public void simpleBlock(Supplier<? extends Block> block, ModelFile model) {
		super.simpleBlock(block.get(), model);
	}

	public VariantBlockStateBuilder getVariantBuilder(Supplier<? extends Block> b) {
		return super.getVariantBuilder(b.get());
	}

	public void directionalBlock(Supplier<? extends Block> block, ModelFile model) {
		super.directionalBlock(block.get(), model);
	}

	public void simpleBlock(Supplier<? extends Block> block) {
		super.simpleBlock(block.get());
	}

	@Override
	public String getName() {
		return "RealisticStart Blockstates";
	}
}

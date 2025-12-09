package net.foxmcloud.realisticstart.datagen;

import static net.foxmcloud.realisticstart.RealisticStart.MODID;

import net.foxmcloud.realisticstart.RealisticStartContent;
import net.minecraft.data.DataGenerator;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

/**
 * Created by brandon3055 on 28/2/20.
 */
public class ItemModelGenerator extends ItemModelProvider {

	public ItemModelGenerator(DataGenerator generator, ExistingFileHelper existingFileHelper) {
		super(generator.getPackOutput(), MODID, existingFileHelper);
	}

	@Override
	protected void registerModels() {
		simpleItem(RealisticStartContent.FILED_BONE);
		simpleItem(RealisticStartContent.FLINT_PICKAXE_HEAD);
		simpleItem(RealisticStartContent.FLINT_AXE_HEAD);
		simpleItem(RealisticStartContent.FLINT_PICKAXE);
		simpleItem(RealisticStartContent.FLINT_AXE);
		simpleItem(RealisticStartContent.RAW_CLAY_BUCKET);
		simpleItem(RealisticStartContent.CLAY_BUCKET);
		simpleItem(RealisticStartContent.CLAY_WATER_BUCKET);
		simpleItem(RealisticStartContent.CLAY_LAVA_BUCKET);
	}

	private void simpleItem(RegistryObject<? extends Item> item) {
		simpleItem(item, "item");
	}

	private void simpleItem(RegistryObject<? extends Item> item, String textureFolder) {
		ResourceLocation reg = item.getId();
		simpleItem(item, new ResourceLocation(reg.getNamespace(), textureFolder + "/" + reg.getPath()));
	}

	private void simpleItem(RegistryObject<? extends Item> item, ResourceLocation texture) {
		ResourceLocation reg = item.getId();
		getBuilder(reg.getPath())
		.parent(new ModelFile.UncheckedModelFile("item/generated"))
		.texture("layer0", texture);
	}

	private void multiLayerItem(RegistryObject<? extends Item> item, ResourceLocation texture, ResourceLocation overlay) {
		ResourceLocation reg = item.getId();
		getBuilder(reg.getPath())
		.parent(new ModelFile.UncheckedModelFile("item/generated"))
		.texture("layer0", texture)
		.texture("layer1", overlay);
	}

	private void multiLayerItem(Item item, ResourceLocation texture, ResourceLocation overlay) {
		ResourceLocation reg = ForgeRegistries.ITEMS.getKey(item);
		getBuilder(reg.getPath())
		.parent(new ModelFile.UncheckedModelFile("item/generated"))
		.texture("layer0", texture)
		.texture("layer1", overlay);
	}

	private void blockItem(RegistryObject<? extends Block> block) {
		if (block == null) return;
		ResourceLocation reg = block.getId();
		blockItem(block, new ResourceLocation(reg.getNamespace(), "block/" + reg.getPath()));
	}

	private void blockItem(RegistryObject<? extends Block> block, ResourceLocation blockModel) {
		if (block == null) return;
		ResourceLocation reg = block.getId();
		getBuilder(reg.getPath()).parent(new ModelFile.UncheckedModelFile(blockModel));
	}

	private void dummyBlock(RegistryObject<? extends Block> block) {
		getBuilder(block.getId().getPath())//
		.parent(new ModelFile.UncheckedModelFile("builtin/generated"));
	}

	private void dummyItem(RegistryObject<? extends Item> item) {
		getBuilder(item.getId().getPath())//
		.parent(new ModelFile.UncheckedModelFile("builtin/generated"));
	}

	@Override
	public String getName() {
		return "RealisticStart Item Models";
	}
}

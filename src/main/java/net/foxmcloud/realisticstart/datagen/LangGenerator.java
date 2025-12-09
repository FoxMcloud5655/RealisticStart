package net.foxmcloud.realisticstart.datagen;

import static net.foxmcloud.realisticstart.RealisticStart.MODID;

import java.util.function.Supplier;

import net.foxmcloud.realisticstart.RealisticStartContent;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.data.LanguageProvider;

public class LangGenerator extends LanguageProvider {

	public LangGenerator(PackOutput output) {
		super(output, MODID, "en_us");
	}

	private void blocks(PrefixHelper helper) {
		//helper.addBlock(DEContent.DRACONIUM_BLOCK, "Draconium Block");
	}

	private void items(PrefixHelper helper) {
		helper.addItem(RealisticStartContent.FILED_BONE, "Filed Bone");
		helper.addItem(RealisticStartContent.FLINT_PICKAXE_HEAD, "Primitive Flint Pickaxe Head");
		helper.addItem(RealisticStartContent.FLINT_AXE_HEAD, "Primitive Flint Axe Head");
		helper.addItem(RealisticStartContent.FLINT_PICKAXE, "Primitive Flint Pickaxe");
		helper.addItem(RealisticStartContent.FLINT_AXE, "Primitive Flint Axe");
		helper.addItem(RealisticStartContent.RAW_CLAY_BUCKET, "Clay Bucket");
		helper.addItem(RealisticStartContent.CLAY_BUCKET, "Ceramic Bucket");
		helper.addItem(RealisticStartContent.CLAY_WATER_BUCKET, "Ceramic Water Bucket");
		helper.addItem(RealisticStartContent.CLAY_LAVA_BUCKET, "Ceramic Lava Bucket");
	}
	
    private void misc(PrefixHelper helper) {
        add("death.attack." + MODID + ".knapping", "%1$s bled to death");
        add("itemGroup." + MODID + ".items", "Realistic Start");
    }

	@Override
	protected void addTranslations() {
		PrefixHelper helper = new PrefixHelper(this);
		blocks(helper);
		items(helper);
		misc(helper);
	}

	@Override
	public void add(Block key, String name) {
		if (key != null) super.add(key, name);
	}

	@Override
	public void add(Item key, String name) {
		if (key != null) super.add(key, name);
	}

	public static class PrefixHelper {
		private final LangGenerator generator;
		private String prefix;

		public PrefixHelper(LangGenerator generator) {
			this.generator = generator;
		}

		public void setPrefix(String prefix) {
			this.prefix = prefix + ".";
		}

		public void add(String translationKey, String translation) {
			generator.add(prefix + translationKey, translation);
		}

		public void addBlock(Supplier<? extends Block> key, String name) {
			if (key != null && key.get() != null) generator.add(key.get(), name);
		}

		public void addItem(Supplier<? extends ItemLike> key, String name) {
			if (key != null) generator.add(key.get().asItem(), name);
		}
	}
}

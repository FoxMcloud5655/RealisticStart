package net.foxmcloud.realisticstart.datagen;

import java.util.concurrent.CompletableFuture;

import javax.annotation.Nullable;

import net.foxmcloud.realisticstart.RealisticStartContent;
import net.minecraft.core.HolderLookup.Provider;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.data.ExistingFileHelper;

public class ItemTagGenerator extends ItemTagsProvider {

	public ItemTagGenerator(PackOutput output, CompletableFuture<Provider> lookupProvider, CompletableFuture<TagLookup<Block>> blockTags, String modId, @Nullable ExistingFileHelper existingFileHelper) {
		super(output, lookupProvider, blockTags, modId, existingFileHelper);
	}

	@Override
	protected void addTags(Provider provider) {
		tag(ItemTags.PICKAXES).add(RealisticStartContent.FLINT_PICKAXE.get());
		tag(ItemTags.AXES).add(RealisticStartContent.FLINT_AXE.get());
	}
}

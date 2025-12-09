package net.foxmcloud.realisticstart.datagen;

import java.util.List;
import java.util.Set;

import net.foxmcloud.realisticstart.RealisticStart;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.loot.EntityLootSubProvider;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class DataGenEventHandler {

	@SubscribeEvent
	public static void gatherData(GatherDataEvent event) {
		DataGenerator gen = event.getGenerator();
		if (event.includeClient()) {
			gen.addProvider(true, new LangGenerator(gen.getPackOutput()));
			gen.addProvider(true, new BlockStateGenerator(gen, event.getExistingFileHelper()));
			gen.addProvider(true, new ItemModelGenerator(gen, event.getExistingFileHelper()));
		}
		if (event.includeServer()) {
			gen.addProvider(true, new RecipeGenerator(gen.getPackOutput()));
			gen.addProvider(true, new LootTableProvider(event.getGenerator().getPackOutput(), Set.of(), List.of(new LootTableProvider.SubProviderEntry(BlockLootProvider::new, LootContextParamSets.BLOCK), new LootTableProvider.SubProviderEntry(EntityLootProvider::new, LootContextParamSets.ENTITY))));
			BlockTagGenerator blockTagGenerator = new BlockTagGenerator(gen.getPackOutput(), event.getLookupProvider(), RealisticStart.MODID, event.getExistingFileHelper());
			gen.addProvider(true, blockTagGenerator);
			ItemTagGenerator itemTagGenerator = new ItemTagGenerator(gen.getPackOutput(), event.getLookupProvider(), blockTagGenerator.contentsGetter(), RealisticStart.MODID, event.getExistingFileHelper());
			gen.addProvider(true, itemTagGenerator);
			gen.addProvider(true, new DamageTypeGenerator(gen.getPackOutput(), event.getLookupProvider(), RealisticStart.MODID, event.getExistingFileHelper()));
		}
	}
}

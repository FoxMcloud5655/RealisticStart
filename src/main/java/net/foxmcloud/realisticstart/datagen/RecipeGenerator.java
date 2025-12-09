package net.foxmcloud.realisticstart.datagen;

import java.util.function.Function;
import java.util.function.Supplier;

import codechicken.lib.datagen.recipe.FurnaceRecipeBuilder;
import codechicken.lib.datagen.recipe.RecipeProvider;
import codechicken.lib.datagen.recipe.ShapedRecipeBuilder;
import codechicken.lib.datagen.recipe.ShapelessRecipeBuilder;
import net.foxmcloud.realisticstart.RealisticStartContent;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraftforge.common.Tags;
import net.minecraftforge.common.crafting.StrictNBTIngredient;
import net.minecraftforge.registries.ForgeRegistries;

public class RecipeGenerator extends RecipeProvider {

	public RecipeGenerator(PackOutput pOutput) {
		super(pOutput, "realisticstart");
	}

	@Override
	protected void registerRecipes() {
		crafting();
		smelting();
	}

	@Override
	public String getName() {
		return "Recipes";
	}


	private void crafting() {
		// Clay Bucket
		shapedRecipe(RealisticStartContent.RAW_CLAY_BUCKET, "items")
			.patternLine("C C")
			.patternLine(" C ")
			.key('C', Items.CLAY_BALL);
		shapelessRecipe(RealisticStartContent.CLAY_BUCKET, "items")
			.addIngredient(Items.CLAY_BALL)
			.addIngredient(RealisticStartContent.CLAY_BUCKET)
			.addIngredient(Items.CLAY_BALL);
		// Knapping
		shapedRecipe(RealisticStartContent.FLINT_PICKAXE_HEAD, "items")
			.patternLine("B")
			.patternLine("F")
			.key('B', RealisticStartContent.FILED_BONE)
			.key('F', Items.FLINT);
		shapedRecipe(RealisticStartContent.FLINT_AXE_HEAD, "items")
			.patternLine("FB")
			.key('B', RealisticStartContent.FILED_BONE)
			.key('F', Items.FLINT);
		// Tools
		shapedRecipe(RealisticStartContent.FLINT_PICKAXE, "items")
			.patternLine("SH")
			.patternLine("RR")
			.key('H', RealisticStartContent.FLINT_PICKAXE_HEAD)
			.key('S', Tags.Items.STRING)
			.key('R', Tags.Items.RODS_WOODEN);
		shapedRecipe(RealisticStartContent.FLINT_AXE, "items")
			.patternLine("SH")
			.patternLine("RR")
			.key('H', RealisticStartContent.FLINT_AXE_HEAD)
			.key('S', Tags.Items.STRING)
			.key('R', Tags.Items.RODS_WOODEN);
	}

	private void smelting() {
		smelting(RealisticStartContent.CLAY_BUCKET, "components")
			.ingredient(RealisticStartContent.RAW_CLAY_BUCKET)
			.cookingTime(200)
			.experience(0);
	}

	public static class NBTIngredient extends StrictNBTIngredient {
		public NBTIngredient(ItemStack stack) {
			super(stack);
		}
	}

	protected FurnaceRecipeBuilder smelting(Supplier<? extends ItemLike> result, String folder) {
		ResourceLocation id = ForgeRegistries.ITEMS.getKey(result.get().asItem());
		return builder(FurnaceRecipeBuilder.smelting(result.get(), 1, new ResourceLocation(id.getNamespace(), folder + "/" + id.getPath())));
	}

	protected FurnaceRecipeBuilder smelting(Supplier<? extends ItemLike> result, String folder, Function<String, String> customPath) {
		ResourceLocation id = ForgeRegistries.ITEMS.getKey(result.get().asItem());
		return builder(FurnaceRecipeBuilder.smelting(result.get(), 1, new ResourceLocation(id.getNamespace(), folder + "/" + customPath.apply(id.getPath()))));
	}

	protected ShapedRecipeBuilder shapedRecipe(Supplier<? extends ItemLike> result, String folder) {
		ResourceLocation id = ForgeRegistries.ITEMS.getKey(result.get().asItem());
		return builder(ShapedRecipeBuilder.builder(result.get(), 1, new ResourceLocation(id.getNamespace(), folder + "/" + id.getPath())));
	}

	protected ShapedRecipeBuilder shapedRecipe(ItemLike result, String folder) {
		ResourceLocation id = ForgeRegistries.ITEMS.getKey(result.asItem());
		return builder(ShapedRecipeBuilder.builder(result, 1, new ResourceLocation(id.getNamespace(), folder + "/" + id.getPath())));
	}

	protected ShapedRecipeBuilder shapedRecipe(Supplier<? extends ItemLike> result, int count, String folder) {
		ResourceLocation id = ForgeRegistries.ITEMS.getKey(result.get().asItem());
		return builder(ShapedRecipeBuilder.builder(result.get(), count, new ResourceLocation(id.getNamespace(), folder + "/" + id.getPath())));
	}

	protected ShapedRecipeBuilder shapedRecipe(Supplier<? extends ItemLike> result, int count, String folder, Function<String, String> customPath) {
		ResourceLocation id = ForgeRegistries.ITEMS.getKey(result.get().asItem());
		return builder(ShapedRecipeBuilder.builder(result.get(), count, new ResourceLocation(id.getNamespace(), folder + "/" + customPath.apply(id.getPath()))));
	}

	protected ShapelessRecipeBuilder shapelessRecipe(Supplier<? extends ItemLike> result, String folder) {
		ResourceLocation id = ForgeRegistries.ITEMS.getKey(result.get().asItem());
		return builder(ShapelessRecipeBuilder.builder(new ItemStack(result.get(), 1), new ResourceLocation(id.getNamespace(), folder + "/" + id.getPath())));
	}

	protected ShapelessRecipeBuilder shapelessRecipe(Supplier<? extends ItemLike> result, String folder, Function<String, String> customPath) {
		ResourceLocation id = ForgeRegistries.ITEMS.getKey(result.get().asItem());
		return builder(ShapelessRecipeBuilder.builder(new ItemStack(result.get(), 1), new ResourceLocation(id.getNamespace(), folder + "/" + customPath.apply(id.getPath()))));
	}

	protected ShapelessRecipeBuilder shapelessRecipe(Supplier<? extends ItemLike> result, int count, String folder) {
		ResourceLocation id = ForgeRegistries.ITEMS.getKey(result.get().asItem());
		return builder(ShapelessRecipeBuilder.builder(new ItemStack(result.get(), count), new ResourceLocation(id.getNamespace(), folder + "/" + id.getPath())));
	}

	protected ShapelessRecipeBuilder shapelessRecipe(ItemLike result, int count, ResourceLocation id) {
		return builder(ShapelessRecipeBuilder.builder(new ItemStack(result, count), id));
	}

	protected ShapelessRecipeBuilder shapelessRecipe(ItemLike result, int count, String folder, Function<String, String> customPath) {
		ResourceLocation id = ForgeRegistries.ITEMS.getKey(result.asItem());
		return builder(ShapelessRecipeBuilder.builder(new ItemStack(result, count), new ResourceLocation(id.getNamespace(), folder + "/" + customPath.apply(id.getPath()))));
	}
}

package net.foxmcloud.realisticstart;

import static net.foxmcloud.realisticstart.RealisticStart.MODID;

import java.util.ArrayList;
import java.util.List;

import net.foxmcloud.realisticstart.items.ClayBucketItem;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.material.Fluids;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegisterEvent;
import net.minecraftforge.registries.RegistryObject;

public class RealisticStartContent {

	public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, MODID);
	public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, MODID);
	public static final DeferredRegister<BlockEntityType<?>> TILE_ENTITIES = DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, MODID);
	public static final DeferredRegister<MenuType<?>> MENU_TYPES = DeferredRegister.create(ForgeRegistries.MENU_TYPES, MODID);
	public static final DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, MODID);
	public static final DeferredRegister<RecipeType<?>> RECIPE_TYPES = DeferredRegister.create(ForgeRegistries.RECIPE_TYPES, MODID);
	public static final DeferredRegister<RecipeSerializer<?>> RECIPE_SERIAL = DeferredRegister.create(ForgeRegistries.RECIPE_SERIALIZERS, MODID);
	public static final DeferredRegister<Enchantment> ENCHANTMENTS = DeferredRegister.create(ForgeRegistries.ENCHANTMENTS, MODID);

	public static void init() {
		IEventBus eventBus = FMLJavaModLoadingContext.get().getModEventBus();
		BLOCKS.register(eventBus);
		ITEMS.register(eventBus);
		TILE_ENTITIES.register(eventBus);
		MENU_TYPES.register(eventBus);
		ENTITY_TYPES.register(eventBus);
		RECIPE_TYPES.register(eventBus);
		RECIPE_SERIAL.register(eventBus);
		ENCHANTMENTS.register(eventBus);
		eventBus.addListener(RealisticStartContent::registerMisc);
	}

	// Configurable Item Properties
	public static final Item.Properties filedBoneProps = new Item.Properties();
	public static final Item.Properties singleStackProps = new Item.Properties().stacksTo(1);
	public static final Item.Properties flintToolProps = new Item.Properties().defaultDurability(40);
	public static final Item.Properties clayBucketProps = new Item.Properties().defaultDurability(50);
	
	// Knapping
	public static final RegistryObject<Item> FILED_BONE = ITEMS.register("filed_bone", () -> new Item(filedBoneProps));
	public static final RegistryObject<Item> FLINT_PICKAXE_HEAD = ITEMS.register("flint_pickaxe_head", () -> new Item(singleStackProps));
	public static final RegistryObject<Item> FLINT_AXE_HEAD = ITEMS.register("flint_axe_head", () -> new Item(singleStackProps));
	
	// Tools
	public static final RegistryObject<Item> FLINT_PICKAXE = ITEMS.register("flint_pickaxe", () -> new PickaxeItem(Tiers.STONE, 1, -2.8F, flintToolProps));
	public static final RegistryObject<Item> FLINT_AXE = ITEMS.register("flint_axe", () -> new AxeItem(Tiers.STONE, 7, -3.2F, flintToolProps));
	
	// Clay Bucket
	public static final RegistryObject<Item> RAW_CLAY_BUCKET = ITEMS.register("raw_clay_bucket", () -> new Item(singleStackProps));
	public static final RegistryObject<Item> CLAY_BUCKET = ITEMS.register("clay_bucket", () -> new ClayBucketItem(() -> Fluids.EMPTY, clayBucketProps));
	public static final RegistryObject<Item> CLAY_WATER_BUCKET = ITEMS.register("clay_water_bucket", () -> new ClayBucketItem(() -> Fluids.WATER, clayBucketProps));
	public static final RegistryObject<Item> CLAY_LAVA_BUCKET = ITEMS.register("clay_lava_bucket", () -> new ClayBucketItem(() -> Fluids.LAVA, clayBucketProps));

    private static void registerMisc(RegisterEvent event) {
        event.register(Registries.CREATIVE_MODE_TAB, helper -> {
            helper.register(new ResourceLocation(MODID, "items"), CreativeModeTab.builder()
            	.title(Component.translatable("itemGroup." + MODID + ".items"))
            	.icon(() -> FILED_BONE.get().getDefaultInstance())
            	.displayItems((params, output) -> {
                    List<ResourceLocation> sorted = new ArrayList<>(BuiltInRegistries.ITEM.keySet());
                    sorted.sort(ResourceLocation::compareNamespaced);
                    for (ResourceLocation key : sorted) {
                        if (key.getNamespace().equals(MODID)) {
                            Item item = BuiltInRegistries.ITEM.get(key);
                            output.accept(item);
                        }
                    }
                })
            	.build()
            );
        });
    }
}
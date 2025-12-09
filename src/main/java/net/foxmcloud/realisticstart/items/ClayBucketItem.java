package net.foxmcloud.realisticstart.items;

import java.util.function.Supplier;

import static net.foxmcloud.realisticstart.RealisticStartContent.*;

import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.stats.Stats;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.BucketItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemUtils;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.BucketPickup;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.PowderSnowBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

public class ClayBucketItem extends BucketItem {

	public ClayBucketItem(Supplier<? extends Fluid> supplier, Properties builder) {
		super(supplier, builder);
	}

	public void inventoryTick(ItemStack stack, Level level, Entity entity, int slotId, boolean isSelected) {
		if (!level.isClientSide && level.getGameTime() % 20 == 0 && stack.is(CLAY_LAVA_BUCKET.get())) {
			if (entity instanceof ServerPlayer player && player.isCreative()) {
				return;
			}
			if (stack.getDamageValue() + 1 >= stack.getMaxDamage()) {
				stack.shrink(1);
				level.setBlock(entity.blockPosition(), Blocks.LAVA.defaultBlockState(), 3);
				entity.playSound(SoundEvents.GLASS_BREAK);
			}
			else {
				stack.setDamageValue(stack.getDamageValue() + 1);
			}
		}
	}

	// This is pretty much a direct copy of the original bucket, just modified to skip things this bucket
	// can't handle and to return the clay versions of the bucket item rather than the default iron ones.
	@Override
	public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
		ItemStack itemStack = player.getItemInHand(hand);
		BlockHitResult blockHitResult = getPlayerPOVHitResult(level, player, itemStack.getItem() == CLAY_BUCKET.get() ? ClipContext.Fluid.SOURCE_ONLY : ClipContext.Fluid.NONE);
		if (blockHitResult.getType() == HitResult.Type.MISS) {
			return InteractionResultHolder.pass(itemStack);
		}
		else if (blockHitResult.getType() != HitResult.Type.BLOCK) {
			return InteractionResultHolder.pass(itemStack);
		}
		else {
			BlockPos hitBlockPos = blockHitResult.getBlockPos();
			Direction dirOfHitBlock = blockHitResult.getDirection();
			BlockPos oppositeBlockPos = hitBlockPos.relative(dirOfHitBlock);
			if (level.mayInteract(player, hitBlockPos) && player.mayUseItemAt(oppositeBlockPos, dirOfHitBlock, itemStack)) {
				if (itemStack.getItem() == CLAY_BUCKET.get()) {
					BlockState hitBlockState = level.getBlockState(hitBlockPos);
					Block hitBlock = hitBlockState.getBlock();
					if (hitBlock instanceof BucketPickup && !(hitBlock instanceof PowderSnowBlock)) {
						if (hitBlock instanceof LiquidBlock && !(hitBlock.equals(Blocks.WATER) || hitBlock.equals(Blocks.LAVA))) {
							return InteractionResultHolder.pass(itemStack);
						}
						BucketPickup bucketPickup = (BucketPickup)hitBlockState.getBlock();
						ItemStack resultItemStack = bucketPickup.pickupBlock(level, hitBlockPos, hitBlockState);
						if (!resultItemStack.isEmpty()) {
							if (!player.isCreative()) {
								if (resultItemStack.is(Items.WATER_BUCKET)) {
									resultItemStack = CLAY_WATER_BUCKET.get().getDefaultInstance();
								}
								else if (resultItemStack.is(Items.LAVA_BUCKET)) {
									resultItemStack = CLAY_LAVA_BUCKET.get().getDefaultInstance();
								}
								else {
									resultItemStack = CLAY_BUCKET.get().getDefaultInstance();
								}
								resultItemStack.setDamageValue(itemStack.getDamageValue());
							}
							else {
								resultItemStack = ItemStack.EMPTY;
							}
							player.awardStat(Stats.ITEM_USED.get(this));
							bucketPickup.getPickupSound(hitBlockState).ifPresent((sound) -> {
								player.playSound(sound, 1.0F, 1.0F);
							});
							level.gameEvent(player, GameEvent.FLUID_PICKUP, hitBlockPos);
							ItemStack transformedItemStack = ItemUtils.createFilledResult(itemStack, player, resultItemStack);
							if (!level.isClientSide) {
								CriteriaTriggers.FILLED_BUCKET.trigger((ServerPlayer)player, resultItemStack);
							}
							return InteractionResultHolder.sidedSuccess(transformedItemStack, level.isClientSide());
						}
					}
					return InteractionResultHolder.fail(itemStack);
				}
				else {
					BlockState blockstate = level.getBlockState(hitBlockPos);
					BlockPos blockpos2 = canBlockContainFluid(level, hitBlockPos, blockstate) ? hitBlockPos : oppositeBlockPos;
					if (this.emptyContents(player, level, blockpos2, blockHitResult, itemStack)) {
						this.checkExtraContent(player, level, itemStack, blockpos2);
						if (player instanceof ServerPlayer) {
							CriteriaTriggers.PLACED_BLOCK.trigger((ServerPlayer)player, blockpos2, itemStack);
						}

						player.awardStat(Stats.ITEM_USED.get(this));
						return InteractionResultHolder.sidedSuccess(getEmptySuccessItem(itemStack, player), level.isClientSide());
					}
					else {
						return InteractionResultHolder.fail(itemStack);
					}
				}
			}
			else {
				return InteractionResultHolder.fail(itemStack);
			}
		}
	}

	public static ItemStack getEmptySuccessItem(ItemStack bucketStack, Player player) {
		ItemStack itemStack = !player.getAbilities().instabuild ? new ItemStack(CLAY_BUCKET.get()) : bucketStack;
		itemStack.setDamageValue(bucketStack.getDamageValue());
		return itemStack;
	}
	
	@Override
	public boolean shouldCauseReequipAnimation(ItemStack oldStack, ItemStack newStack, boolean slotChanged) {
		return !oldStack.is(newStack.getItem());
	}

	public boolean isEnchantable(ItemStack stack) {
		return false;
	}
}

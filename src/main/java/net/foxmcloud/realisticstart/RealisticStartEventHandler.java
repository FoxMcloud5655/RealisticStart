package net.foxmcloud.realisticstart;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.Tags.Blocks;
import net.minecraftforge.event.entity.player.PlayerInteractEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;

public class RealisticStartEventHandler {

	@SubscribeEvent
	public void rightClickWithItem(PlayerInteractEvent.RightClickBlock event) {
		Level level = event.getLevel();
		Player player = event.getEntity();
		ItemStack stack = event.getItemStack();
		BlockState blockLookingAt = level.getBlockState(event.getHitVec().getBlockPos());
		if (stack.is(Items.BONE)) {
			if (blockLookingAt.is(Blocks.STONE) && player.getFoodData().getFoodLevel() > 7) {
				if (!level.isClientSide) {
					player.causeFoodExhaustion(8);
					stack.split(1);
					level.addFreshEntity(new ItemEntity(level, player.position().x, player.position().y, player.position().z, RealisticStartContent.FILED_BONE.get().getDefaultInstance()));
				}
				else {
					player.playSound(SoundEvents.AXE_SCRAPE);
				}
			}
		}
	}
}

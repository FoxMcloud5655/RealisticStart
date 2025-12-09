package net.foxmcloud.realisticstart;

import static net.foxmcloud.realisticstart.RealisticStart.MODID;

import java.util.HashMap;
import java.util.Map;

import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageType;
import net.minecraft.world.level.Level;

public class RealisticStartDamage {
	private static Map<ResourceKey<DamageType>, DamageSource> SOURCES = new HashMap<>();

	public static final ResourceKey<DamageType> KNAPPING = ResourceKey.create(Registries.DAMAGE_TYPE, new ResourceLocation(MODID, "knapping"));

	public static DamageSource knappingDamage(Level level) {
		return getSource(level, KNAPPING);
	}

	private static DamageSource getSource(Level level, ResourceKey<DamageType> type) {
		return SOURCES.computeIfAbsent(type, e -> {
			return new DamageSource(level.registryAccess().registry(Registries.DAMAGE_TYPE).get().getHolderOrThrow(e));
		});
	}
}

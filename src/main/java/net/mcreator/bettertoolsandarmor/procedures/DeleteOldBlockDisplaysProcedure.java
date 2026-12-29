package net.mcreator.bettertoolsandarmor.procedures;

import net.neoforged.neoforge.event.tick.LevelTickEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.Event;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;

import net.mcreator.bettertoolsandarmor.init.BetterToolsModMobEffects;

import javax.annotation.Nullable;

@EventBusSubscriber
public class DeleteOldBlockDisplaysProcedure {
	@SubscribeEvent
	public static void onWorldTick(LevelTickEvent.Post event) {
		execute(event, event.getLevel());
	}

	public static void execute(LevelAccessor world) {
		execute(null, world);
	}

	private static void execute(@Nullable Event event, LevelAccessor world) {
		if (world.getLevelData().getGameTime() % 100 == 0) {
			if (world instanceof ServerLevel _server) {
				for (Entity entityiterator : _server.getAllEntities()) {
					if (entityiterator instanceof LivingEntity) {
						if (!(entityiterator.getPersistentData().getString("frozen_block_display")).isEmpty() && !(entityiterator instanceof LivingEntity _livEnt3 && _livEnt3.hasEffect(BetterToolsModMobEffects.FROZEN))) {
							DeleteEntityIceBlockDisplayProcedure.execute(world, entityiterator, false);
							entityiterator.getPersistentData().putString("frozen_block_display", "");
						}
						if (!(entityiterator.getPersistentData().getString("pitfall_block_display")).isEmpty() && !(entityiterator instanceof LivingEntity _livEnt6 && _livEnt6.hasEffect(BetterToolsModMobEffects.PITFALL))) {
							DeleteEntityMudBlockDisplayProcedure.execute(world, entityiterator);
							entityiterator.getPersistentData().putString("pitfall_block_display", "");
						}
					}
				}
			}
		}
	}
}
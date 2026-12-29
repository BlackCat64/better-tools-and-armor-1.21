package net.mcreator.bettertoolsandarmor.procedures;

import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Entity;
import net.minecraft.resources.ResourceLocation;

import net.mcreator.bettertoolsandarmor.BetterToolsMod;

public class FrozenEffectExpiresProcedure {
	public static void execute(LevelAccessor world, Entity entity) {
		if (entity == null)
			return;
		DeleteEntityIceBlockDisplayProcedure.execute(world, entity, true);
		entity.getPersistentData().putString("frozen_block_display", "");
		if (entity instanceof LivingEntity _entity) {
			_entity.getAttribute(Attributes.MOVEMENT_SPEED).removeModifier(ResourceLocation.parse("better_tools:frozen_effect"));
		}
		if (entity instanceof LivingEntity _livingEntity2 && _livingEntity2.getAttributes().hasAttribute(Attributes.FLYING_SPEED)) {
			if (entity instanceof LivingEntity _entity) {
				_entity.getAttribute(Attributes.FLYING_SPEED).removeModifier(ResourceLocation.parse("better_tools:frozen_effect"));
			}
		}
		if (entity instanceof LivingEntity _livingEntity4 && _livingEntity4.getAttributes().hasAttribute(Attributes.JUMP_STRENGTH)) {
			if (entity instanceof LivingEntity _entity) {
				_entity.getAttribute(Attributes.JUMP_STRENGTH).removeModifier(ResourceLocation.parse("better_tools:frozen_effect"));
			}
		}
		if (!(entity instanceof Player _plr ? _plr.getAbilities().instabuild : false)) {
			BetterToolsMod.queueServerWork(5, () -> {
				entity.setTicksFrozen(55);
			});
		}
	}
}
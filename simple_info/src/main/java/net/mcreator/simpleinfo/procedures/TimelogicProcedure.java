package net.mcreator.simpleinfo.procedures;

import net.minecraft.world.level.LevelAccessor;

import net.mcreator.simpleinfo.network.SimpleInfoModVariables;

public class TimelogicProcedure {
	public static String execute(LevelAccessor world) {
		SimpleInfoModVariables.MapVariables.get(world).sec = Math.floor(world.dayTime() / 20d) % 60;
		SimpleInfoModVariables.MapVariables.get(world).mininates = Math.floor(world.dayTime() / 1200d) % 24;
		SimpleInfoModVariables.MapVariables.get(world).hours = Math.floor(world.dayTime() / 72000d) % 60;
		SimpleInfoModVariables.MapVariables.get(world).days = Math.floor(world.dayTime()) / 1728000;
		SimpleInfoModVariables.MapVariables.get(world).markSyncDirty();
		return "Time: " + ("secs: " + Math.floor(SimpleInfoModVariables.MapVariables.get(world).sec) + ("mins:" + Math.floor(SimpleInfoModVariables.MapVariables.get(world).mininates)
				+ ("hours:" + Math.floor(SimpleInfoModVariables.MapVariables.get(world).hours) + ("days:" + Math.floor(SimpleInfoModVariables.MapVariables.get(world).days)))));
	}
}
package net.mcreator.simpleinfo.client.screens;

import net.neoforged.neoforge.client.event.RenderGuiEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.api.distmarker.Dist;

import net.minecraft.world.level.Level;
import net.minecraft.world.entity.player.Player;
import net.minecraft.client.Minecraft;

import net.mcreator.simpleinfo.procedures.TooldurlogicProcedure;
import net.mcreator.simpleinfo.procedures.TimelogicProcedure;
import net.mcreator.simpleinfo.procedures.BooltooldurtunnelProcedure;

@EventBusSubscriber(Dist.CLIENT)
public class ToolduroverlayOverlay {
	@SubscribeEvent(priority = EventPriority.NORMAL)
	public static void eventHandler(RenderGuiEvent.Pre event) {
		int w = event.getGuiGraphics().guiWidth();
		int h = event.getGuiGraphics().guiHeight();
		Level world = null;
		double x = 0;
		double y = 0;
		double z = 0;
		Player entity = Minecraft.getInstance().player;
		if (entity != null) {
			world = entity.level();
			x = entity.getX();
			y = entity.getY();
			z = entity.getZ();
		}
		if (true) {
			if (BooltooldurtunnelProcedure.execute(entity))
				event.getGuiGraphics().drawString(Minecraft.getInstance().font,

						TooldurlogicProcedure.execute(entity), 1, 227, -3342388, false);
			event.getGuiGraphics().drawString(Minecraft.getInstance().font,

					TimelogicProcedure.execute(world), w / 2 + -211, h / 2 + 53, -6710785, false);
		}
	}
}
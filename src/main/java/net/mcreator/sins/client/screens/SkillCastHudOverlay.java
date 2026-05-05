package net.mcreator.sins.client.gui;

import net.mcreator.sins.skills.Skill;
import net.mcreator.sins.skills.SkillCastingManager;
import net.mcreator.sins.skills.SkillHoldManager;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.world.entity.player.Player;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderGuiLayerEvent;

@EventBusSubscriber(value = Dist.CLIENT)
public class SkillCastHudOverlay {
    @SubscribeEvent
    public static void onRenderGui(RenderGuiLayerEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        Player player = mc.player;
        if (player == null || mc.options.hideGui) return;

        GuiGraphics g = event.getGuiGraphics();
        int width = mc.getWindow().getGuiScaledWidth();
        int height = mc.getWindow().getGuiScaledHeight();

        Skill castingSkill = SkillCastingManager.getCastingSkill(player);
        if (castingSkill != null && castingSkill.showCastBar() && SkillCastingManager.isCasting(player)) {
            renderCastBar(g, player, castingSkill, width, height);
            return;
        }

        Skill holdingSkill = SkillHoldManager.getHoldingSkill(player);
        if (holdingSkill != null && holdingSkill.showHoldTimer() && SkillHoldManager.isHolding(player)) {
            renderHoldBar(g, player, holdingSkill, width, height);
        }
    }

    private static void renderCastBar(GuiGraphics g, Player player, Skill skill, int width, int height) {
        float progress = SkillCastingManager.getCastingProgress(player);
        int left = SkillCastingManager.getCastingLeft(player);
        if (left <= 0 && progress >= 1.0f) return;

        int barW = 140;
        int barH = 10;
        int x = width / 2 - barW / 2;
        int y = height - 60;
        int fill = (int) (barW * progress);

        g.fill(x - 1, y - 1, x + barW + 1, y + barH + 1, 0xFF000000);
        g.fill(x, y, x + barW, y + barH, 0xFF222222);
        g.fill(x, y, x + fill, y + barH, 0xFFFFE38A);
        g.drawCenteredString(Minecraft.getInstance().font, skill.name(), width / 2, y - 12, 0xFFFFFFFF);
        g.drawCenteredString(Minecraft.getInstance().font, String.format("%.1fs", left / 20f), width / 2, y + 14, 0xFFFFE38A);
    }

    private static void renderHoldBar(GuiGraphics g, Player player, Skill skill, int width, int height) {
        int ticks = SkillHoldManager.getHoldingTicks(player);
        int max = SkillHoldManager.getHoldingMaxTicks(player);
        if (max <= 0) return;

        int barW = 140;
        int barH = 10;
        int x = width / 2 - barW / 2;
        int y = height - 60;

        boolean overcharge = skill.hasOvercharge() && ticks > max;
        float progress = overcharge
            ? Math.min(1f, (ticks - max) / (float) max)
            : Math.min(1f, ticks / (float) max);
        int fill = (int) (barW * progress);

        int barColor = overcharge ? 0xFFFFAA00 : (ticks >= max ? 0xFF7AFF7A : 0xFF7AD7FF);
        g.fill(x - 1, y - 1, x + barW + 1, y + barH + 1, 0xFF000000);
        g.fill(x, y, x + barW, y + barH, 0xFF222222);
        g.fill(x, y, x + fill, y + barH, barColor);

        String timer = overcharge ? "OVERCHARGE" : (ticks >= max ? "Ready" : String.format("%.1fs", (max - ticks) / 20f));
        g.drawCenteredString(Minecraft.getInstance().font, skill.name(), width / 2, y - 12, 0xFFFFFFFF);
        g.drawCenteredString(Minecraft.getInstance().font, timer, width / 2, y + 14, barColor);
    }
}
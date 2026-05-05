package net.mcreator.sins.client;

import net.mcreator.sins.SinsMod;
import net.mcreator.sins.duel.SoulDrainDuel;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.api.distmarker.OnlyIn;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RenderGuiLayerEvent;

@OnlyIn(Dist.CLIENT)
@EventBusSubscriber(modid = SinsMod.MODID, value = Dist.CLIENT)
public class SoulDrainHudOverlay {

    private static final int COLOR_CASTER = 0xFF8B0000;
    private static final int COLOR_VICTIM = 0xFF4488FF;
    private static final int COLOR_BAR_BG = 0xAA000000;
    private static final int COLOR_GOLD = 0xFFFFD700;
    private static final int COLOR_COMBO = 0xFF00FF88;

    @SubscribeEvent
    public static void onRenderGui(RenderGuiLayerEvent.Post event) {
        if (SoulDrainClientState.inDuel) {
            renderDuelHUD(event.getGuiGraphics());
        }
    }

    private static void renderDuelHUD(GuiGraphics g) {
        Minecraft mc = Minecraft.getInstance();
        Font font = mc.font;
        int screenW = mc.getWindow().getGuiScaledWidth();
        int screenH = mc.getWindow().getGuiScaledHeight();

        // Заголовок
        String title = "§c§l⚔ SOUL DRAIN ⚔";
        g.drawCenteredString(font, title, screenW / 2, 30, 0xFFFFFF);

        // Роль игрока
        String roleText = SoulDrainClientState.isCaster ? "§c[DRAINING]" : "§9[RESISTING]";
        g.drawCenteredString(font, roleText, screenW / 2, 42, 0xFFFFFF);

        // Основной бар
        int barWidth = 280;
        int barHeight = 18;
        int barX = (screenW - barWidth) / 2;
        int barY = screenH - 70;

        float barValue = SoulDrainClientState.displayBar;
        float casterWidth = (barValue / 100.0f) * barWidth;

        g.fill(barX - 2, barY - 2, barX + barWidth + 2, barY + barHeight + 2, 0xFFFFFFFF);
        g.fill(barX, barY, barX + barWidth, barY + barHeight, COLOR_BAR_BG);

        int casterColor = COLOR_CASTER;
        if (SoulDrainClientState.flashTimer > 0 && SoulDrainClientState.isCaster) {
            casterColor = 0xFFFF6666;
        }
        g.fill(barX, barY, barX + (int) casterWidth, barY + barHeight, casterColor);

        int victimColor = COLOR_VICTIM;
        if (SoulDrainClientState.flashTimer > 0 && !SoulDrainClientState.isCaster) {
            victimColor = 0xFF66AAFF;
        }
        g.fill(barX + (int) casterWidth, barY, barX + barWidth, barY + barHeight, victimColor);

        int centerX = barX + barWidth / 2;
        g.fill(centerX - 1, barY - 4, centerX + 1, barY + barHeight + 4, 0xCCFFFFFF);

        int casterWinX = barX + (int) (barWidth * 0.85f);
        int victimWinX = barX + (int) (barWidth * 0.15f);
        g.fill(casterWinX - 1, barY, casterWinX + 1, barY + barHeight, 0x88FFD700);
        g.fill(victimWinX - 1, barY, victimWinX + 1, barY + barHeight, 0x88FFD700);

        String casterLabel = SoulDrainClientState.isCaster ? "§cYOU" : "§c" + SoulDrainClientState.opponentName;
        String victimLabel = SoulDrainClientState.isCaster ? "§9" + SoulDrainClientState.opponentName : "§9YOU";

        g.drawString(font, casterLabel, barX + 4, barY + 5, 0xFFFFFF);
        g.drawString(font, victimLabel, barX + barWidth - font.width(victimLabel.replaceAll("§.", "")) - 4, barY + 5, 0xFFFFFF);

        String casterPct = String.format("%.0f%%", barValue);
        String victimPct = String.format("%.0f%%", 100 - barValue);
        g.drawString(font, casterPct, barX - font.width(casterPct) - 6, barY + 5, COLOR_CASTER);
        g.drawString(font, victimPct, barX + barWidth + 6, barY + 5, COLOR_VICTIM);

        // QTE клавиша (рандомная позиция!)
        if (SoulDrainClientState.phase == SoulDrainDuel.Phase.ACTIVE ||
            SoulDrainClientState.phase == SoulDrainDuel.Phase.FINISHING) {

            renderQTEKey(g, font, screenW, screenH);
        }

        // Таймер клавиши (под клавишей)
        if (SoulDrainClientState.phase == SoulDrainDuel.Phase.ACTIVE ||
            SoulDrainClientState.phase == SoulDrainDuel.Phase.FINISHING) {

            float keyProgress = SoulDrainClientState.getKeyTimeProgress();
            int timerBarW = 60;
            int timerBarH = 4;
            
            int keyScreenX = (int) (SoulDrainClientState.keyX * screenW);
            int keyScreenY = (int) (SoulDrainClientState.keyY * screenH);
            
            int timerX = keyScreenX - timerBarW / 2;
            int timerY = keyScreenY + 30;

            g.fill(timerX, timerY, timerX + timerBarW, timerY + timerBarH, 0x66FFFFFF);

            int timerColor;
            if (keyProgress < 0.5f) timerColor = 0xFF00FF00;
            else if (keyProgress < 0.75f) timerColor = 0xFFFFFF00;
            else timerColor = 0xFFFF0000;

            int remainW = (int) ((1.0f - keyProgress) * timerBarW);
            g.fill(timerX, timerY, timerX + remainW, timerY + timerBarH, timerColor);
        }

        // Обратный отсчёт
        if (SoulDrainClientState.phase == SoulDrainDuel.Phase.COUNTDOWN) {
            int countNum = (int) Math.ceil(SoulDrainClientState.countdownTimer);
            String countText = countNum > 0 ? String.valueOf(countNum) : "FIGHT!";
            int countColor = countNum > 0 ? 0xFFFFFFFF : COLOR_GOLD;

            float scale = 3.0f + (SoulDrainClientState.countdownTimer % 1.0f);
            g.pose().pushPose();
            g.pose().translate(screenW / 2.0f, screenH / 2.0f - 40, 0);
            g.pose().scale(scale, scale, 1);
            g.drawCenteredString(font, countText, 0, 0, countColor);
            g.pose().popPose();
        }

        // Комбо
        if (SoulDrainClientState.combo >= 3) {
            String comboText = "COMBO x" + SoulDrainClientState.combo;
            float comboScale = 1.0f + Math.min(SoulDrainClientState.combo * 0.08f, 0.8f);

            g.pose().pushPose();
            g.pose().translate(screenW / 2.0f, barY - 30, 0);
            g.pose().scale(comboScale, comboScale, 1);
            g.drawCenteredString(font, comboText, 0, 0, COLOR_COMBO);
            g.pose().popPose();
        }

        // Время
        String timeText = String.format("⏱ %.1fs", SoulDrainClientState.timeRemaining);
        g.drawCenteredString(font, timeText, screenW / 2, barY + barHeight + 8, 0xFFAAAAAA);

        // Плавающий текст
        if (SoulDrainClientState.floatingTextTimer > 0) {
            float alpha = Math.min(1.0f, SoulDrainClientState.floatingTextTimer * 2);
            float yOffset = (1.0f - SoulDrainClientState.floatingTextTimer) * 25;

            int keyScreenX = (int) (SoulDrainClientState.keyX * screenW);
            int keyScreenY = (int) (SoulDrainClientState.keyY * screenH);

            int ftColor = (SoulDrainClientState.floatingTextColor & 0x00FFFFFF) |
                          ((int)(alpha * 255) << 24);

            g.pose().pushPose();
            g.pose().translate(keyScreenX, keyScreenY - 40 - yOffset, 0);
            g.pose().scale(1.4f, 1.4f, 1);
            g.drawCenteredString(font, SoulDrainClientState.floatingText, 0, 0, ftColor);
            g.pose().popPose();
        }

        // Финальная фаза
        if (SoulDrainClientState.phase == SoulDrainDuel.Phase.FINISHING) {
            long tick = System.currentTimeMillis() / 400;
            if (tick % 2 == 0) {
                g.drawCenteredString(font, "§c§l⚡ FINAL STRUGGLE ⚡", screenW / 2, barY - 45, 0xFFFF4444);
            }
        }
    }

    private static void renderQTEKey(GuiGraphics g, Font font, int screenW, int screenH) {
        int size = 48;
        
        // Рандомная позиция на экране!
        int x = (int) (SoulDrainClientState.keyX * screenW) - size / 2;
        int y = (int) (SoulDrainClientState.keyY * screenH) - size / 2;

        float keyProgress = SoulDrainClientState.getKeyTimeProgress();

        int borderColor = 0xFFFFFFFF;
        if (keyProgress > 0.7f) {
            long pulse = System.currentTimeMillis() / 80;
            borderColor = pulse % 2 == 0 ? 0xFFFF0000 : 0xFFFFFF00;
        }

        g.fill(x - 3, y - 3, x + size + 3, y + size + 3, borderColor);
        g.fill(x, y, x + size, y + size, 0xDD222222);

        int keyColor = getKeyColor(SoulDrainClientState.currentKey);
        g.fill(x + 2, y + 2, x + size - 2, y + size - 2, (keyColor & 0x00FFFFFF) | 0x44000000);

        g.pose().pushPose();
        g.pose().translate(x + size / 2.0f, y + size / 2.0f - 6, 0);
        g.pose().scale(2.5f, 2.5f, 1.0f);
        g.drawCenteredString(font, SoulDrainClientState.currentKey.name(), 0, 0, keyColor);
        g.pose().popPose();
    }

    private static int getKeyColor(SoulDrainDuel.QTEKey key) {
        return switch (key) {
            case W -> 0xFF44FF44;
            case A -> 0xFFFF4444;
            case S -> 0xFF4488FF;
            case D -> 0xFFFFFF44;
        };
    }
}
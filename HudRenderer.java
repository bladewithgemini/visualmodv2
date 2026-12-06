package com.example.visualmod;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.font.TextRenderer;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.render.RenderTickCounter;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class HudRenderer {
    private HudRenderer() {}

    public static void render(DrawContext context, RenderTickCounter tickCounter) {
        VisualConfig cfg = VisualConfig.INSTANCE;
        MinecraftClient client = MinecraftClient.getInstance();
        if (!cfg.hudEnabled || client.player == null || client.options.hudHidden) return;
        // Не рисуем поверх нашего меню — оно и так затемняет экран
        if (client.currentScreen instanceof VisualMenuScreen) return;

        TextRenderer font = client.textRenderer;

        List<String> lines = new ArrayList<>();
        if (cfg.watermark) lines.add("Visual Mod");
        if (cfg.fps) lines.add(client.getCurrentFps() + " FPS");
        if (cfg.coords) {
            lines.add(String.format(Locale.ROOT, "XYZ: %.1f / %.1f / %.1f",
                    client.player.getX(), client.player.getY(), client.player.getZ()));
        }
        if (lines.isEmpty()) return;

        context.getMatrices().push();
        context.getMatrices().scale(cfg.scale, cfg.scale, 1.0f);

        int x = 6;
        int y = 6;
        int lineHeight = font.fontHeight + 3;

        int width = 0;
        for (String s : lines) width = Math.max(width, font.getWidth(s));

        // Полупрозрачная подложка
        context.fill(x - 3, y - 3, x + width + 3, y + lines.size() * lineHeight, 0x90000000);
        // Цветная полоска слева
        context.fill(x - 3, y - 3, x - 1, y + lines.size() * lineHeight, rainbowColor(0, cfg));

        for (int i = 0; i < lines.size(); i++) {
            context.drawTextWithShadow(font, lines.get(i), x, y + i * lineHeight, rainbowColor(i * 40, cfg));
        }

        context.getMatrices().pop();
    }

    /** Радужный цвет (или белый, если радуга выключена). */
    private static int rainbowColor(int offsetMs, VisualConfig cfg) {
        if (!cfg.rainbow) return 0xFFFFFFFF;
        float hue = ((System.currentTimeMillis() + offsetMs * 8L) % 4000L) / 4000.0f;
        return 0xFF000000 | (Color.HSBtoRGB(hue, 0.7f, 1.0f) & 0x00FFFFFF);
    }
}

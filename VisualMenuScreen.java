package com.example.visualmod;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.client.gui.widget.SliderWidget;
import net.minecraft.text.Text;

import java.util.function.Consumer;
import java.util.function.Supplier;

public class VisualMenuScreen extends Screen {
    private static final int BTN_W = 200;
    private static final int BTN_H = 20;
    private static final int GAP = 4;

    public VisualMenuScreen() {
        super(Text.literal("Visual Mod"));
    }

    @Override
    protected void init() {
        VisualConfig cfg = VisualConfig.INSTANCE;
        int x = this.width / 2 - BTN_W / 2;
        int y = this.height / 2 - 80;

        addToggle(x, y, "HUD", () -> cfg.hudEnabled, v -> cfg.hudEnabled = v);
        y += BTN_H + GAP;
        addToggle(x, y, "Водяной знак", () -> cfg.watermark, v -> cfg.watermark = v);
        y += BTN_H + GAP;
        addToggle(x, y, "FPS", () -> cfg.fps, v -> cfg.fps = v);
        y += BTN_H + GAP;
        addToggle(x, y, "Координаты", () -> cfg.coords, v -> cfg.coords = v);
        y += BTN_H + GAP;
        addToggle(x, y, "Радужный цвет", () -> cfg.rainbow, v -> cfg.rainbow = v);
        y += BTN_H + GAP;

        addDrawableChild(new ScaleSlider(x, y, BTN_W, BTN_H, cfg));
        y += BTN_H + GAP * 3;

        addDrawableChild(ButtonWidget.builder(Text.literal("Готово"), b -> close())
                .dimensions(x, y, BTN_W, BTN_H)
                .build());
    }

    private void addToggle(int x, int y, String label, Supplier<Boolean> getter, Consumer<Boolean> setter) {
        addDrawableChild(ButtonWidget.builder(toggleText(label, getter.get()), button -> {
            boolean next = !getter.get();
            setter.accept(next);
            button.setMessage(toggleText(label, next));
        }).dimensions(x, y, BTN_W, BTN_H).build());
    }

    private static Text toggleText(String label, boolean value) {
        return Text.literal(label + ": " + (value ? "§aВКЛ" : "§cВЫКЛ"));
    }

    @Override
    public void renderBackground(DrawContext context, int mouseX, int mouseY, float delta) {
        // Простое затемнение без размытия
        context.fill(0, 0, this.width, this.height, 0xA0000000);
    }

    @Override
    public void render(DrawContext context, int mouseX, int mouseY, float delta) {
        super.render(context, mouseX, mouseY, delta);
        context.drawCenteredTextWithShadow(this.textRenderer, this.title, this.width / 2, this.height / 2 - 110, 0xFFFFFFFF);
    }

    @Override
    public void close() {
        VisualConfig.INSTANCE.save();
        super.close();
    }

    private static class ScaleSlider extends SliderWidget {
        private final VisualConfig cfg;

        ScaleSlider(int x, int y, int width, int height, VisualConfig cfg) {
            super(x, y, width, height, Text.empty(), (cfg.scale - 0.5) / 1.5);
            this.cfg = cfg;
            updateMessage();
        }

        @Override
        protected void updateMessage() {
            setMessage(Text.literal(String.format("Масштаб HUD: %.1fx", cfg.scale)));
        }

        @Override
        protected void applyValue() {
            cfg.scale = (float) (0.5 + this.value * 1.5);
        }
    }
}

package com.example.cheat;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class CheatMenuScreen extends Screen {
    public static boolean flightEnabled = false;
    public static boolean showCoords = false;
    public static boolean showTime = false;

    private static final int COL_W = 110;
    private static final int GAP = 8;
    private static final int PANEL_H = 150;
    private static final String[] TITLES = {"Movement", "Render", "Player", "Misc"};

    public CheatMenuScreen() {
        super(Text.literal("Чит-меню"));
    }

    private int startX() {
        int total = TITLES.length * COL_W + (TITLES.length - 1) * GAP;
        return this.width / 2 - total / 2;
    }

    private int colX(int i) {
        return startX() + i * (COL_W + GAP);
    }

    private int top() {
        return this.height / 2 - PANEL_H / 2;
    }

    @Override
    protected void init() {
        // Movement: полёт
        this.addDrawableChild(ButtonWidget.builder(getFlightText(), b -> {
            flightEnabled = !flightEnabled;
            b.setMessage(getFlightText());
        }).dimensions(colX(0) + 5, top() + 25, COL_W - 10, 20).build());

        // Render: время суток
        this.addDrawableChild(ButtonWidget.builder(getTimeText(), b -> {
            showTime = !showTime;
            b.setMessage(getTimeText());
        }).dimensions(colX(1) + 5, top() + 25, COL_W - 10, 20).build());

        // Player: координаты
        this.addDrawableChild(ButtonWidget.builder(getCoordsText(), b -> {
            showCoords = !showCoords;
            b.setMessage(getCoordsText());
        }).dimensions(colX(2) + 5, top() + 25, COL_W - 10, 20).build());

        // Закрыть
        this.addDrawableChild(ButtonWidget.builder(Text.literal("Закрыть"), b -> this.close())
                .dimensions(this.width / 2 - 50, top() + PANEL_H + 10, 100, 20).build());
    }

    private Text getFlightText() {
        return Text.literal("Полёт: " + (flightEnabled ? "ВКЛ" : "ВЫКЛ"));
    }

    private Text getTimeText() {
        return Text.literal("Время: " + (showTime ? "ВКЛ" : "ВЫКЛ"));
    }

    private Text getCoordsText() {
        return Text.literal("Координаты: " + (showCoords ? "ВКЛ" : "ВЫКЛ"));
    }

    @Override
    public boolean shouldPause() {
        return false;
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        // Фон колонок (рисуется первым, чтобы кнопки были поверх)
        for (int i = 0; i < TITLES.length; i++) {
            ctx.fill(colX(i), top(), colX(i) + COL_W, top() + PANEL_H, 0xAA101018);
        }

        super.render(ctx, mouseX, mouseY, delta);

        // Заголовок окна
        ctx.drawCenteredTextWithShadow(this.textRenderer, this.title, this.width / 2, top() - 15, 0xFFFFFF);

        // Названия колонок
        for (int i = 0; i < TITLES.length; i++) {
            ctx.drawCenteredTextWithShadow(this.textRenderer, Text.literal(TITLES[i]),
                    colX(i) + COL_W / 2, top() + 8, 0xFFFFFF);
        }

        MinecraftClient mc = MinecraftClient.getInstance();

        // Вывод координат в колонке Player
        if (showCoords && mc.player != null) {
            String pos = String.format("X: %.1f", mc.player.getX());
            String posY = String.format("Y: %.1f", mc.player.getY());
            String posZ = String.format("Z: %.1f", mc.player.getZ());
            int x = colX(2) + 8;
            ctx.drawTextWithShadow(this.textRenderer, Text.literal(pos), x, top() + 55, 0xFFFFFF);
            ctx.drawTextWithShadow(this.textRenderer, Text.literal(posY), x, top() + 67, 0xFFFFFF);
            ctx.drawTextWithShadow(this.textRenderer, Text.literal(posZ), x, top() + 79, 0xFFFFFF);
        }

        // Вывод времени суток в колонке Render
        if (showTime && mc.world != null) {
            long time = mc.world.getTimeOfDay() % 24000;
            ctx.drawTextWithShadow(this.textRenderer, Text.literal("Тик: " + time),
                    colX(1) + 8, top() + 55, 0xFFFFFF);
        }
    }
}

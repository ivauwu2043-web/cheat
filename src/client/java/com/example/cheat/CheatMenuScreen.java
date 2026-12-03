package com.example.cheat;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.client.gui.widget.ButtonWidget;
import net.minecraft.text.Text;

public class CheatMenuScreen extends Screen {
    public static boolean flightEnabled = false;

    public CheatMenuScreen() {
        super(Text.literal("Чит-меню"));
    }

    @Override
    protected void init() {
        int cx = this.width / 2;
        int y = this.height / 2 - 30;

        this.addDrawableChild(ButtonWidget.builder(getFlightText(), b -> {
            flightEnabled = !flightEnabled;
            b.setMessage(getFlightText());
        }).dimensions(cx - 75, y, 150, 20).build());

        this.addDrawableChild(ButtonWidget.builder(Text.literal("Закрыть"), b -> this.close())
                .dimensions(cx - 75, y + 30, 150, 20).build());
    }

    private Text getFlightText() {
        return Text.literal("Полёт: " + (flightEnabled ? "ВКЛ" : "ВЫКЛ"));
    }

    @Override
    public boolean shouldPause() {
        return false;
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        super.render(ctx, mouseX, mouseY, delta);
        ctx.drawCenteredTextWithShadow(this.textRenderer, this.title, this.width / 2, this.height / 2 - 60, 0xFFFFFF);
    }
}

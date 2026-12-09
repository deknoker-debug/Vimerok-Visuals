package dev.vimerok.visuals;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class ClickGuiScreen extends Screen {

    private static final int PURPLE = 0xFFB99AFF;
    private static final int BACKGROUND = 0xFF211A30;
    private static final int PANEL = 0xFF302541;
    private static final int WHITE = 0xFFFFFFFF;

    public ClickGuiScreen() {
        super(Text.literal("Vimerok Visuals"));
    }

    @Override
    public void render(
            DrawContext context,
            int mouseX,
            int mouseY,
            float delta
    ) {
        context.fill(0, 0, width, height, 0x99000000);

        int x = width / 2 - 190;
        int y = height / 2 - 110;

        // Основное окно
        context.fill(x, y, x + 380, y + 220, BACKGROUND);

        // Верхняя полоса
        context.fill(x, y, x + 380, y + 3, PURPLE);

        // Заголовок
        context.drawText(
                textRenderer,
                "Vimerok Visuals",
                x + 15,
                y + 15,
                WHITE,
                false
        );

        context.drawText(
                textRenderer,
                "SOFT PURPLE EDITION",
                x + 15,
                y + 32,
                PURPLE,
                false
        );

        // Категории
        String[] categories = {
                "Combat",
                "Movement",
                "Render",
                "Misc"
        };

        int categoryX = x + 15;

        for (String category : categories) {
            context.fill(
                    categoryX,
                    y + 65,
                    categoryX + 82,
                    y + 91,
                    PANEL
            );

            context.drawCenteredTextWithShadow(
                    textRenderer,
                    category,
                    categoryX + 41,
                    y + 74,
                    WHITE
            );

            categoryX += 88;
        }

        context.drawCenteredTextWithShadow(
                textRenderer,
                "Welcome to Vimerok!",
                width / 2,
                y + 145,
                PURPLE
        );

        context.drawCenteredTextWithShadow(
                textRenderer,
                "ClickGUI Preview",
                width / 2,
                y + 165,
                WHITE
        );

        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}

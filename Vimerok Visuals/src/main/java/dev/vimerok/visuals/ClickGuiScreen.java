
package dev.vimerok.visuals;

import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class ClickGuiScreen extends Screen {

    private static final int PURPLE = 0xFFB99AFF;
    private static final int BACKGROUND = 0xFF211A30;
    private static final int PANEL = 0xFF302541;
    private static final int WHITE = 0xFFFFFFFF;
    private static final int GREEN = 0xFF9BE6BD;
    private static final int RED = 0xFFE69BAE;

    private Module.Category selectedCategory =
            Module.Category.RENDER;

    private int panelX;
    private int panelY;

    public ClickGuiScreen() {
        super(Text.literal("Vimerok Visuals"));
    }

    @Override
    protected void init() {
        panelX = width / 2 - 190;
        panelY = height / 2 - 110;
    }

    @Override
    public void render(
            DrawContext context,
            int mouseX,
            int mouseY,
            float delta
    ) {
        context.fill(0, 0, width, height, 0x99000000);

        int x = panelX;
        int y = panelY;

        context.fill(x, y, x + 380, y + 220, BACKGROUND);
        context.fill(x, y, x + 380, y + 3, PURPLE);

        context.drawText(
                textRenderer,
                "Vimerok Visuals",
                x + 15, y + 15,
                WHITE, false
        );

        context.drawText(
                textRenderer,
                "SOFT PURPLE EDITION",
                x + 15, y + 32,
                PURPLE, false
        );

        Module.Category[] categories = Module.Category.values();

        int categoryX = x + 15;

        for (Module.Category category : categories) {

            int color = selectedCategory == category
                    ? PURPLE : PANEL;

            context.fill(
                    categoryX, y + 60,
                    categoryX + 82, y + 86,
                    color
            );

            context.drawCenteredTextWithShadow(
                    textRenderer,
                    category.name(),
                    categoryX + 41,
                    y + 69,
                    WHITE
            );

            categoryX += 88;
        }

        int moduleY = y + 105;

        for (Module module :
                ModuleManager.getModules(selectedCategory)) {

            int color = module.isEnabled() ? GREEN : RED;

            context.fill(
                    x + 15, moduleY,
                    x + 365, moduleY + 22,
                    PANEL
            );

            context.drawText(
                    textRenderer,
                    module.getName(),
                    x + 25, moduleY + 7,
                    WHITE, false
            );

            context.drawText(
                    textRenderer,
                    module.isEnabled() ? "ON" : "OFF",
                    x + 330, moduleY + 7,
                    color, false
            );

            moduleY += 27;
        }

        super.render(context, mouseX, mouseY, delta);
    }

    @Override
    public boolean mouseClicked(
            double mouseX,
            double mouseY,
            int button
    ) {
        if (button != 0) {
            return super.mouseClicked(mouseX, mouseY, button);
        }

        int x = panelX;
        int y = panelY;

        // Выбор категории
        Module.Category[] categories = Module.Category.values();
        int categoryX = x + 15;

        for (Module.Category category : categories) {

            if (mouseX >= categoryX
                    && mouseX <= categoryX + 82
                    && mouseY >= y + 60
                    && mouseY <= y + 86) {

                selectedCategory = category;
                return true;
            }

            categoryX += 88;
        }

        // Переключение модулей
        int moduleY = y + 105;

        for (Module module :
                ModuleManager.getModules(selectedCategory)) {

            if (mouseX >= x + 15
                    && mouseX <= x + 365
                    && mouseY >= moduleY
                    && mouseY <= moduleY + 22) {

                module.toggle();
                ConfigManager.save();
                return true;
            }

            moduleY += 27;
        }

        return super.mouseClicked(mouseX, mouseY, button);
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}

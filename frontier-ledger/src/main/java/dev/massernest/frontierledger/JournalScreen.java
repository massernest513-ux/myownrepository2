package dev.massernest.frontierledger;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public final class JournalScreen extends Screen {
    private int selectedChapter = 0;

    public JournalScreen() {
        super(Component.translatable("screen.frontierledger.title"));
    }

    @Override
    protected void init() {
        int left = (this.width - 300) / 2;
        int top = (this.height - 190) / 2;
        addRenderableWidget(Button.builder(Component.literal("Previous chapter"), b -> selectedChapter = Math.max(0, selectedChapter - 1))
                .bounds(left, top + 150, 145, 20).build());
        addRenderableWidget(Button.builder(Component.literal("Next chapter"), b -> selectedChapter = Math.min(2, selectedChapter + 1))
                .bounds(left + 155, top + 150, 145, 20).build());
        addRenderableWidget(Button.builder(Component.translatable("gui.back"), b -> onClose())
                .bounds(left + 100, top + 175, 100, 20).build());
    }

    @Override
    public void render(GuiGraphics graphics, int mouseX, int mouseY, float partialTick) {
        // Blur/dim the world first. Draw the journal UI afterward so it remains crisp.
        renderBackground(graphics, mouseX, mouseY, partialTick);

        int left = (this.width - 300) / 2;
        int top = (this.height - 190) / 2;
        graphics.fill(left, top, left + 300, top + 145, 0xEE18232B);
        graphics.renderOutline(left, top, 300, 145, 0xFFB88A4A);
        graphics.drawCenteredString(font, title, this.width / 2, top + 12, 0xFFFFD58A);
        graphics.drawString(font, "Chapter " + (selectedChapter + 1) + ": " + chapterName(), left + 14, top + 35, 0xFFFFFFFF);
        graphics.drawString(font, "A field journal for your frontier adventures.", left + 14, top + 55, 0xFFCED8DD);
        graphics.drawString(font, "Available contracts", left + 14, top + 82, 0xFFFFD58A);
        graphics.drawString(font, questLineOne(), left + 14, top + 99, 0xFFFFFFFF);
        graphics.drawString(font, questLineTwo(), left + 14, top + 116, 0xFFCED8DD);
        super.render(graphics, mouseX, mouseY, partialTick);
    }

    private String chapterName() {
        return switch (selectedChapter) {
            case 0 -> "A New Beginning";
            case 1 -> "Mechanical Curiosity";
            default -> "Beyond the Workshop";
        };
    }

    private String questLineOne() {
        return switch (selectedChapter) {
            case 0 -> "[ ] Gather supplies and make a field camp";
            case 1 -> "[ ] Build a basic Create mechanical contraption";
            default -> "[ ] Record a discovery from a distant structure";
        };
    }

    private String questLineTwo() {
        return switch (selectedChapter) {
            case 0 -> "Reward: 5 frontier marks";
            case 1 -> "Reward: 12 frontier marks";
            default -> "Reward: 20 frontier marks";
        };
    }

    @Override
    public boolean isPauseScreen() { return false; }
}

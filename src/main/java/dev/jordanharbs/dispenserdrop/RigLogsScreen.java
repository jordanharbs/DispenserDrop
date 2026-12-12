
package dev.jordanharbs.dispenserdrop;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.time.LocalTime;
import java.util.ArrayList;
import java.util.List;

public final class RigLogsScreen extends Screen {

    private static final List<String> LOGS = new ArrayList<>();

    public RigLogsScreen() {
        super(Component.literal("DispenserDrop Rig Logs"));
    }

    public static synchronized void addLog(String message) {
        LOGS.add(0, "[" + LocalTime.now().withNano(0) + "] " + message);

        while (LOGS.size() > 30) {
            LOGS.remove(LOGS.size() - 1);
        }
    }

    @Override
    public void extractRenderState(
            GuiGraphicsExtractor graphics,
            int mouseX,
            int mouseY,
            float delta
    ) {
        this.extractBackground(graphics, mouseX, mouseY, delta);

        int left = this.width / 2 - 155;
        int top = this.height / 2 - 115;

        graphics.fill(left, top, left + 310, top + 230, 0xE8101420);

        graphics.centeredText(
                this.font,
                this.title,
                this.width / 2,
                top + 12,
                0xFFFFFF
        );

        graphics.text(
                this.font,
                "K cycles 10% -> 100% -> OFF",
                left + 12,
                top + 34,
                0xAFCBFF
        );

        graphics.text(
                this.font,
                "Recent local rig changes:",
                left + 12,
                top + 54,
                0xFFFFFF
        );

        List<String> copy;

        synchronized (RigLogsScreen.class) {
            copy = List.copyOf(LOGS);
        }

        int y = top + 74;

        for (String line : copy) {
            if (y > top + 200) {
                break;
            }

            graphics.text(
                    this.font,
                    line,
                    left + 12,
                    y,
                    0xD8E1F0
            );

            y += 12;
        }

        graphics.centeredText(
                this.font,
                "Press ESC to close",
                this.width / 2,
                top + 212,
                0xA0A0A0
        );

        super.extractRenderState(graphics, mouseX, mouseY, delta);
    }

    @Override
    public boolean isPauseScreen() {
        return false;
    }
}

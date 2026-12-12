
package dev.jordanharbs.dispenserdrop;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public final class DispenserDropClient implements ClientModInitializer {

    private static final KeyMapping.Category CATEGORY =
            KeyMapping.Category.register(
                    Identifier.fromNamespaceAndPath(
                            DispenserDrop.MOD_ID,
                            "controls"
                    )
            );

    private static final KeyMapping CYCLE_RIG =
            KeyMappingHelper.registerKeyMapping(
                    new KeyMapping(
                            "key.dispenserdrop.toggle_rig",
                            InputConstants.Type.KEYBOARD,
                            InputConstants.KEY_K,
                            CATEGORY
                    )
            );

    private static final KeyMapping OPEN_LOGS =
            KeyMappingHelper.registerKeyMapping(
                    new KeyMapping(
                            "key.dispenserdrop.open_logs",
                            InputConstants.Type.KEYBOARD,
                            InputConstants.KEY_SEMICOLON,
                            CATEGORY
                    )
            );

    private static int nextChance = 0;

    @Override
    public void onInitializeClient() {

        ClientTickEvents.END_CLIENT_TICK.register(client -> {

            while (CYCLE_RIG.consumeClick()) {

                if (client.player == null || client.getConnection() == null) {
                    continue;
                }

                nextChance = nextChance >= 100
                        ? 0
                        : nextChance + 10;

                client.player.connection.sendCommand(
                        "dispenserdrop chance " + nextChance
                );

                String message = nextChance == 0
                        ? "Rig Mode OFF"
                        : "Rig chance: " + nextChance + "%";

                RigLogsScreen.addLog(message);

                client.player.sendSystemMessage(
                        Component.literal("DispenserDrop | " + message)
                );
            }

            while (OPEN_LOGS.consumeClick()) {

                if (client.player != null) {
                    client.gui.setScreen(new RigLogsScreen());
                }
            }
        });
    }
}

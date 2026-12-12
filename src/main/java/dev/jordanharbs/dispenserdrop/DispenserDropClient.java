package dev.jordanharbs.dispenserdrop;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.minecraft.client.KeyMapping;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;

public final class DispenserDropClient implements ClientModInitializer {
    private static final KeyMapping.Category CATEGORY = KeyMapping.Category.register(
            Identifier.fromNamespaceAndPath(DispenserDrop.MOD_ID, "controls")
    );

    private static final KeyMapping TOGGLE_RIG = KeyMappingHelper.registerKeyMapping(
            new KeyMapping(
                    "key.dispenserdrop.toggle_rig",
                    InputConstants.Type.KEYBOARD,
                    InputConstants.KEY_K,
                    CATEGORY
            )
    );

    @Override
    public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (TOGGLE_RIG.consumeClick()) {
                if (client.player == null || client.getConnection() == null) {
                    continue;
                }

                // Send the existing server command without opening chat or showing typed text.
                client.player.connection.sendCommand("dispenserdrop rig");
            }
        });
    }
}

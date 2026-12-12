package dev.jordanharbs.dispenserdrop;

import com.mojang.brigadier.arguments.IntegerArgumentType;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.Commands;

public final class DispenserDrop implements ModInitializer {
    public static final String MOD_ID = "dispenserdrop";
    private static volatile int rigChance = 0;

    @Override
    public void onInitialize() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
            dispatcher.register(Commands.literal("dispenserdrop")
                .then(Commands.literal("chance")
                    .then(Commands.argument("percent", IntegerArgumentType.integer(0, 100))
                        .executes(context -> {
                            rigChance = IntegerArgumentType.getInteger(context, "percent");
                            return 1;
                        })))
                .then(Commands.literal("rig").executes(context -> {
                    rigChance = rigChance == 0 ? 50 : 0;
                    return 1;
                }))
            )
        );
    }

    public static int getRigChance() {
        return rigChance;
    }

    public static boolean isRigModeEnabled() {
        return rigChance > 0;
    }
}

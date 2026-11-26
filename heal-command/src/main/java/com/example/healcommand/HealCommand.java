package com.example.healcommand;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.server.command.CommandManager;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

/** Adds /heal: full health, full hunger, and puts out fire. */
public class HealCommand implements ModInitializer {
    @Override
    public void onInitialize() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) ->
                dispatcher.register(CommandManager.literal("heal").executes(ctx -> {
                    ServerPlayerEntity player = ctx.getSource().getPlayerOrThrow();
                    player.setHealth(player.getMaxHealth());
                    player.getHungerManager().setFoodLevel(20);
                    player.getHungerManager().setSaturationLevel(20.0f);
                    player.extinguish();
                    ctx.getSource().sendFeedback(
                            () -> Text.literal("You have been healed!").formatted(Formatting.GREEN), false);
                    return 1;
                })));
    }
}

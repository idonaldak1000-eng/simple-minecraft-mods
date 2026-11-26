package com.example.starterkit;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.server.network.ServerPlayerEntity;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

/** Gives each player a starter kit the first time they join a world. */
public class StarterKit implements ModInitializer {
    // Saved on the player, so the kit is only given once per world.
    private static final String RECEIVED_TAG = "starterkit_received";

    @Override
    public void onInitialize() {
        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
            ServerPlayerEntity player = handler.getPlayer();
            if (player.getCommandTags().contains(RECEIVED_TAG)) return;
            player.addCommandTag(RECEIVED_TAG);

            give(player, new ItemStack(Items.STONE_SWORD));
            give(player, new ItemStack(Items.STONE_PICKAXE));
            give(player, new ItemStack(Items.STONE_AXE));
            give(player, new ItemStack(Items.BREAD, 16));
            give(player, new ItemStack(Items.TORCH, 32));
            give(player, new ItemStack(Items.OAK_LOG, 16));
            give(player, new ItemStack(Items.RED_BED));

            player.sendMessage(Text.literal("Here is your starter kit. Good luck!").formatted(Formatting.GOLD));
        });
    }

    private static void give(ServerPlayerEntity player, ItemStack stack) {
        if (!player.getInventory().insertStack(stack)) {
            player.dropItem(stack, false); // inventory full: drop it at their feet
        }
    }
}

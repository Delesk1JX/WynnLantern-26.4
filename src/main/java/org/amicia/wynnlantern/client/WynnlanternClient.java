package org.amicia.wynnlantern.client;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

public class WynnlanternClient implements ClientModInitializer {

    private static final KeyMapping.Category CATEGORY = KeyMapping.Category.register(
            Identifier.fromNamespaceAndPath("wynnlantern", "wynnlantern")
    );

    private static KeyMapping lanternKeyMapping;
    private static KeyMapping torchKeyMapping;

    private boolean isLanternEquipped = false;
    private boolean isTorchEquipped = false;

    @Override
    public void onInitializeClient() {
        // Keybindings
        lanternKeyMapping = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.wynnlantern.lantern",
                InputConstants.Type.KEYBOARD,
                InputConstants.KEY_L,
                CATEGORY
        ));

        torchKeyMapping = KeyMappingHelper.registerKeyMapping(new KeyMapping(
                "key.wynnlantern.torch",
                InputConstants.Type.KEYBOARD,
                InputConstants.UNKNOWN.getValue(),
                CATEGORY
        ));

        // Tick event for key presses
        ClientTickEvents.END_CLIENT_TICK.register(this::handleKeyPresses);

        // Block placement interception
        UseBlockCallback.EVENT.register((player, world, hand, hitResult) -> {
            if (hand == InteractionHand.OFF_HAND && (isLanternEquipped || isTorchEquipped)) {
                return InteractionResult.FAIL;
            }
            return InteractionResult.PASS;
        });

        // Item use interception
        UseItemCallback.EVENT.register((player, world, hand) -> {
            if (hand == InteractionHand.OFF_HAND && (isLanternEquipped || isTorchEquipped)) {
                return InteractionResult.FAIL;
            }
            return InteractionResult.PASS;
        });
    }

    private void handleKeyPresses(Minecraft client) {
        if (client.player == null) return;

        if (lanternKeyMapping.consumeClick()) toggleLantern(client);
        if (torchKeyMapping.consumeClick()) toggleTorch(client);

        protectOffhand(client);
    }

    private void toggleLantern(Minecraft client) {
        if (isLanternEquipped) {
            client.player.setItemInHand(InteractionHand.OFF_HAND, ItemStack.EMPTY);
            isLanternEquipped = false;
        } else {
            if (isTorchEquipped) {
                client.player.setItemInHand(InteractionHand.OFF_HAND, ItemStack.EMPTY);
                isTorchEquipped = false;
            }
            client.player.setItemInHand(InteractionHand.OFF_HAND, Items.LANTERN.getDefaultInstance());
            isLanternEquipped = true;
        }
    }

    private void toggleTorch(Minecraft client) {
        if (isTorchEquipped) {
            client.player.setItemInHand(InteractionHand.OFF_HAND, ItemStack.EMPTY);
            isTorchEquipped = false;
        } else {
            if (isLanternEquipped) {
                client.player.setItemInHand(InteractionHand.OFF_HAND, ItemStack.EMPTY);
                isLanternEquipped = false;
            }
            client.player.setItemInHand(InteractionHand.OFF_HAND, Items.TORCH.getDefaultInstance());
            isTorchEquipped = true;
        }
    }

    private void protectOffhand(Minecraft client) {
        ItemStack offhand = client.player.getOffhandItem();

        if (isLanternEquipped && offhand.getItem() != Items.LANTERN) {
            client.player.setItemInHand(InteractionHand.OFF_HAND, Items.LANTERN.getDefaultInstance());
        } else if (isTorchEquipped && offhand.getItem() != Items.TORCH) {
            client.player.setItemInHand(InteractionHand.OFF_HAND, Items.TORCH.getDefaultInstance());
        }
    }
}

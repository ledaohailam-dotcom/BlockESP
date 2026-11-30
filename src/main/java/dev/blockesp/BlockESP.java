package dev.blockesp;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.registry.Registries;
import net.minecraft.util.Identifier;
import org.lwjgl.glfw.GLFW;

import java.util.LinkedHashSet;
import java.util.Set;

public final class BlockESP implements ClientModInitializer {
    public static final Set<Identifier> SELECTED_BLOCKS = new LinkedHashSet<>();

    public static boolean enabled = true;
    public static int range = 64;
    public static int color = 0xFF55FFFF;

    @Override
    public void onInitializeClient() {
        SELECTED_BLOCKS.add(Registries.BLOCK.getId(Blocks.CHEST));
        SELECTED_BLOCKS.add(Registries.BLOCK.getId(Blocks.BARREL));
        SELECTED_BLOCKS.add(Registries.BLOCK.getId(Blocks.TRAPPED_CHEST));
        SELECTED_BLOCKS.add(Registries.BLOCK.getId(Blocks.ENDER_CHEST));

        KeyBinding toggleKey = KeyBindingHelper.registerKeyBinding(
            new KeyBinding(
                "key.blockesp.toggle",
                GLFW.GLFW_KEY_K,
                KeyBinding.Category.MISC
            )
        );

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (toggleKey.wasPressed()) {
                enabled = !enabled;
            }
        });

        BlockESPRenderer.register();
    }

    public static boolean isSelected(Block block) {
        return SELECTED_BLOCKS.contains(Registries.BLOCK.getId(block));
    }
}

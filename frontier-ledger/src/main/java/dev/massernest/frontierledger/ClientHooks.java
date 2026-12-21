package dev.massernest.frontierledger;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import org.lwjgl.glfw.GLFW;

@EventBusSubscriber(modid = FrontierLedger.MOD_ID, value = Dist.CLIENT)
public final class ClientHooks {
    private static final KeyMapping OPEN_JOURNAL = new KeyMapping(
            "key.frontierledger.open_journal", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_J,
            "key.categories.frontierledger");

    private ClientHooks() {}

    public static void registerKeyMappings(RegisterKeyMappingsEvent event) {
        event.register(OPEN_JOURNAL);
    }

    public static void onClientTick(ClientTickEvent.Post event) {
        Minecraft minecraft = Minecraft.getInstance();
        while (OPEN_JOURNAL.consumeClick()) {
            if (minecraft.player != null && minecraft.screen == null) {
                minecraft.setScreen(new JournalScreen());
            }
        }
    }
}

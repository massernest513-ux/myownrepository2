package dev.massernest.frontierledger;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;

@Mod(FrontierLedger.MOD_ID)
public final class FrontierLedger {
    public static final String MOD_ID = "frontierledger";

    public FrontierLedger(IEventBus modBus) {
        modBus.addListener(ClientHooks::registerKeyMappings);
        NeoForge.EVENT_BUS.addListener(ClientHooks::onClientTick);
    }
}

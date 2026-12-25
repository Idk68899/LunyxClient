package dev.lunyx.client;

import dev.lunyx.client.event.EventBus;
import dev.lunyx.client.managers.ModuleManager;
import dev.lunyx.client.managers.ConfigManager;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.Minecraft;

public class LunyxClient implements ClientModInitializer {

    public static final String NAME = "Lunyx";
    public static final String VERSION = "1.0.0";

    private static LunyxClient INSTANCE;
    private final EventBus eventBus = new EventBus();
    private final ModuleManager moduleManager = new ModuleManager();
    private final ConfigManager configManager = new ConfigManager();

    @Override
    public void onInitializeClient() {
        INSTANCE = this;
        moduleManager.init();
        configManager.load();
        System.out.println("[" + NAME + "] initialized for 26.2");
    }

    public static LunyxClient get() { return INSTANCE; }
    public EventBus getEventBus() { return eventBus; }
    public ModuleManager getModuleManager() { return moduleManager; }
    public ConfigManager getConfigManager() { return configManager; }
    public static Minecraft mc() { return Minecraft.getInstance(); }
}

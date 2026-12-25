package dev.lunyx.client.module;

import dev.lunyx.client.LunyxClient;
import dev.lunyx.client.setting.Setting;
import dev.lunyx.client.setting.impl.BindSetting;
import dev.lunyx.client.setting.impl.BooleanSetting;

import java.util.ArrayList;
import java.util.List;

public abstract class Module {

    private final String name;
    private final String description;
    private final Category category;
    private final List<Setting<?>> settings = new ArrayList<>();

    private final BooleanSetting enabled = new BooleanSetting("Enabled", false);
    private final BindSetting keybind = new BindSetting("Bind", -1);

    public Module(String name, Category category, String description) {
        this.name = name;
        this.category = category;
        this.description = description;
        settings.add(enabled);
        settings.add(keybind);
    }

    protected void addSetting(Setting<?> setting) { settings.add(setting); }

    public void toggle() { setEnabled(!isEnabled()); }

    public void setEnabled(boolean value) {
        if (enabled.get() == value) return;
        enabled.set(value);
        if (value) {
            onEnable();
            LunyxClient.get().getEventBus().subscribe(this);
        } else {
            onDisable();
            LunyxClient.get().getEventBus().unsubscribe(this);
        }
    }

    public boolean isEnabled() { return enabled.get(); }
    public void onEnable() {}
    public void onDisable() {}
    public void onTick() {}
    public void onRender() {}

    public String getName() { return name; }
    public String getDescription() { return description; }
    public Category getCategory() { return category; }
    public List<Setting<?>> getSettings() { return settings; }
    public BooleanSetting getEnabledSetting() { return enabled; }
    public BindSetting getKeybind() { return keybind; }
    public int getKey() { return keybind.get(); }
}

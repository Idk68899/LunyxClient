package dev.lunyx.client.setting.impl;

import dev.lunyx.client.setting.Setting;

import java.util.Arrays;
import java.util.List;

public class ModeSetting extends Setting<String> {

    private final List<String> modes;

    public ModeSetting(String name, String defaultMode, String... modes) {
        super(name, defaultMode);
        this.modes = Arrays.asList(modes);
        if (!this.modes.contains(defaultMode)) {
            this.value = this.modes.get(0);
        }
    }

    public void cycle() {
        int idx = modes.indexOf(value);
        set(modes.get((idx + 1) % modes.size()));
    }

    public List<String> getModes() { return modes; }
    public boolean is(String mode) { return value.equalsIgnoreCase(mode); }
}

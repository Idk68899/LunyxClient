package dev.lunyx.client.setting;

public abstract class Setting<T> {

    private final String name;
    private String description = "";
    protected T value;

    public Setting(String name, T defaultValue) {
        this.name = name;
        this.value = defaultValue;
    }

    public Setting<T> description(String desc) {
        this.description = desc;
        return this;
    }

    public String getName() { return name; }
    public String getDescription() { return description; }
    public T get() { return value; }
    public void set(T value) { this.value = value; }
}

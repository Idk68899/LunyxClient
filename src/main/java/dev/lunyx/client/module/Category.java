package dev.lunyx.client.module;

public enum Category {
    Combat("Combat"),
    Kit("Kit"),
    Movement("Movement"),
    Misc("Misc"),
    Visual("Visual");

    private final String displayName;
    Category(String displayName) { this.displayName = displayName; }
    public String getDisplayName() { return displayName; }
}

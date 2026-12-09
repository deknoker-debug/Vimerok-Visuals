
package dev.vimerok.visuals;

public class Module {

    private final String name;
    private final Category category;
    private boolean enabled;

    public Module(String name, Category category) {
        this.name = name;
        this.category = category;

        this.enabled = ConfigManager.getBoolean(
                "Modules." + name,
                false
        );
    }

    public String getName() {
        return name;
    }

    public Category getCategory() {
        return category;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public void setEnabled(boolean enabled) {
        if (this.enabled == enabled) {
            return;
        }

        this.enabled = enabled;

        if (enabled) {
            onEnable();
        } else {
            onDisable();
        }

        ConfigManager.set(
                "Modules." + name,
                String.valueOf(enabled)
        );
    }

    public void toggle() {
        setEnabled(!enabled);
    }

    protected void onEnable() {
        System.out.println(
                "[Vimerok] " + name + " enabled"
        );
    }

    protected void onDisable() {
        System.out.println(
                "[Vimerok] " + name + " disabled"
        );
    }

    public enum Category {
        COMBAT,
        MOVEMENT,
        RENDER,
        MISC
    }
}

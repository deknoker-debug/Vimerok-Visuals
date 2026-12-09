package dev.vimerok.visuals;

import java.util.ArrayList;
import java.util.List;

public class ModuleManager {

    private static final List<Module> modules = new ArrayList<>();

    public static void init() {
        modules.clear();

        // Combat
        modules.add(new Module("TargetESP", Module.Category.COMBAT));

        // Movement
        modules.add(new Module("Sprint", Module.Category.MOVEMENT));
        modules.add(new Module("SafeWalk", Module.Category.MOVEMENT));

        // Render
        modules.add(new Module("FullBright", Module.Category.RENDER));
        modules.add(new Module("CustomCrosshair", Module.Category.RENDER));

        // Misc
        modules.add(new Module("Notifications", Module.Category.MISC));
    }

    public static List<Module> getModules() {
        return modules;
    }

    public static List<Module> getModules(Module.Category category) {
        List<Module> result = new ArrayList<>();

        for (Module module : modules) {
            if (module.getCategory() == category) {
                result.add(module);
            }
        }

        return result;
    }

    public static Module getModule(String name) {
        for (Module module : modules) {
            if (module.getName().equalsIgnoreCase(name)) {
                return module;
            }
        }

        return null;
    }
}

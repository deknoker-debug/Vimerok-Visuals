
package dev.vimerok.visuals;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.LinkedHashMap;
import java.util.Map;

public class ConfigManager {

    private static final Path CONFIG_DIR =
            Path.of("config", "Vimerok Visuals");

    private static final Path MAIN_CONFIG =
            CONFIG_DIR.resolve("Vimerok.cfg");

    private static final Path MODULE_CONFIG =
            CONFIG_DIR.resolve("Modules.cfg");

    private static final Map<String, String> settings =
            new LinkedHashMap<>();

    public static void init() {
        try {
            Files.createDirectories(CONFIG_DIR);

            createIfMissing(MAIN_CONFIG);
            createIfMissing(MODULE_CONFIG);

            settings.clear();

            load(MAIN_CONFIG, "Vimerok");
            load(MODULE_CONFIG, "Modules");

            System.out.println("[Vimerok] Configs loaded!");

        } catch (IOException e) {
            System.err.println("[Vimerok] Config error: " + e.getMessage());
        }
    }

    private static void createIfMissing(Path path) throws IOException {
        if (!Files.exists(path)) {
            Files.createFile(path);
        }
    }

    private static void load(Path path, String prefix) throws IOException {
        String section = "";

        for (String line : Files.readAllLines(path)) {
            line = line.trim();

            if (line.isEmpty() || line.startsWith(";")
                    || line.startsWith("#")) {
                continue;
            }

            if (line.startsWith("[") && line.endsWith("]")) {
                section = line.substring(1, line.length() - 1);
                continue;
            }

            int separator = line.indexOf('=');

            if (separator > 0) {
                String key = line.substring(0, separator).trim();
                String value = line.substring(separator + 1).trim();

                settings.put(prefix + "." + section + "." + key, value);
            }
        }
    }

    public static String get(String key, String fallback) {
        return settings.getOrDefault(key, fallback);
    }

    public static boolean getBoolean(String key, boolean fallback) {
        return Boolean.parseBoolean(
                get(key, String.valueOf(fallback))
        );
    }

    public static void set(String key, String value) {
        settings.put(key, value);
    }

    public static void save() {
        saveFile(MAIN_CONFIG, "Vimerok.");
        saveFile(MODULE_CONFIG, "Modules.");
    }

    private static void saveFile(Path path, String prefix) {
        StringBuilder output = new StringBuilder();

        String currentSection = "";

        for (Map.Entry<String, String> entry : settings.entrySet()) {
            if (!entry.getKey().startsWith(prefix)) {
                continue;
            }

            String remaining = entry.getKey().substring(prefix.length());
            String[] parts = remaining.split("\\.", 2);

            if (parts.length != 2) continue;

            String section = parts[0];

            if (!section.equals(currentSection)) {
                currentSection = section;
                output.append("\n[").append(section).append("]\n");
            }

            output.append(parts[1])
                    .append("=")
                    .append(entry.getValue())
                    .append("\n");
        }

        try {
            Files.writeString(path, output.toString());
        } catch (IOException e) {
            System.err.println("[Vimerok] Save error: " + e.getMessage());
        }
    }
}

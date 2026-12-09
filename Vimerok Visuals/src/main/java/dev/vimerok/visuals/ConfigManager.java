package dev.vimerok.visuals;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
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

            load(MAIN_CONFIG);
            load(MODULE_CONFIG);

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

    public static void load(Path path) throws IOException {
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

                settings.put(section + "." + key, value);
            }
        }
    }

    public static String get(String key, String fallback) {
        return settings.getOrDefault(key, fallback);
    }

    public static boolean getBoolean(String key, boolean fallback) {
        return Boolean.parseBoolean(get(key, String.valueOf(fallback)));
    }

    public static void set(String key, String value) {
        settings.put(key, value);
    }

    public static void save() {
        try {
            StringBuilder output = new StringBuilder();
            String currentSection = "";

            for (Map.Entry<String, String> entry : settings.entrySet()) {
                String[] parts = entry.getKey().split("\\.", 2);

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

            Files.writeString(
                    MAIN_CONFIG,
                    output.toString(),
                    StandardOpenOption.CREATE,
                    StandardOpenOption.TRUNCATE_EXISTING
            );

            System.out.println("[Vimerok] Config saved!");
        } catch (IOException e) {
            System.err.println("[Vimerok] Save error: " + e.getMessage());
        }
    }
                                         }

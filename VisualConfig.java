package com.example.visualmod;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

/** Настройки мода. Хранятся в config/visualmod.json. */
public class VisualConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path FILE = FabricLoader.getInstance().getConfigDir().resolve("visualmod.json");

    public static VisualConfig INSTANCE = load();

    public boolean hudEnabled = true;
    public boolean watermark = true;
    public boolean fps = true;
    public boolean coords = true;
    public boolean rainbow = true;
    public float scale = 1.0f; // 0.5 .. 2.0

    public static VisualConfig load() {
        try {
            if (Files.exists(FILE)) {
                VisualConfig cfg = GSON.fromJson(Files.readString(FILE), VisualConfig.class);
                if (cfg != null) return cfg;
            }
        } catch (Exception e) {
            VisualMod.LOGGER.warn("Не удалось прочитать конфиг, используются значения по умолчанию", e);
        }
        return new VisualConfig();
    }

    public void save() {
        try {
            Files.writeString(FILE, GSON.toJson(this));
        } catch (IOException e) {
            VisualMod.LOGGER.warn("Не удалось сохранить конфиг", e);
        }
    }
}

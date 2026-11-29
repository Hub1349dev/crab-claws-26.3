package dev.foxgirl.crabclaws;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;
import dev.foxgirl.crabclaws.platform.Services;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class CrabclawsConfig {
    public double clawExtraReachAmount = 3.0;
    public boolean shouldSpawnClawsInRuins = true;
    public int probabilityOfClawsInRuins = 7;

    private static final CrabclawsConfig CONFIG = loadConfig();

    private static CrabclawsConfig loadConfig() {
        Logger logger = LogManager.getLogger();
        Gson gson = new GsonBuilder().serializeNulls().setPrettyPrinting().create();

        Path configPath = Services.PLATFORM.getConfigFolder().resolve("crabclaws.json");
        Path tempPath = Services.PLATFORM.getConfigFolder().resolve("crabclaws.json.tmp");

        try {
            return gson.fromJson(Files.newBufferedReader(configPath), CrabclawsConfig.class);
        } catch (NoSuchFileException e) {
            logger.warn("Config file not found, will be created");
        } catch (JsonParseException e) {
            logger.error("Failed to parse config file", e);
        } catch (Exception e) {
            logger.error("Failed to load config file", e);
        }

        CrabclawsConfig config = new CrabclawsConfig();
        try {
            Files.writeString(tempPath, gson.toJson(config, CrabclawsConfig.class));
            Files.move(tempPath, configPath, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
        } catch (Exception e) {
            logger.error("Failed to save new config file", e);
        }
        return config;
    }

    public static CrabclawsConfig getConfig() {
        return CONFIG;
    }
}

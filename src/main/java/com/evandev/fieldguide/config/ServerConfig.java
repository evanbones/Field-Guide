package com.evandev.fieldguide.config;

import com.evandev.fieldguide.Constants;
import com.evandev.fieldguide.entry.EntryResolver;
import com.evandev.fieldguide.platform.Services;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.minecraft.resources.ResourceLocation;
import org.jetbrains.annotations.Nullable;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ServerConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final File CONFIG_FILE = Services.PLATFORM.getConfigDirectory().resolve("fieldguide-server.json").toFile();

    private static ServerConfig INSTANCE;
    private static ServerConfig SYNCED_INSTANCE;

    public boolean disableScanning = false;
    public boolean disableLootDisplay = false;
    public boolean disableBiomeDisplay = false;
    public boolean disableEditingDescriptions = false;
    public boolean disableEditingNames = false;
    public boolean disableVariants = false;
    public boolean keepSilhouetteWhenUnlocked = false;
    public boolean unlockAllVariants = false;
    public boolean enableFieldGuideItem = false;
    public boolean enableLensItem = false;
    public boolean requireItemToOpen = false;
    public boolean enableCopyingPages = true;
    public List<String> uncopyableEntries = new ArrayList<>();
    public List<String> uncopyableCategories = new ArrayList<>();
    public boolean disableObtainUnlocks = false;

    public boolean hideTabsUntilUnlocked = false;

    public boolean enableSpyglassScanning = true;
    public double spyglassScanDistance = 64.0D;
    public boolean enableSpyglassDiscovery = false;

    public boolean enableNakedEyeScanning = false;
    public double nakedEyeScanDistance = 10.0D;

    public boolean enableNakedEyeDiscovery = false;
    public double nakedEyeDiscoveryDistance = 8.0D;

    public boolean enableFieldGuideScanning = false;
    public double fieldGuideScanDistance = 4.0D;

    public boolean enableLensScanning = true;
    public double lensScanDistance = 6.0D;
    public boolean enableLensDiscovery = true;
    public double lensDiscoveryDistance = 24.0D;

    public boolean showUndiscoveredNames = false;
    public boolean hideUndiscoveredFromSearch = false;
    public boolean hideUndiscoveredInJade = false;
    public boolean showVariantsInJade = true;

    public double scanSpeed = 1.0D;
    public double minScanHitboxSize = 1.0D;
    public boolean grantXpOnScan = true;
    public int xpAmountOnScan = 5;
    public Map<String, Integer> categoryXpAmounts = defaultCategoryXpAmounts();

    public boolean enableReliableRemover = true;
    public boolean exposureUnlockViaPhotograph = true;

    public List<String> globalScanCommands = new ArrayList<>();
    public Map<String, List<String>> categoryScanCommands = new HashMap<>();
    public Map<String, List<String>> entryScanCommands = new HashMap<>();

    public static Map<String, Integer> defaultCategoryXpAmounts() {
        Map<String, Integer> amounts = new LinkedHashMap<>();
        amounts.put("fieldguide:bosses", 50);
        amounts.put("fieldguide:monsters", 7);
        amounts.put("fieldguide:animals", 5);
        amounts.put("fieldguide:plants", 2);
        return amounts;
    }

    public static ServerConfig get() {
        if (SYNCED_INSTANCE != null) {
            return SYNCED_INSTANCE;
        }
        if (INSTANCE == null) {
            load();
        }
        return INSTANCE;
    }

    public static void setSyncedConfig(ServerConfig config) {
        SYNCED_INSTANCE = config;
    }

    public static void resetSyncedConfig() {
        SYNCED_INSTANCE = null;
    }

    public static ServerConfig getLocal() {
        if (INSTANCE == null) {
            load();
        }
        return INSTANCE;
    }

    public static void load() {
        if (CONFIG_FILE.exists()) {
            try (FileReader reader = new FileReader(CONFIG_FILE)) {
                INSTANCE = GSON.fromJson(reader, ServerConfig.class);
                if (INSTANCE.categoryScanCommands == null) INSTANCE.categoryScanCommands = new HashMap<>();
                if (INSTANCE.entryScanCommands == null) INSTANCE.entryScanCommands = new HashMap<>();
                if (INSTANCE.globalScanCommands == null) INSTANCE.globalScanCommands = new ArrayList<>();
                if (INSTANCE.uncopyableEntries == null) INSTANCE.uncopyableEntries = new ArrayList<>();
                if (INSTANCE.uncopyableCategories == null) INSTANCE.uncopyableCategories = new ArrayList<>();
                if (INSTANCE.categoryXpAmounts == null) INSTANCE.categoryXpAmounts = defaultCategoryXpAmounts();
            } catch (Exception e) {
                Constants.LOG.error("Failed to load fieldguide-server.json", e);
                INSTANCE = new ServerConfig();
            }
        } else {
            INSTANCE = new ServerConfig();
            save();
        }
    }

    public static void save() {
        try (FileWriter writer = new FileWriter(CONFIG_FILE)) {
            GSON.toJson(INSTANCE, writer);
        } catch (IOException e) {
            Constants.LOG.error("Failed to save fieldguide-server.json", e);
        }
    }

    public boolean canCopyEntry(ResourceLocation entryId, @Nullable ResourceLocation categoryId) {
        if (!enableCopyingPages) return false;
        if (categoryId != null && uncopyableCategories != null) {
            String category = categoryId.toString();
            if (uncopyableCategories.stream().map(String::trim).anyMatch(category::equals)) return false;
        }
        if (entryId == null || uncopyableEntries == null || uncopyableEntries.isEmpty()) return true;
        String id = entryId.toString();
        ResourceLocation rawId = EntryResolver.getRawId(entryId);
        String raw = rawId != null ? rawId.toString() : id;
        return uncopyableEntries.stream().map(String::trim).noneMatch(e -> e.equals(id) || e.equals(raw));
    }

    public static ServerConfig fromJson(String json) {
        return GSON.fromJson(json, ServerConfig.class);
    }

    public String toJson() {
        return GSON.toJson(this);
    }
}

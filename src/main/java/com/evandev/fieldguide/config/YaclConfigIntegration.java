package com.evandev.fieldguide.config;

import com.evandev.fieldguide.client.ClientFieldGuideManager;
import com.evandev.fieldguide.server.ServerFieldGuideManager;
import dev.isxander.yacl3.api.*;
import dev.isxander.yacl3.api.controller.DoubleFieldControllerBuilder;
import dev.isxander.yacl3.api.controller.IntegerFieldControllerBuilder;
import dev.isxander.yacl3.api.controller.StringControllerBuilder;
import dev.isxander.yacl3.api.controller.TickBoxControllerBuilder;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Consumer;
import java.util.function.Supplier;

public class YaclConfigIntegration {

    public static Screen createScreen(Screen parent) {
        ClientConfig clientConfig = ClientConfig.get();
        ServerConfig serverConfig = ServerConfig.getLocal();

        YetAnotherConfigLib.Builder builder = YetAnotherConfigLib.createBuilder()
                .title(Component.translatable("title.fieldguide.config"))
                .save(() -> {
                    ClientConfig.save();
                    ServerConfig.save();
                    ClientFieldGuideManager.clearCache();

                    if (Minecraft.getInstance().hasSingleplayerServer() && Minecraft.getInstance().getSingleplayerServer() != null) {
                        Minecraft.getInstance().getSingleplayerServer().execute(() -> ServerFieldGuideManager.getInstance().reload(Minecraft.getInstance().getSingleplayerServer()));
                    }
                });

        ConfigCategory.Builder general = ConfigCategory.createBuilder()
                .name(Component.translatable("category.fieldguide.general"))
                .option(createBoolOption("enable_field_guide_item", false, () -> serverConfig.enableFieldGuideItem, val -> serverConfig.enableFieldGuideItem = val))
                .option(createBoolOption("enable_lens_item", false, () -> serverConfig.enableLensItem, val -> serverConfig.enableLensItem = val))
                .option(createBoolOption("require_item_to_open", false, () -> serverConfig.requireItemToOpen, val -> serverConfig.requireItemToOpen = val))
                .option(createBoolOption("enable_copying_pages", true, () -> serverConfig.enableCopyingPages, val -> serverConfig.enableCopyingPages = val))
                .group(createStringList("uncopyable_entries", new ArrayList<>(), () -> serverConfig.uncopyableEntries, val -> serverConfig.uncopyableEntries = new ArrayList<>(val)))
                .group(createStringList("uncopyable_categories", new ArrayList<>(), () -> serverConfig.uncopyableCategories, val -> serverConfig.uncopyableCategories = new ArrayList<>(val)))
                .option(createStringOption("default_screen", "last_opened_screen", () -> clientConfig.defaultScreen, val -> clientConfig.defaultScreen = val))
                .option(createBoolOption("hide_tabs_until_unlocked", false, () -> serverConfig.hideTabsUntilUnlocked, val -> serverConfig.hideTabsUntilUnlocked = val))
                .option(createBoolOption("show_undiscovered_names", false, () -> serverConfig.showUndiscoveredNames, val -> serverConfig.showUndiscoveredNames = val))
                .option(createBoolOption("hide_undiscovered_from_search", false, () -> serverConfig.hideUndiscoveredFromSearch, val -> serverConfig.hideUndiscoveredFromSearch = val))
                .option(createBoolOption("hide_undiscovered_in_jade", false, () -> serverConfig.hideUndiscoveredInJade, val -> serverConfig.hideUndiscoveredInJade = val))
                .option(createBoolOption("show_variants_in_jade", true, () -> serverConfig.showVariantsInJade, val -> serverConfig.showVariantsInJade = val))
                .option(createBoolOption("disable_scanning", false, () -> serverConfig.disableScanning, val -> serverConfig.disableScanning = val))
                .option(createBoolOption("disable_obtain_unlocks", false, () -> serverConfig.disableObtainUnlocks, val -> serverConfig.disableObtainUnlocks = val))
                .option(createBoolOption("enable_spyglass_scanning", true, () -> serverConfig.enableSpyglassScanning, val -> serverConfig.enableSpyglassScanning = val))
                .option(createBoolOption("enable_naked_eye_scanning", false, () -> serverConfig.enableNakedEyeScanning, val -> serverConfig.enableNakedEyeScanning = val))
                .option(createDoubleOption("scan_speed", 1.0D, 0.1D, 10.0D, () -> serverConfig.scanSpeed, val -> serverConfig.scanSpeed = val))
                .option(createDoubleOption("min_scan_hitbox_size", 1.0D, 0.0D, 20.0D, () -> serverConfig.minScanHitboxSize, val -> serverConfig.minScanHitboxSize = val))
                .option(createDoubleOption("spyglass_scan_distance", 64.0D, 1.0D, 256.0D, () -> serverConfig.spyglassScanDistance, val -> serverConfig.spyglassScanDistance = val))
                .option(createBoolOption("enable_spyglass_discovery", false, () -> serverConfig.enableSpyglassDiscovery, val -> serverConfig.enableSpyglassDiscovery = val))
                .option(createDoubleOption("naked_eye_scan_distance", 10.0D, 1.0D, 256.0D, () -> serverConfig.nakedEyeScanDistance, val -> serverConfig.nakedEyeScanDistance = val))
                .option(createBoolOption("enable_naked_eye_discovery", false, () -> serverConfig.enableNakedEyeDiscovery, val -> serverConfig.enableNakedEyeDiscovery = val))
                .option(createDoubleOption("naked_eye_discovery_distance", 8.0D, 1.0D, 256.0D, () -> serverConfig.nakedEyeDiscoveryDistance, val -> serverConfig.nakedEyeDiscoveryDistance = val))
                .option(createBoolOption("enable_field_guide_scanning", false, () -> serverConfig.enableFieldGuideScanning, val -> serverConfig.enableFieldGuideScanning = val))
                .option(createDoubleOption("field_guide_scan_distance", 4.0D, 1.0D, 256.0D, () -> serverConfig.fieldGuideScanDistance, val -> serverConfig.fieldGuideScanDistance = val))
                .option(createBoolOption("enable_lens_scanning", true, () -> serverConfig.enableLensScanning, val -> serverConfig.enableLensScanning = val))
                .option(createDoubleOption("lens_scan_distance", 6.0D, 1.0D, 256.0D, () -> serverConfig.lensScanDistance, val -> serverConfig.lensScanDistance = val))
                .option(createBoolOption("enable_lens_discovery", true, () -> serverConfig.enableLensDiscovery, val -> serverConfig.enableLensDiscovery = val))
                .option(createDoubleOption("lens_discovery_distance", 24.0D, 1.0D, 256.0D, () -> serverConfig.lensDiscoveryDistance, val -> serverConfig.lensDiscoveryDistance = val))
                .option(createBoolOption("grant_xp_on_scan", true, () -> serverConfig.grantXpOnScan, val -> serverConfig.grantXpOnScan = val))
                .option(createBoolOption("enable_reliable_remover", true, () -> serverConfig.enableReliableRemover, val -> serverConfig.enableReliableRemover = val))
                .option(createIntOption("xp_amount_on_scan", 5, 0, 1000, () -> serverConfig.xpAmountOnScan, val -> serverConfig.xpAmountOnScan = val))
                .group(createStringList("category_xp_amounts", convertXpMapToList(ServerConfig.defaultCategoryXpAmounts()), () -> convertXpMapToList(serverConfig.categoryXpAmounts), val -> serverConfig.categoryXpAmounts = convertListToXpMap(val)))
                .option(createBoolOption("disable_loot_display", false, () -> serverConfig.disableLootDisplay, val -> serverConfig.disableLootDisplay = val))
                .option(createBoolOption("disable_biome_display", false, () -> serverConfig.disableBiomeDisplay, val -> serverConfig.disableBiomeDisplay = val))
                .option(createBoolOption("disable_variants", false, () -> serverConfig.disableVariants, val -> serverConfig.disableVariants = val))
                .option(createBoolOption("disable_editing_descriptions", false, () -> serverConfig.disableEditingDescriptions, val -> serverConfig.disableEditingDescriptions = val))
                .option(createBoolOption("disable_editing_names", false, () -> serverConfig.disableEditingNames, val -> serverConfig.disableEditingNames = val))
                .option(createBoolOption("show_toasts", true, () -> clientConfig.showToasts, val -> clientConfig.showToasts = val))
                .option(createBoolOption("keep_silhouette", false, () -> serverConfig.keepSilhouetteWhenUnlocked, val -> serverConfig.keepSilhouetteWhenUnlocked = val))
                .option(createBoolOption("unlock_variants", false, () -> serverConfig.unlockAllVariants, val -> serverConfig.unlockAllVariants = val));

        ConfigCategory.Builder interfaceCat = ConfigCategory.createBuilder()
                .name(Component.translatable("category.fieldguide.interface"))
                .option(createBoolOption("show_unlock_date", true, () -> clientConfig.showUnlockDate, val -> clientConfig.showUnlockDate = val))
                .option(createBoolOption("use_real_world_date", false, () -> clientConfig.useRealWorldDate, val -> clientConfig.useRealWorldDate = val))
                .option(createBoolOption("play_scanning_sound", true, () -> clientConfig.playScanningSound, val -> clientConfig.playScanningSound = val))
                .option(createBoolOption("play_unlock_sound", true, () -> clientConfig.playUnlockSound, val -> clientConfig.playUnlockSound = val))
                .option(createBoolOption("show_scan_icon", true, () -> clientConfig.showScanIcon, val -> clientConfig.showScanIcon = val))
                .option(createIntOption("scan_icon_y_offset", 2, Integer.MIN_VALUE, Integer.MAX_VALUE, () -> clientConfig.scanIconYOffset, val -> clientConfig.scanIconYOffset = val))
                .option(createIntOption("scan_icon_x_offset", 30, Integer.MIN_VALUE, Integer.MAX_VALUE, () -> clientConfig.scanIconXOffset, val -> clientConfig.scanIconXOffset = val))
                .option(createBoolOption("show_out_of_range_overlay", true, () -> clientConfig.showOutOfRangeOverlay, val -> clientConfig.showOutOfRangeOverlay = val))
                .option(createStringOption("scan_overlay_color", "#F9EED0", () -> clientConfig.scanOverlayColor, val -> clientConfig.scanOverlayColor = val))
                .option(createDoubleOption("scan_overlay_alpha", 0.5D, 0.0D, 1.0D, () -> clientConfig.scanOverlayAlpha, val -> clientConfig.scanOverlayAlpha = val))
                .option(createBoolOption("show_pause_button", true, () -> clientConfig.showPauseMenuButton, val -> clientConfig.showPauseMenuButton = val))
                .option(createIntOption("pause_button_x", 0, Integer.MIN_VALUE, Integer.MAX_VALUE, () -> clientConfig.pauseButtonXOffset, val -> clientConfig.pauseButtonXOffset = val))
                .option(createIntOption("pause_button_y", 0, Integer.MIN_VALUE, Integer.MAX_VALUE, () -> clientConfig.pauseButtonYOffset, val -> clientConfig.pauseButtonYOffset = val))
                .option(createBoolOption("show_inventory_button", true, () -> clientConfig.showInventoryButton, val -> clientConfig.showInventoryButton = val))
                .option(createIntOption("inventory_button_x", 126, Integer.MIN_VALUE, Integer.MAX_VALUE, () -> clientConfig.inventoryButtonXOffset, val -> clientConfig.inventoryButtonXOffset = val))
                .option(createIntOption("inventory_button_y", 61, Integer.MIN_VALUE, Integer.MAX_VALUE, () -> clientConfig.inventoryButtonYOffset, val -> clientConfig.inventoryButtonYOffset = val))
                .option(createStringOption("text_color", "#8A5E3B", () -> clientConfig.textColor, val -> clientConfig.textColor = val))
                .option(createStringOption("text_title_color", "#704623", () -> clientConfig.textTitleColor, val -> clientConfig.textTitleColor = val))
                .option(createStringOption("text_muted_color", "#C7A875", () -> clientConfig.textMutedColor, val -> clientConfig.textMutedColor = val))
                .option(createStringOption("text_cursor_color", "#0xFF704623", () -> clientConfig.textCursorColor, val -> clientConfig.textCursorColor = val))
                .option(createStringOption("page_number_color", "#C7A875", () -> clientConfig.pageNumberColor, val -> clientConfig.pageNumberColor = val))
                .option(createStringOption("list_silhouette_color", "#DDC69B", () -> clientConfig.listSilhouetteColor, val -> clientConfig.listSilhouetteColor = val))
                .option(createDoubleOption("list_silhouette_alpha", 1.0D, 0.0D, 1.0D, () -> clientConfig.listSilhouetteAlpha, val -> clientConfig.listSilhouetteAlpha = val))
                .option(createStringOption("list_unlocked_silhouette_color", "#DDC69B", () -> clientConfig.listUnlockedSilhouetteColor, val -> clientConfig.listUnlockedSilhouetteColor = val))
                .option(createDoubleOption("list_unlocked_silhouette_alpha", 1.0D, 0.0D, 1.0D, () -> clientConfig.listUnlockedSilhouetteAlpha, val -> clientConfig.listUnlockedSilhouetteAlpha = val))
                .option(createStringOption("details_silhouette_color", "#DDC69B", () -> clientConfig.detailsSilhouetteColor, val -> clientConfig.detailsSilhouetteColor = val))
                .option(createDoubleOption("details_silhouette_alpha", 1.0D, 0.0D, 1.0D, () -> clientConfig.detailsSilhouetteAlpha, val -> clientConfig.detailsSilhouetteAlpha = val))
                .option(createStringOption("details_unlocked_silhouette_color", "#DDC69B", () -> clientConfig.detailsUnlockedSilhouetteColor, val -> clientConfig.detailsUnlockedSilhouetteColor = val))
                .option(createDoubleOption("details_unlocked_silhouette_alpha", 1.0D, 0.0D, 1.0D, () -> clientConfig.detailsUnlockedSilhouetteAlpha, val -> clientConfig.detailsUnlockedSilhouetteAlpha = val));

        ConfigCategory.Builder commandCat = ConfigCategory.createBuilder()
                .name(Component.translatable("category.fieldguide.commands"))
                .group(createCommandList("global_scan_commands", () -> serverConfig.globalScanCommands, val -> serverConfig.globalScanCommands = new ArrayList<>(val)))
                .group(createCommandList("category_scan_commands", () -> convertMapToList(serverConfig.categoryScanCommands), val -> serverConfig.categoryScanCommands = convertListToMap(val)))
                .group(createCommandList("entry_scan_commands", () -> convertMapToList(serverConfig.entryScanCommands), val -> serverConfig.entryScanCommands = convertListToMap(val)));

        builder.category(general.build())
                .category(interfaceCat.build())
                .category(commandCat.build());

        //? if <26.1 {
        builder.category(ConfigCategory.createBuilder()
                .name(Component.translatable("category.fieldguide.exposure"))
                .option(createBoolOption("exposure.add_photograph_button", true, () -> clientConfig.exposureAddPhotographButton, val -> clientConfig.exposureAddPhotographButton = val))
                .option(createBoolOption("exposure.unlock_via_photograph", true, () -> serverConfig.exposureUnlockViaPhotograph, val -> serverConfig.exposureUnlockViaPhotograph = val))
                .option(createBoolOption("exposure.show_photographs_in_grid", true, () -> clientConfig.exposureShowPhotographsInGrid, val -> clientConfig.exposureShowPhotographsInGrid = val))
                .build());
        //?}

        return builder.category(ConfigCategory.createBuilder()
                        .name(Component.translatable("category.fieldguide.seasons"))
                        .option(createBoolOption("show_season_icons", true, () -> clientConfig.showSeasonIcons, val -> clientConfig.showSeasonIcons = val))
                        .build())
                .build()
                .generateScreen(parent);
    }

    private static ListOption<String> createCommandList(String name, Supplier<List<String>> getter, Consumer<List<String>> setter) {
        return createStringList(name, new ArrayList<>(), getter, setter);
    }

    private static ListOption<String> createStringList(String name, List<String> defaultValue, Supplier<List<String>> getter, Consumer<List<String>> setter) {
        //? if <26.1 {
        return ListOption.<String>createBuilder()
        //?} else {
        /*return ListOption.<String>createBuilder(String.class)
        *///?}
                .name(Component.translatable("option.fieldguide." + name))
                .description(OptionDescription.of(Component.translatable("option.fieldguide." + name + ".tooltip")))
                .binding(defaultValue, getter, setter)
                .controller(StringControllerBuilder::create)
                .initial("")
                .build();
    }

    private static Option<Boolean> createBoolOption(String name, boolean defaultValue, Supplier<Boolean> getter, Consumer<Boolean> setter) {
        return Option.<Boolean>createBuilder()
                .name(Component.translatable("option.fieldguide." + name))
                .description(OptionDescription.of(Component.translatable("option.fieldguide." + name + ".tooltip")))
                .binding(defaultValue, getter, setter)
                .controller(TickBoxControllerBuilder::create)
                .build();
    }

    private static Option<String> createStringOption(String name, String defaultValue, Supplier<String> getter, Consumer<String> setter) {
        return Option.<String>createBuilder()
                .name(Component.translatable("option.fieldguide." + name))
                .description(OptionDescription.of(Component.translatable("option.fieldguide." + name + ".tooltip")))
                .binding(defaultValue, getter, setter)
                .controller(StringControllerBuilder::create)
                .build();
    }

    private static Option<Integer> createIntOption(String name, int defaultValue, int min, int max, Supplier<Integer> getter, Consumer<Integer> setter) {
        return Option.<Integer>createBuilder()
                .name(Component.translatable("option.fieldguide." + name))
                .description(OptionDescription.of(Component.translatable("option.fieldguide." + name + ".tooltip")))
                .binding(defaultValue, getter, setter)
                .controller(opt -> IntegerFieldControllerBuilder.create(opt).range(min, max))
                .build();
    }

    private static Option<Double> createDoubleOption(String name, double defaultValue, double min, double max, Supplier<Double> getter, Consumer<Double> setter) {
        return Option.<Double>createBuilder()
                .name(Component.translatable("option.fieldguide." + name))
                .description(OptionDescription.of(Component.translatable("option.fieldguide." + name + ".tooltip")))
                .binding(defaultValue, getter, setter)
                .controller(opt -> DoubleFieldControllerBuilder.create(opt).range(min, max))
                .build();
    }

    private static List<String> convertMapToList(Map<String, List<String>> map) {
        List<String> list = new ArrayList<>();
        if (map != null) {
            for (Map.Entry<String, List<String>> entry : map.entrySet()) {
                list.add(entry.getKey() + "=" + String.join(";", entry.getValue()));
            }
        }
        return list;
    }

    private static List<String> convertXpMapToList(Map<String, Integer> map) {
        List<String> list = new ArrayList<>();
        if (map != null) {
            for (Map.Entry<String, Integer> entry : map.entrySet()) {
                list.add(entry.getKey() + "=" + entry.getValue());
            }
        }
        return list;
    }

    private static Map<String, Integer> convertListToXpMap(List<String> list) {
        Map<String, Integer> map = new LinkedHashMap<>();
        if (list != null) {
            for (String s : list) {
                String[] parts = s.split("=", 2);
                if (parts.length != 2) continue;
                try {
                    map.put(parts[0].trim(), Math.max(0, Integer.parseInt(parts[1].trim())));
                } catch (NumberFormatException ignored) {
                }
            }
        }
        return map;
    }

    private static Map<String, List<String>> convertListToMap(List<String> list) {
        Map<String, List<String>> map = new HashMap<>();
        if (list != null) {
            for (String s : list) {
                String[] parts = s.split("=", 2);
                if (parts.length == 2) {
                    String key = parts[0].trim();
                    String[] commands = parts[1].split(";");
                    List<String> commandList = new ArrayList<>();
                    for (String cmd : commands) {
                        if (!cmd.trim().isEmpty()) {
                            commandList.add(cmd.trim());
                        }
                    }
                    map.put(key, commandList);
                }
            }
        }
        return map;
    }
}

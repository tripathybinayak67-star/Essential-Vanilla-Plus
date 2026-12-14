package io.github.essentialvanillaplus.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonParseException;
import io.github.essentialvanillaplus.EssentialVanillaPlus;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class ModConfig {
	private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
	private static final Path FILE = FabricLoader.getInstance()
		.getConfigDir()
		.resolve(EssentialVanillaPlus.MOD_ID + ".json");

	public boolean fullbrightEnabled = false;
	public boolean zoomEnabled = true;
	public boolean smoothZoom = true;
	public float defaultZoomDivisor = 4.0f;
	public boolean shulkerPreviewEnabled = true;
	public boolean showEmptyShulkerTooltip = false;
	public boolean saturationOverlayEnabled = true;
	public boolean heldFoodPreviewEnabled = true;
	public boolean exhaustionBarEnabled = true;
	public float freecamSpeed = 0.65f;
	public boolean freecamDisableOnDamage = true;

	public static ModConfig load() {
		if (!Files.exists(FILE)) {
			ModConfig cfg = new ModConfig();
			cfg.save();
			return cfg;
		}
		try {
			String raw = Files.readString(FILE);
			ModConfig loaded = GSON.fromJson(raw, ModConfig.class);
			if (loaded == null) {
				loaded = new ModConfig();
			}
			loaded.clamp();
			return loaded;
		} catch (IOException | JsonParseException e) {
			EssentialVanillaPlus.LOG.warn("Failed to read config, using defaults", e);
			return new ModConfig();
		}
	}

	public void save() {
		clamp();
		try {
			Files.createDirectories(FILE.getParent());
			Files.writeString(FILE, GSON.toJson(this));
		} catch (IOException e) {
			EssentialVanillaPlus.LOG.warn("Failed to write config", e);
		}
	}

	private void clamp() {
		defaultZoomDivisor = Math.clamp(defaultZoomDivisor, 1.5f, 12.0f);
		freecamSpeed = Math.clamp(freecamSpeed, 0.15f, 3.0f);
	}
}

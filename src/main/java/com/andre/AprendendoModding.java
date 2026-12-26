package com.andre;

import com.andre.worldgen.SalaSimplesFeature;
import net.fabricmc.api.ModInitializer;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AprendendoModding implements ModInitializer {
	public static final String MOD_ID = "aprendendo-modding";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

		// registra o mod
		// BuiltInRegistries.FEATURE_TYPE: a "lista oficial" do Minecraft onde ficam todos os tipos de feature
		// Identifier.fromNamespaceAndPath(MOD_ID, "sala_simples"): nome único da feature dentro do jogo
		// vai ficar tipo: aprendendo-modding:sala_simples
		// SalaSimplesFeature.CODEC: o objeto que diz ao minecraft como criar a SalaSimplesFeature
		Registry.register(BuiltInRegistries.FEATURE_TYPE,
				Identifier.fromNamespaceAndPath(MOD_ID, "sala_simples"),
				SalaSimplesFeature.CODEC);

		LOGGER.info("Mod carregado!");
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}

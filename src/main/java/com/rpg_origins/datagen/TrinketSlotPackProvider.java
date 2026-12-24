package com.rpg_origins.datagen;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.DataWriter;

import java.io.IOException;
import java.nio.file.Path;
import java.util.concurrent.CompletableFuture;

public class TrinketSlotPackProvider implements DataProvider {
	public static final String PACK_NAME = "trinket_slots";

	private final FabricDataOutput output;

	public TrinketSlotPackProvider(FabricDataOutput output) {
		this.output = output;
	}

	@Override
	public CompletableFuture<?> run(DataWriter writer) {
		return CompletableFuture.runAsync(() -> {
			Path root = output.getPath().resolve("resourcepacks").resolve(PACK_NAME);
			try {
				JsonObject mcmeta = new JsonObject();
				JsonObject meta = new JsonObject();
				meta.addProperty("pack_format", 15);
				JsonObject description = new JsonObject();
				description.addProperty("translate", "pack.rpg_origins." + PACK_NAME);
				meta.add("description", description);
				mcmeta.add("pack", meta);
				write(writer, mcmeta, root.resolve("pack.mcmeta"));

				// Trinkets merges slot files with the larger amount winning, so only "replace" can bring it down to 0.
				JsonObject book = new JsonObject();
				book.addProperty("replace", true);
				book.addProperty("amount", 0);
				write(writer, book, root.resolve("data/trinkets/slots/charm/spell_book.json"));
			} catch (IOException e) {
				throw new RuntimeException("Failed to write " + PACK_NAME, e);
			}
		});
	}

	private static void write(DataWriter writer, JsonElement json, Path path) throws IOException {
		DataProvider.writeToPath(writer, json, path).join();
	}

	@Override
	public String getName() {
		return "rpg_origins trinket slot pack";
	}
}

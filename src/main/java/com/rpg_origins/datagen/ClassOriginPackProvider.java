package com.rpg_origins.datagen;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.rpg_origins.RPGOrigins;
import com.rpg_origins.content.ClassOriginPacks;
import com.rpg_origins.content.ClassOriginPacks.ClassEntry;
import com.rpg_origins.content.ClassOriginPacks.ClassPack;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.minecraft.data.DataProvider;
import net.minecraft.data.DataWriter;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CompletableFuture;

public class ClassOriginPackProvider implements DataProvider {
	private static final String NS = RPGOrigins.MOD_ID;

	private final FabricDataOutput output;

	public ClassOriginPackProvider(FabricDataOutput output) {
		this.output = output;
	}

	@Override
	public CompletableFuture<?> run(DataWriter writer) {
		List<CompletableFuture<?>> futures = new ArrayList<>();
		for (ClassPack pack : ClassOriginPacks.PACKS) {
			futures.add(CompletableFuture.runAsync(() -> writePack(writer, pack)));
		}
		return CompletableFuture.allOf(futures.toArray(CompletableFuture[]::new));
	}

	private void writePack(DataWriter writer, ClassPack pack) {
		Path root = output.getPath().resolve("resourcepacks").resolve(pack.packName());
		Path data = root.resolve("data");
		try {
			JsonObject mcmeta = new JsonObject();
			JsonObject meta = new JsonObject();
			meta.addProperty("pack_format", 15);
			JsonObject description = new JsonObject();
			description.addProperty("translate", "pack.rpg_origins." + pack.packName());
			meta.add("description", description);
			mcmeta.add("pack", meta);
			write(writer, mcmeta, root.resolve("pack.mcmeta"));

			JsonObject originLayer = new JsonObject();
			originLayer.addProperty("replace", false);
			originLayer.addProperty("order", 5);
			JsonObject classTitle = new JsonObject();
			classTitle.addProperty("view_origin", "layer." + NS + ".class.view_origin.name");
			classTitle.addProperty("choose_origin", "layer." + NS + ".class.choose");
			originLayer.add("gui_title", classTitle);
			JsonArray classOrigins = new JsonArray();
			for (ClassEntry c : pack.classes()) {
				classOrigins.add(NS + ":" + pack.namespace() + "/" + c.pool());
			}
			originLayer.add("origins", classOrigins);
			write(writer, originLayer, data.resolve(NS + "/origin_layers/class.json"));

			for (ClassEntry c : pack.classes()) {
				writeClass(writer, data, pack, c);
			}
		} catch (IOException e) {
			throw new RuntimeException("Failed to write " + pack.packName(), e);
		}
	}

	private void writeClass(DataWriter writer, Path data, ClassPack pack, ClassEntry c) throws IOException {
		String ns = pack.namespace();
		String path = ns + "/" + c.pool();

		JsonObject origin = new JsonObject();
		JsonArray powers = new JsonArray();
		powers.add(NS + ":" + path);
		origin.add("powers", powers);
		JsonObject icon = new JsonObject();
		icon.addProperty("item", ns + ":" + c.pool() + "_spell_book");
		origin.add("icon", icon);
		origin.addProperty("order", 0);
		origin.addProperty("impact", 0);
		origin.addProperty("name", "origin." + NS + "." + ns + "." + c.pool() + ".name");
		origin.addProperty("description", "origin." + NS + "." + ns + "." + c.pool() + ".description");
		write(writer, origin, data.resolve(NS + "/origins/" + path + ".json"));

		JsonObject power = new JsonObject();
		power.addProperty("type", "origins_se:spell_pool_access");
		power.addProperty("name", "power." + NS + "." + ns + "." + c.pool() + ".name");
		power.addProperty("description", "power." + NS + "." + ns + "." + c.pool() + ".description");
		JsonObject provide = new JsonObject();
		provide.addProperty("spell_pool", ns + ":" + c.pool());
		power.add("provide_spell_pool", provide);
		write(writer, power, data.resolve(NS + "/powers/" + path + ".json"));
	}

	private static void write(DataWriter writer, JsonElement json, Path path) throws IOException {
		DataProvider.writeToPath(writer, json, path).join();
	}

	@Override
	public String getName() {
		return RPGOrigins.MOD_ID + " class origin packs";
	}
}

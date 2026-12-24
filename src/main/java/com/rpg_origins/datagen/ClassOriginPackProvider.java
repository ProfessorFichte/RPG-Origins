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
			meta.addProperty("pack_format", 48);
			meta.add("description", translate("pack.rpg_origins." + pack.packName()));
			mcmeta.add("pack", meta);
			write(writer, mcmeta, root.resolve("pack.mcmeta"));

			JsonObject originLayer = new JsonObject();
			originLayer.addProperty("replace", false);
			originLayer.addProperty("order", 5);
			originLayer.add("name", translate("layer." + NS + ".class.name"));
			JsonObject classTitle = new JsonObject();
			classTitle.add("choose_origin", translate("layer." + NS + ".class.choose"));
			originLayer.add("gui_title", classTitle);
			JsonArray classOrigins = new JsonArray();
			for (ClassEntry c : pack.classes()) {
				classOrigins.add(NS + ":" + pack.modId() + "/" + c.book());
			}
			originLayer.add("origins", classOrigins);
			write(writer, originLayer, data.resolve(NS + "/origin_layers/class.json"));

			for (ClassEntry c : pack.classes()) {
				writeClass(writer, data, pack, c);
				writeEmptySpellTags(writer, data, pack, c);
			}
			for (int tier = 2; tier <= 4; tier++) {
				writeTierLayer(writer, data, pack, tier);
			}
		} catch (IOException e) {
			throw new RuntimeException("Failed to write " + pack.packName(), e);
		}
	}

	private void writeClass(DataWriter writer, Path data, ClassPack pack, ClassEntry c) throws IOException {
		String mod = pack.modId();
		String key = "origin." + NS + "." + mod + "." + c.book();
		JsonObject origin = new JsonObject();
		origin.add("powers", new JsonArray());
		origin.add("icon", icon(mod, c.book()));
		origin.addProperty("order", 0);
		origin.addProperty("impact", 0);
		origin.add("name", translate(key + ".name"));
		origin.add("description", translate(key + ".description"));
		write(writer, origin, data.resolve(NS + "/origins/" + mod + "/" + c.book() + ".json"));

		for (int tier = 2; tier <= 4; tier++) {
			for (String spell : c.tier(tier)) {
				JsonObject choice = new JsonObject();
				JsonArray powers = new JsonArray();
				powers.add(NS + ":" + mod + "/spell/" + spell);
				choice.add("powers", powers);
				choice.add("icon", spellIcon(mod, c.book(), spell));
				choice.addProperty("order", 0);
				choice.addProperty("impact", 0);
				choice.add("name", translate("spell." + mod + "." + spell + ".name"));
				JsonObject choiceDescription = translate("origin." + NS + ".spell_choice.description");
				JsonArray with = new JsonArray();
				with.add(String.valueOf(tier));
				with.add(translate(key + ".name"));
				choiceDescription.add("with", with);
				choice.add("description", choiceDescription);
				write(writer, choice, data.resolve(NS + "/origins/" + mod + "/spell/" + spell + ".json"));

				JsonObject power = new JsonObject();
				power.addProperty("type", "origins_se:spell_access");
				power.add("name", translate("spell." + mod + "." + spell + ".name"));
				power.add("description", translate("spell." + mod + "." + spell + ".description"));
				JsonObject provide = new JsonObject();
				provide.addProperty("spell_id", mod + ":" + spell);
				power.add("provide_spell", provide);
				write(writer, power, data.resolve(NS + "/powers/" + mod + "/spell/" + spell + ".json"));
			}
		}
	}

	private void writeEmptySpellTags(DataWriter writer, Path data, ClassPack pack, ClassEntry c) throws IOException {
		JsonObject tag = new JsonObject();
		tag.addProperty("replace", true);
		tag.add("values", new JsonArray());
		write(writer, tag, data.resolve(pack.modId() + "/tags/spell/spell_book/" + c.book() + ".json"));
		write(writer, tag, data.resolve(pack.modId() + "/tags/spell/spell_scroll/" + c.book() + ".json"));
	}

	private void writeTierLayer(DataWriter writer, Path data, ClassPack pack, int tier) throws IOException {
		JsonObject layer = new JsonObject();
		layer.addProperty("replace", false);
		layer.addProperty("order", (tier - 1) * 10);
		layer.add("name", translate("layer." + NS + ".class_spell_tier" + tier + ".name"));
		JsonObject title = new JsonObject();
		title.addProperty("choose_origin", "Choose a spell.");
		layer.add("gui_title", title);
		JsonArray entries = new JsonArray();
		for (ClassEntry c : pack.classes()) {
			JsonObject entry = new JsonObject();
			JsonObject condition = new JsonObject();
			condition.addProperty("type", "origins:origin");
			condition.addProperty("origin", NS + ":" + pack.modId() + "/" + c.book());
			condition.addProperty("layer", NS + ":class");
			entry.add("condition", condition);
			JsonArray choices = new JsonArray();
			for (String spell : c.tier(tier)) {
				choices.add(NS + ":" + pack.modId() + "/spell/" + spell);
			}
			entry.add("origins", choices);
			entries.add(entry);
		}
		layer.add("origins", entries);
		write(writer, layer, data.resolve(NS + "/origin_layers/class_spell_tier" + tier + ".json"));
	}

	private static JsonObject icon(String mod, String book) {
		JsonObject icon = new JsonObject();
		icon.addProperty("id", "spell_engine:spell_book");
		JsonObject components = new JsonObject();
		components.addProperty("spell_engine:item_model", mod + ":item/spell_book/" + book);
		icon.add("components", components);
		return icon;
	}

	private static JsonObject spellIcon(String mod, String book, String spell) {
		JsonObject icon = new JsonObject();
		icon.addProperty("id", "spell_engine:spell_scroll");
		JsonObject components = new JsonObject();
		components.addProperty("spell_engine:item_model", mod + ":item/spell_scroll/" + book);
		JsonObject customData = new JsonObject();
		customData.addProperty("origins_se:spell_icon", mod + ":" + spell);
		components.add("minecraft:custom_data", customData);
		icon.add("components", components);
		return icon;
	}

	private static JsonObject translate(String key) {
		JsonObject o = new JsonObject();
		o.addProperty("translate", key);
		return o;
	}

	private static void write(DataWriter writer, JsonElement json, Path path) throws IOException {
		DataProvider.writeToPath(writer, json, path).join();
	}

	@Override
	public String getName() {
		return RPGOrigins.MOD_ID + " class origin packs";
	}
}

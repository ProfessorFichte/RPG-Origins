package com.rpg_origins.content;

import java.util.List;

public final class ClassOriginPacks {
	public record ClassEntry(String pool, String displayName) {
	}

	public record ClassPack(String modId, String namespace, String modName, List<ClassEntry> classes) {
		public String packName() {
			return "classes_" + namespace;
		}
	}

	public static final List<ClassPack> PACKS = List.of(
			new ClassPack("wizards", "wizards", "Wizards", List.of(
					new ClassEntry("arcane", "Arcane Wizard"),
					new ClassEntry("fire", "Fire Wizard"),
					new ClassEntry("frost", "Frost Wizard"))),
			new ClassPack("paladins", "paladins", "Paladins & Priests", List.of(
					new ClassEntry("paladin", "Paladin"),
					new ClassEntry("priest", "Priest"))),
			new ClassPack("rogues", "rogues", "Rogues & Warriors", List.of(
					new ClassEntry("rogue", "Rogue"),
					new ClassEntry("warrior", "Warrior"))),
			new ClassPack("archers", "archers", "Archers", List.of(
					new ClassEntry("archer", "Archer"))),
			new ClassPack("archers_expansion", "archers_expansion", "Archers Expansion", List.of(
					new ClassEntry("deadeye", "Deadeye"),
					new ClassEntry("tundra_hunter", "Tundra Hunter"),
					new ClassEntry("war_archer", "War Archer"))),
			new ClassPack("bards_rpg", "bards_rpg", "Bards", List.of(
					new ClassEntry("bard", "Bard"),
					new ClassEntry("bard2", "Bard II"))),
			new ClassPack("berserker-rpg", "berserker_rpg", "Berserker", List.of(
					new ClassEntry("berserker", "Berserker"))),
			new ClassPack("elemental_wizards_rpg", "elemental_wizards_rpg", "Elemental Wizards", List.of(
					new ClassEntry("aqua", "Aqua Wizard"),
					new ClassEntry("terra", "Terra Wizard"),
					new ClassEntry("wind", "Wind Wizard"))),
			new ClassPack("forcemaster_rpg", "forcemaster_rpg", "Forcemaster", List.of(
					new ClassEntry("forcemaster", "Forcemaster"))),
			new ClassPack("witcher_rpg", "witcher_rpg", "Witcher", List.of(
					new ClassEntry("witcher_signs", "Witcher (Signs)"),
					new ClassEntry("witcher_combat", "Witcher (Combat)"))));

	private ClassOriginPacks() {
	}
}

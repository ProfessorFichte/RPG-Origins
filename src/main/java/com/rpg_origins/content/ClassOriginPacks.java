package com.rpg_origins.content;

import java.util.List;

public final class ClassOriginPacks {
	public record ClassEntry(String book, String displayName, List<String> tier2, List<String> tier3, List<String> tier4) {
		public List<String> tier(int tier) {
			return switch (tier) {
				case 2 -> tier2;
				case 3 -> tier3;
				case 4 -> tier4;
				default -> throw new IllegalArgumentException("tier " + tier);
			};
		}
	}

	public record ClassPack(String modId, String modName, List<ClassEntry> classes) {
		public String packName() {
			return "classes_" + modId;
		}
	}

	public static final List<ClassPack> PACKS = List.of(
			new ClassPack("wizards", "Wizards", List.of(
					entry("arcane", "Arcane Wizard", "arcane_missile, arcane_explosion", "arcane_beam, arcane_barrage", "arcane_blink, arcane_evocation"),
					entry("fire", "Fire Wizard", "fire_breath, fire_slash", "fire_meteor, fire_storm", "fire_wall, fire_hydra"),
					entry("frost", "Frost Wizard", "frost_nova, frost_spikes", "frost_lance, frost_shield", "frost_blizzard, frost_elemental"))),
			new ClassPack("paladins", "Paladins & Priests", List.of(
					entry("paladin", "Paladin", "flash_heal, blessed_strikes", "divine_protection, judgement", "battle_banner, immolation"),
					entry("priest", "Priest", "holy_beam, levitate", "circle_of_healing, penance", "barrier, lightwell"))),
			new ClassPack("rogues", "Rogues & Warriors", List.of(
					entry("rogue", "Rogue", "slice_and_dice, shock_powder", "shadow_step, bear_trap", "vanish, mutilate"),
					entry("warrior", "Warrior", "throw, throw_net", "charge, shout", "last_stand, mortal_strike"))),
			new ClassPack("archers", "Archers", List.of(
					entry("archer", "Archer", "power_shot, entangling_roots", "barrage, spirit_wolf", "rain_of_arrows, magic_arrow"))),
			new ClassPack("archers_expansion", "Archers Expansion", List.of(
					entry("deadeye", "Deadeye", "fast_shot, bouncing_arrow", "disabling_shot, venom_cask", "choking_gas, alter_ego"),
					entry("tundra_hunter", "Tundra Hunter", "frozen_shot, frozen_pact", "arctic_volley, frozen_fusillade", "enchanted_crystal_arrow, bearward"),
					entry("war_archer", "War Archer", "dual_shot, smoldering_arrow", "point_blank_shot, explosive_barrel", "pin_down, scorched_earth"))),
			new ClassPack("bards_rpg", "Bards", List.of(
					entry("bard", "Bard", "magical_ballad, vicious_mockery", "wardens_paean, encore", "armys_paeon, crescendo"))),
			new ClassPack("berserker_rpg", "Berserker", List.of(
					entry("berserker", "Berserker", "wild_rage, apprehend", "bloody_strike, outrage", "blood_reckoning, northerners_guillotine"))),
			new ClassPack("elemental_wizards_rpg", "Elemental Wizards", List.of(
					entry("aqua", "Aqua Wizard", "aqua_bubble_beam, aqua_waterball", "aqua_springwater, aqua_hydro_beam", "aqua_healing_rain, aqua_tidal_wave"),
					entry("terra", "Terra Wizard", "terra_stone_flesh, terra_impale", "terra_drip_circle, terra_shattering_stone", "terra_earthquake, terra_earth_golem"),
					entry("wind", "Wind Wizard", "wind_aeroblast, wind_twister", "wind_updraft, wind_windfield", "wind_tornado, wind_stormdraft"))),
			new ClassPack("forcemaster_rpg", "Forcemaster", List.of(
					entry("forcemaster", "Forcemaster", "stonehand, baraqijal_esna", "belial_smashing, nen_sphere", "asal, sonic_hand"))),
			new ClassPack("witcher_rpg", "Witcher", List.of(
					entry("signs", "Witcher (Signs)", "yrden, axii, quen", "igni_firestream, aard_sweep", "yrden_magic_trap, axii_puppet, quen_active_shield"),
					entry("fencing", "Witcher (Fencing)", "fast_attack, strong_attack", "witcher_senses, battle_trance", "rend, whirl"))));

	private static ClassEntry entry(String book, String displayName, String tier2, String tier3, String tier4) {
		return new ClassEntry(book, displayName, split(tier2), split(tier3), split(tier4));
	}

	private static List<String> split(String csv) {
		return List.of(csv.split(",\\s*"));
	}

	private ClassOriginPacks() {
	}
}

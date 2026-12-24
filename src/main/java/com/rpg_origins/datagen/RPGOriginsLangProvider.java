package com.rpg_origins.datagen;

import com.rpg_origins.content.ClassOriginPacks;
import com.rpg_origins.content.ClassOriginPacks.ClassEntry;
import com.rpg_origins.content.ClassOriginPacks.ClassPack;
import net.fabricmc.fabric.api.datagen.v1.FabricDataOutput;
import net.fabricmc.fabric.api.datagen.v1.provider.FabricLanguageProvider;

import java.util.Map;

public class RPGOriginsLangProvider extends FabricLanguageProvider {
	public RPGOriginsLangProvider(FabricDataOutput output) {
		super(output, "en_us");
	}

	@Override
	public void generateTranslations(TranslationBuilder builder) {
		builder.add("layer.rpg_origins.class.name", "Class");
		builder.add("layer.rpg_origins.class.choose", "Choose your class");
		builder.add("layer.rpg_origins.class.view_origin.name", "This is your Class.");
		builder.add("layer.rpg_origins.class_spell_tier.choose", "Choose a spell.");
		for (int tier = 2; tier <= 4; tier++) {
			builder.add("layer.rpg_origins.class_spell_tier" + tier + ".name", "Tier " + tier + " Spell");
			builder.add("layer.rpg_origins.class_spell_tier" + tier + ".view_origin.name", "Tier " + tier + " Spell");
		}
		builder.add("pack.rpg_origins." + TrinketSlotPackProvider.PACK_NAME, "RPG Series Class Origins: Trinket Slots");
		for (ClassPack pack : ClassOriginPacks.PACKS) {
			builder.add("pack.rpg_origins." + pack.packName(), "RPG Series Class Origins: " + pack.modName());
			for (ClassEntry c : pack.classes()) {
				String key = "origin.rpg_origins." + pack.modId() + "." + c.book();
				builder.add(key + ".name", c.displayName());
				builder.add(key + ".description", CLASS_DESCRIPTIONS.get(pack.modId() + "/" + c.book()));
				for (int tier = 2; tier <= 4; tier++) {
					for (String spell : c.tier(tier)) {
						builder.add("origin.rpg_origins." + pack.modId() + ".spell." + spell + ".description",
								"Tier " + tier + " spell of the " + c.displayName() + ".");
					}
				}
			}
		}
	}

	private static final Map<String, String> CLASS_DESCRIPTIONS = Map.ofEntries(
			Map.entry("wizards/arcane", "The Arcane Wizard class, using pure energy to focus powerful attacks on single targets\n- Strengths: Focused magical damage against individual enemies\n- Weaknesses: Very low defense\n- Equipment: Lightly armored"),
			Map.entry("wizards/fire", "The Fire Wizard class, using fiery magic to defeat enemies both near and far\n- Strengths: Magical damage dealt at large areas\n- Weaknesses: Low defense and mobility\n- Equipment: Lightly armored"),
			Map.entry("wizards/frost", "The Frost Wizard class, using cold magic to slow enemies and control the battlefield\n- Strengths: Magical damage that slows and freezes enemies\n- Weaknesses: Low defense and mobility\n- Equipment: Lightly armored"),
			Map.entry("paladins/paladin", "The Paladin class, using weapons and spells to attack enemies and support allies\n- Strengths: Versatile in battle, able to heal, strike, and defend\n- Weaknesses: Limited ranged attacks and mobility\n- Equipment: Heavily armored"),
			Map.entry("paladins/priest", "The Priest class, using holy magic to heal allies and damage enemies\n- Strengths: Supporting and healing allies, destroying undead\n- Weaknesses: Low damage and poor physical defense\n- Equipment: Lightly armored"),
			Map.entry("rogues/rogue", "The Rogue class, using quick weapons and skills to strike enemies from the shadows\n- Strengths: High mobility and melee attack damage\n- Weaknesses: Mediocre defense and limited ranged attacks\n- Equipment: Moderately armored"),
			Map.entry("rogues/warrior", "The Warrior class, using heavy weapons and skills to dominate close combat\n- Strengths: Strong melee attacks with good mobility\n- Weaknesses: Limited ranged attacks and supportive skills\n- Equipment: Heavily armored"),
			Map.entry("archers/archer", "The Archer class, using ranged weapons and archery skills to defeat enemies from afar\n- Strengths: Dealing high damage at range and maintaining mobility\n- Weaknesses: Heavily armored enemies\n- Equipment: Moderately armored"),
			Map.entry("archers_expansion/deadeye", "The Deadeye class, using fast ranged weapons and tricky archery skills to slowly defeat enemies.\n- Strengths: Inflicting harmful effects and making sure not to be caught.\n- Weaknesses: Heavily armored enemies\n- Equipment: Moderately armored"),
			Map.entry("archers_expansion/tundra_hunter", "The Tundra Hunter class, using balanced ranged weapons and freezing projectiles.\n- Strengths: Slowing and freezing enemies.\n- Weaknesses: Heavily armored and CC immune targets.\n- Equipment: Moderately armored"),
			Map.entry("archers_expansion/war_archer", "The War Archer class, using fast high ranged damage weapons to cause explosions and heavy damage.\n- Strengths: High Burst Damage.\n- Weaknesses: Fast and tricky Enemies\n- Equipment: Heavily armored"),
			Map.entry("bards_rpg/bard", "The Bard class, using different instruments to play powerful music. The Bard improves stats and abilities of himself and party members and makes his enemies weaker.\n- Strengths: Mobility and Stat Enhancements.\n- Weaknesses: Low Armor & Damage\n- Equipment: Light Armor"),
			Map.entry("berserker_rpg/berserker", "The Berserker class, using raid axes and other high damage weapons. The Berserker is all about high physical melee damage.\n- Strengths: High damage output.\n- Weaknesses: Ranged Enemies\n- Equipment: Light Armor"),
			Map.entry("elemental_wizards_rpg/aqua", "The Aqua Wizard class, using water magic to damage foes and protect allies.\n- Strengths: Balanced healing and damage.\n- Weaknesses: Low defense and mobility\n- Equipment: Light Armor"),
			Map.entry("elemental_wizards_rpg/terra", "The Terra Wizard class, using earth magic to form dangerous and harming terrain.\n- Strengths: Crowd Control and protection.\n- Weaknesses: Limited mobility and range\n- Equipment: Light Armor"),
			Map.entry("elemental_wizards_rpg/wind", "The Wind Wizard class, using wind magic to perform dangerous combos on enemies.\n- Strengths: Strong CC and damage on single targets.\n- Weaknesses: Low defense and no mobility\n- Equipment: Light Armor"),
			Map.entry("forcemaster_rpg/forcemaster", "The Forcemaster class, using martial weapons, the knuckle. Dealing melee and arcane damage with the power of the force.\n- Strengths: Fast attacks dealing physical and magical damage.\n- Weaknesses: Ranged Enemies\n- Equipment: Light Armor"),
			Map.entry("witcher_rpg/signs", "The Witcher (Signs) class, using simple magical signs: Aard, Igni, Yrden, Quen and Axii."),
			Map.entry("witcher_rpg/fencing", "The Witcher (Fencing) class, using swift fencing strikes and combat techniques.")
	);
}

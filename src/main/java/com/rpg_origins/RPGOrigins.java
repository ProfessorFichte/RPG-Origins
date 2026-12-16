package com.rpg_origins;

import com.rpg_origins.content.ClassOriginPacks;
import com.rpg_origins.datagen.TrinketSlotPackProvider;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.Event;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.fabric.api.resource.ResourcePackActivationType;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.item.ItemStack;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;
import net.spell_engine.api.spell.SpellDataComponents;
import net.spell_engine.api.spell.container.SpellContainer;
import net.spell_engine.item.SpellEngineItems;

import java.util.HashSet;
import java.util.Set;

public class RPGOrigins implements ModInitializer {
	public static final String MOD_ID = "rpg_origins";

	@Override
	public void onInitialize() {
		hideClassSpellBooks();
		FabricLoader.getInstance().getModContainer(MOD_ID).ifPresent(mod -> {
			for (ClassOriginPacks.ClassPack pack : ClassOriginPacks.PACKS) {
				if (FabricLoader.getInstance().isModLoaded(pack.modId())) {
					ResourceManagerHelper.registerBuiltinResourcePack(id(pack.packName()), mod,
							Text.translatable("pack.rpg_origins." + pack.packName()), ResourcePackActivationType.ALWAYS_ENABLED);
				}
			}
			if (FabricLoader.getInstance().isModLoaded("trinkets")) {
				ResourceManagerHelper.registerBuiltinResourcePack(id(TrinketSlotPackProvider.PACK_NAME), mod,
						Text.translatable("pack.rpg_origins." + TrinketSlotPackProvider.PACK_NAME), ResourcePackActivationType.ALWAYS_ENABLED);
			}
		});
	}

	private static void hideClassSpellBooks() {
		Set<String> pools = new HashSet<>();
		for (ClassOriginPacks.ClassPack pack : ClassOriginPacks.PACKS) {
			if (FabricLoader.getInstance().isModLoaded(pack.modId())) {
				for (ClassOriginPacks.ClassEntry c : pack.classes()) {
					pools.add(pack.modId() + ":spell_book/" + c.book());
				}
			}
		}
		Identifier late = id("after_spell_engine");
		ItemGroupEvents.modifyEntriesEvent(SpellEngineItems.Group.KEY).addPhaseOrdering(Event.DEFAULT_PHASE, late);
		ItemGroupEvents.modifyEntriesEvent(SpellEngineItems.Group.KEY).register(late, entries -> {
			entries.getDisplayStacks().removeIf(stack -> isPooledBook(stack, pools));
			entries.getSearchTabStacks().removeIf(stack -> isPooledBook(stack, pools));
		});
	}

	private static boolean isPooledBook(ItemStack stack, Set<String> pools) {
		SpellContainer container = stack.get(SpellDataComponents.SPELL_CONTAINER);
		return container != null && pools.contains(container.pool());
	}

	public static Identifier id(String path) {
		return Identifier.of(MOD_ID, path);
	}
}

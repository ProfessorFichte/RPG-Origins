package com.rpg_origins;

import com.rpg_origins.content.ClassOriginPacks;
import com.rpg_origins.datagen.TrinketSlotPackProvider;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.resource.ResourceManagerHelper;
import net.fabricmc.fabric.api.resource.ResourcePackActivationType;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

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
		Set<Identifier> books = new HashSet<>();
		for (ClassOriginPacks.ClassPack pack : ClassOriginPacks.PACKS) {
			if (FabricLoader.getInstance().isModLoaded(pack.modId())) {
				for (ClassOriginPacks.ClassEntry c : pack.classes()) {
					books.add(new Identifier(pack.namespace(), c.pool() + "_spell_book"));
				}
			}
		}
		ItemGroupEvents.MODIFY_ENTRIES_ALL.register((group, entries) -> {
			entries.getDisplayStacks().removeIf(stack -> isClassBook(stack, books));
			entries.getSearchTabStacks().removeIf(stack -> isClassBook(stack, books));
		});
	}

	private static boolean isClassBook(ItemStack stack, Set<Identifier> books) {
		return books.contains(Registries.ITEM.getId(stack.getItem()));
	}

	public static Identifier id(String path) {
		return new Identifier(MOD_ID, path);
	}
}

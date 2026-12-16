package com.rpg_origins.datagen;

import net.fabricmc.fabric.api.datagen.v1.DataGeneratorEntrypoint;
import net.fabricmc.fabric.api.datagen.v1.FabricDataGenerator;

public class RPGOriginsDataGenerator implements DataGeneratorEntrypoint {
	@Override
	public void onInitializeDataGenerator(FabricDataGenerator fabricDataGenerator) {
		FabricDataGenerator.Pack pack = fabricDataGenerator.createPack();
		pack.addProvider(RPGOriginsLangProvider::new);
		pack.addProvider(ClassOriginPackProvider::new);
		pack.addProvider(TrinketSlotPackProvider::new);
	}
}

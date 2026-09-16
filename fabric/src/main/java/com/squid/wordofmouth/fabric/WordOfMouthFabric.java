package com.squid.wordofmouth.fabric;

import com.squid.wordofmouth.FabricSetup;
import net.fabricmc.api.ModInitializer;

public class WordOfMouthFabric implements ModInitializer {
	@Override
	public void onInitialize() {
		FabricSetup.init();
	}
}

package com.squid.wordofmouth;

import net.minecraft.resources.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public final class WordOfMouth {
	public static final String MOD_ID = "word_of_mouth";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	private WordOfMouth() {
	}

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}

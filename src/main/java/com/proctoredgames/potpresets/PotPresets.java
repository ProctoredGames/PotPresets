package com.proctoredgames.potpresets;

import com.proctoredgames.potpresets.item.ModItemGroups;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.entity.Sherds;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.entry.RegistryEntry;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PotPresets implements ModInitializer {
	public static final String MOD_ID = "potpresets";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	private static final TagKey<Item> DECORATED_POT_SHERDS =
			TagKey.of(RegistryKeys.ITEM, Identifier.of("minecraft", "decorated_pot_sherds"));

	@Override
	public void onInitialize() {
		ModItemGroups.registerItemGroups();

		ItemGroupEvents.modifyEntriesEvent(ModItemGroups.POT_PRESETS_GROUP_KEY)
				.register(entries -> {
					for (RegistryEntry<Item> entry : Registries.ITEM.iterateEntries(DECORATED_POT_SHERDS)) {
						entries.add(createPotWithSherd(entry.value()));
					}

					for (RegistryEntry<Item> entry : Registries.ITEM.iterateEntries(DECORATED_POT_SHERDS)) {
						entries.add(createPotWithFrontSherd(entry.value()));
					}
				});
	}

	private static ItemStack createPotWithSherd(Item sherd) {
		ItemStack stack = new ItemStack(Items.DECORATED_POT);
		stack.set(DataComponentTypes.POT_DECORATIONS, new Sherds(sherd, sherd, sherd, sherd));
		return stack;
	}

	private static ItemStack createPotWithFrontSherd(Item sherd) {
		ItemStack stack = new ItemStack(Items.DECORATED_POT);
		stack.set(DataComponentTypes.POT_DECORATIONS, new Sherds(Items.BRICK, Items.BRICK, Items.BRICK, sherd));
		return stack;
	}
}

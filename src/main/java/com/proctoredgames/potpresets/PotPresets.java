package com.proctoredgames.potpresets;

import com.proctoredgames.potpresets.item.ModItemGroups;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtList;
import net.minecraft.nbt.NbtString;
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
			TagKey.of(RegistryKeys.ITEM, new Identifier("minecraft", "decorated_pot_sherds"));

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
		String sherdId = Registries.ITEM.getId(sherd).toString();

		NbtList sherdsList = new NbtList();
		for (int i = 0; i < 4; i++) {
			sherdsList.add(NbtString.of(sherdId));
		}

		return buildPotStack(sherdsList);
	}

	private static ItemStack createPotWithFrontSherd(Item sherd) {
		String sherdId = Registries.ITEM.getId(sherd).toString();
		String brickId = Registries.ITEM.getId(Items.BRICK).toString();

		NbtList sherdsList = new NbtList();
		sherdsList.add(NbtString.of(brickId));
		sherdsList.add(NbtString.of(brickId));
		sherdsList.add(NbtString.of(brickId));
		sherdsList.add(NbtString.of(sherdId));

		return buildPotStack(sherdsList);
	}

	private static ItemStack buildPotStack(NbtList sherdsList) {
		NbtCompound blockEntityTag = new NbtCompound();
		blockEntityTag.put("sherds", sherdsList);

		NbtCompound itemNbt = new NbtCompound();
		itemNbt.put("BlockEntityTag", blockEntityTag);

		ItemStack stack = new ItemStack(Items.DECORATED_POT);
		stack.setNbt(itemNbt);
		return stack;
	}
}

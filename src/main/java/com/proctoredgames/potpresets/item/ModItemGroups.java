package com.proctoredgames.potpresets.item;

import com.proctoredgames.potpresets.PotPresets;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.block.entity.Sherds;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItemGroups {

    public static final RegistryKey<ItemGroup> POT_PRESETS_GROUP_KEY =
            RegistryKey.of(Registries.ITEM_GROUP.getKey(), Identifier.of(PotPresets.MOD_ID, "pot_presets"));

    public static final ItemGroup POT_PRESETS_GROUP = Registry.register(
            Registries.ITEM_GROUP,
            Identifier.of(PotPresets.MOD_ID, "pot_presets"),
            FabricItemGroup.builder()
                    .icon(() -> {
                        ItemStack icon = new ItemStack(Items.DECORATED_POT);
                        icon.set(DataComponentTypes.POT_DECORATIONS, new Sherds(
                                Items.PRIZE_POTTERY_SHERD,
                                Items.PRIZE_POTTERY_SHERD,
                                Items.PRIZE_POTTERY_SHERD,
                                Items.PRIZE_POTTERY_SHERD
                        ));
                        return icon;
                    })
                    .displayName(Text.translatable("itemgroup.potpresets.pot_presets"))
                    .entries((displayContext, entries) -> {})
                    .build());

    public static void registerItemGroups() {
        PotPresets.LOGGER.info("Registering Item Groups for " + PotPresets.MOD_ID);
    }
}

package com.proctoredgames.potpresets.item;

import com.proctoredgames.potpresets.PotPresets;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.nbt.NbtList;
import net.minecraft.nbt.NbtString;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

public class ModItemGroups {

    public static final RegistryKey<ItemGroup> POT_PRESETS_GROUP_KEY =
            RegistryKey.of(Registries.ITEM_GROUP.getKey(), new Identifier(PotPresets.MOD_ID, "pot_presets"));

    public static final ItemGroup POT_PRESETS_GROUP = Registry.register(
            Registries.ITEM_GROUP,
            new Identifier(PotPresets.MOD_ID, "pot_presets"),
            FabricItemGroup.builder()
                    .icon(() -> {
                        NbtList sherds = new NbtList();
                        for (int i = 0; i < 4; i++) {
                            sherds.add(NbtString.of("minecraft:prize_pottery_sherd"));
                        }
                        NbtCompound blockEntityTag = new NbtCompound();
                        blockEntityTag.put("sherds", sherds);
                        NbtCompound nbt = new NbtCompound();
                        nbt.put("BlockEntityTag", blockEntityTag);
                        ItemStack icon = new ItemStack(Items.DECORATED_POT);
                        icon.setNbt(nbt);
                        return icon;
                    })
                    .displayName(Text.translatable("itemgroup.potpresets.pot_presets"))
                    .entries((displayContext, entries) -> {})
                    .build());

    public static void registerItemGroups() {
        PotPresets.LOGGER.info("Registering Item Groups for " + PotPresets.MOD_ID);
    }
}

package com.example.arcanearsenal;

import com.example.arcanearsenal.item.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Tiers;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, ArcaneArsenal.MOD_ID);
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ArcaneArsenal.MOD_ID);

    // Numbers are: tier, bonus damage, attack speed modifier.
    public static final RegistryObject<Item> STORMCALLER = ITEMS.register("stormcaller",
            () -> new StormcallerItem(Tiers.DIAMOND, 3, -2.4F, props()));
    public static final RegistryObject<Item> FROSTFANG = ITEMS.register("frostfang",
            () -> new FrostfangItem(Tiers.DIAMOND, 1, -1.6F, props()));
    public static final RegistryObject<Item> INFERNO_CLEAVER = ITEMS.register("inferno_cleaver",
            () -> new InfernoCleaverItem(Tiers.DIAMOND, 6.0F, -3.0F, props().fireResistant()));
    public static final RegistryObject<Item> SOUL_REAPER = ITEMS.register("soul_reaper",
            () -> new SoulReaperItem(Tiers.NETHERITE, 3, -2.8F, props().fireResistant()));
    public static final RegistryObject<Item> EARTHSHAKER = ITEMS.register("earthshaker",
            () -> new EarthshakerItem(Tiers.DIAMOND, 6, -3.2F, props()));
    public static final RegistryObject<Item> RIFTBLADE = ITEMS.register("riftblade",
            () -> new RiftbladeItem(Tiers.DIAMOND, 2, -2.2F, props()));

    public static final RegistryObject<CreativeModeTab> TAB = TABS.register("weapons",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.arcanearsenal"))
                    .icon(() -> new ItemStack(STORMCALLER.get()))
                    .displayItems((params, output) ->
                            ITEMS.getEntries().forEach(item -> output.accept(item.get())))
                    .build());

    private static Item.Properties props() {
        return new Item.Properties().rarity(Rarity.RARE);
    }
}

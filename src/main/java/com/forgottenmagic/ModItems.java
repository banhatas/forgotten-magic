package com.forgottenmagic;

import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries; // Needed for the ResourceKey
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ToolMaterial;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.function.Function; // Needed for the Function parameter

public class ModItems {
    public static final Logger LOGGER = LoggerFactory.getLogger(ForgottenMagic.MOD_ID);

    /* =========================================================================
       1. THE HELPER METHOD
       This does the heavy lifting so you don't have to repeat it.
       ========================================================================= */
    public static <T extends Item> T register(String name, Function<Item.Properties, T> itemFactory, Item.Properties settings) {
        // Create the item key
        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(ForgottenMagic.MOD_ID, name));

        // Create the item instance and bind the key to its properties
        T item = itemFactory.apply(settings.setId(itemKey));

        // Register the item
        Registry.register(BuiltInRegistries.ITEM, itemKey, item);

        return item;
    }

    /* =========================================================================
       2. YOUR ITEMS
       Now, adding new items is just one single, clean line of code!
       ========================================================================= */
    // wand
    public static final Item MAGIC_WAND = register("magic_wand", LightningWand::new, new Item.Properties().durability(512));
    public static final Item SPELLBOOK = register("spellbook", Item::new, new Item.Properties());
    
    // Example of how easy it is to add another item later:
    // public static final Item MANA_CRYSTAL = register("mana_crystal", Item::new, new Item.Properties());
    public static void initialize() {
        // Get the event for modifying entries in the tools group.
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.TOOLS_AND_UTILITIES)
            .register((creativeTab) -> {
                creativeTab.accept(MAGIC_WAND);
                creativeTab.accept(SPELLBOOK);
            });
    }
}
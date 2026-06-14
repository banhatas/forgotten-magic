package com.forgottenmagic;

import org.jspecify.annotations.NonNull;
import org.jspecify.annotations.Nullable;

import com.forgottenmagic.menus.SpellbookMenu;

import net.minecraft.core.NonNullList;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public class Spellbook extends Item implements ImplementedContainer, MenuProvider {
    public static final int CONTAINER_SIZE = 3 * 3;
    private final NonNullList<ItemStack> items = NonNullList.withSize(1, ItemStack.EMPTY);
    
    public Spellbook(Properties properties) {
        super(properties);
    }

    @Override 
    public NonNullList<ItemStack> getItems() {
        return this.items;
    }

    @Override
    @NonNull
    public Component getDisplayName() {
        return Component.translatable("item.forgotten-magic.spellbook");
    }

    @Override
    public @Nullable AbstractContainerMenu createMenu(int containerId, Inventory inventory, Player player) {
        return new SpellbookMenu(containerId, inventory, this);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);

        if (level.isClientSide()) {
            return InteractionResult.PASS;
        }

        player.openMenu(stack);

        return InteractionResult.SUCCESS;
    }
}

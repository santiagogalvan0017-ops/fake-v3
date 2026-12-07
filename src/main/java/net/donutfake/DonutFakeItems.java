package net.donutfake;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.item.v1.DefaultItemComponentEvents;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.entity.player.PlayerInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.nbt.NbtCompound;
import net.minecraft.server.network.ServerPlayerEntity;

public class DonutFakeItems implements ModInitializer {
    @Override
    public void onInitialize() {
        // The fake item gets EVERY property of the real item: name, rarity colour, armor/equip sound,
        // glider, durability, food, attributes... (so no "+5 armor" line on the elytra).
        DefaultItemComponentEvents.MODIFY.register(ctx -> {
            copy(ctx, Items.CHAINMAIL_CHESTPLATE, Items.ELYTRA);
            copy(ctx, Items.COPPER_HELMET, Items.NETHERITE_HELMET);
            copy(ctx, Items.COPPER_CHESTPLATE, Items.NETHERITE_CHESTPLATE);
            copy(ctx, Items.COPPER_LEGGINGS, Items.NETHERITE_LEGGINGS);
            copy(ctx, Items.COPPER_BOOTS, Items.NETHERITE_BOOTS);
            copy(ctx, Items.SPIDER_EYE, Items.ENCHANTED_GOLDEN_APPLE);
            copy(ctx, Items.BRICK, Items.NETHERITE_INGOT);
            copy(ctx, Items.IRON_SWORD, Items.TRIDENT);
        });

        // Heads: placed skulls and armor-stand heads cannot be changed by a resource pack,
        // so the item itself is swapped for the real head item.
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            for (ServerPlayerEntity p : server.getPlayerManager().getPlayerList()) {
                swapHeads(p.getInventory());
            }
        });
    }

    private static void copy(DefaultItemComponentEvents.ModifyContext ctx, Item fake, Item real) {
        ctx.modify(fake, b -> b.addAll(real.getComponents()));
    }

    private static void swapHeads(PlayerInventory inv) {
        for (int i = 0; i < inv.size(); i++) {
            ItemStack s = inv.getStack(i);
            if (s.isEmpty()) continue;
            if (s.isOf(Items.WITHER_SKELETON_SKULL)) {
                inv.setStack(i, make(Items.PIGLIN_HEAD, "piglin", s.getCount()));
            } else if (s.isOf(Items.PIGLIN_HEAD) && Prices.marker(s).isEmpty()) {
                inv.setStack(i, make(Items.DRAGON_HEAD, "dragon", s.getCount()));
            }
        }
    }

    private static ItemStack make(Item item, String tag, int count) {
        ItemStack n = new ItemStack(item, count);
        NbtCompound c = new NbtCompound();
        c.putString(Prices.MARKER, tag);
        n.set(DataComponentTypes.CUSTOM_DATA, NbtComponent.of(c));
        return n;
    }
}

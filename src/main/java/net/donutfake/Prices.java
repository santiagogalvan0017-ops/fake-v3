package net.donutfake;

import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.NbtComponent;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;

import java.util.HashMap;
import java.util.Map;

/** Fake prices (per ONE item). Edit the numbers here if a price is wrong. */
public final class Prices {
    public static final String MARKER = "donut_fake";
    public static final Map<Item, Double> PRICE = new HashMap<>();

    static {
        PRICE.put(Items.CHAINMAIL_CHESTPLATE, 648_000_000.0);   // Elytra
        PRICE.put(Items.COPPER_HELMET, 14_300_000.0);           // Netherite Helmet
        PRICE.put(Items.COPPER_CHESTPLATE, 13_500_000.0);       // Netherite Chestplate
        PRICE.put(Items.COPPER_LEGGINGS, 16_000_000.0);         // Netherite Leggings
        PRICE.put(Items.COPPER_BOOTS, 15_000_000.0);            // Netherite Boots
        PRICE.put(Items.BRICK, 17_700_000.0);                   // Netherite Ingot
        PRICE.put(Items.IRON_SWORD, 1_700_000.0);               // Trident
        PRICE.put(Items.SPIDER_EYE, 1_000_000.0);               // Enchanted Golden Apple  (GUESS - edit me)
        PRICE.put(Items.DRIPSTONE_BLOCK, 7_700_000.0);          // Gilded Blackstone
        PRICE.put(Items.OBSIDIAN, 7_900_000.0);                 // Ancient Debris
        PRICE.put(Items.DEEPSLATE_LAPIS_ORE, 2_700_000.0);      // Deepslate Emerald Ore
        PRICE.put(Items.RESPAWN_ANCHOR, 177_000_000.0);         // Block of Netherite
        PRICE.put(Items.REDSTONE_BLOCK, 500_000.0);             // Block of Emerald  (GUESS - edit me)
        PRICE.put(Items.IRON_BLOCK, 1_000_000.0);               // Block of Diamond  (GUESS - edit me)
        PRICE.put(Items.WAXED_COPPER_GRATE, 1_000.0);           // Skeleton Spawner
        PRICE.put(Items.WITHER_SKELETON_SKULL, 1_400_000.0);    // Piglin Head (before it is swapped)
    }

    public static String marker(ItemStack stack) {
        NbtComponent c = stack.getOrDefault(DataComponentTypes.CUSTOM_DATA, NbtComponent.DEFAULT);
        return c.copyNbt().getString(MARKER, "");
    }

    /** Price of ONE item, or -1 if this stack has no fake price. */
    public static double unit(ItemStack stack) {
        Item i = stack.getItem();
        if (i == Items.PIGLIN_HEAD) return marker(stack).equals("piglin") ? 1_400_000.0 : 187_000_000.0;
        if (i == Items.DRAGON_HEAD) return marker(stack).equals("dragon") ? 187_000_000.0 : -1;
        return PRICE.getOrDefault(i, -1.0);
    }

    /** 1500 -> "1.5K", 648000000 -> "648M" */
    public static String format(double v) {
        String[] suf = {"", "K", "M", "B", "T"};
        int i = 0;
        while (v >= 1000 && i < suf.length - 1) { v /= 1000; i++; }
        String s = String.format(java.util.Locale.ROOT, "%.1f", Math.floor(v * 10 + 1e-6) / 10.0);
        if (s.endsWith(".0")) s = s.substring(0, s.length() - 2);
        return s + suf[i];
    }
}

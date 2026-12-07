package net.donutfake;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.screen.ingame.GenericContainerScreen;
import net.minecraft.component.DataComponentTypes;
import net.minecraft.component.type.LoreComponent;
import net.minecraft.inventory.SimpleInventory;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraft.item.Items;
import net.minecraft.screen.GenericContainerScreenHandler;
import net.minecraft.screen.slot.Slot;
import net.minecraft.screen.slot.SlotActionType;
import net.minecraft.text.Style;
import net.minecraft.text.Text;
import net.minecraft.util.Formatting;

import java.util.List;

/** Look-only 6-row spawner menu. Clicks do nothing (and never reach the server). */
public class FakeSpawnerScreen extends GenericContainerScreen {
    public static final String TITLE = "1 SKELETON SPAWNERS";

    private FakeSpawnerScreen(GenericContainerScreenHandler h, MinecraftClient mc) {
        super(h, mc.player.getInventory(), Text.literal(TITLE));
    }

    public static FakeSpawnerScreen create(MinecraftClient mc) {
        SimpleInventory inv = new SimpleInventory(54);
        inv.setStack(48, icon(Items.GOLD_INGOT, "Sell all", null));
        inv.setStack(49, icon(Items.SKELETON_SKULL, "1 skeleton Spawners", "(0% filled)"));
        inv.setStack(50, icon(Items.DROPPER, "Drop all", null));
        // syncId 0 = the player's own inventory handler, so nothing can mismatch on the server
        return new FakeSpawnerScreen(GenericContainerScreenHandler.createGeneric9x6(0, mc.player.getInventory(), inv), mc);
    }

    private static ItemStack icon(Item item, String name, String lore) {
        Style s = Style.EMPTY.withItalic(false).withColor(Formatting.GREEN);
        ItemStack st = new ItemStack(item);
        st.set(DataComponentTypes.CUSTOM_NAME, Text.literal(name).setStyle(s));
        if (lore != null) st.set(DataComponentTypes.LORE, new LoreComponent(List.of(Text.literal(lore).setStyle(s))));
        return st;
    }

    @Override
    protected void onMouseClick(Slot slot, int slotId, int button, SlotActionType actionType) {
        // look-only
    }
}

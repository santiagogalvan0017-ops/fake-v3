package net.donutfake;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import net.fabricmc.fabric.api.event.player.UseBlockCallback;
import net.minecraft.block.Blocks;
import net.minecraft.client.MinecraftClient;
import net.minecraft.text.Text;
import net.minecraft.util.ActionResult;
import net.minecraft.util.Formatting;

public class DonutFakeItemsClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        // Price line "$ 648M" under the item. This callback only runs for real tooltips (inventory hover),
        // never for the item you hold in your hand.
        ItemTooltipCallback.EVENT.register((stack, ctx, type, lines) -> {
            double unit = Prices.unit(stack);
            if (unit < 0) return;
            lines.add(Text.literal("$").formatted(Formatting.GREEN)
                    .append(Text.literal(" " + Prices.format(unit * stack.getCount())).formatted(Formatting.WHITE)));
        });

        // Right-click on the fake spawner opens the fake menu.
        UseBlockCallback.EVENT.register((player, world, hand, hit) -> {
            if (world.isClient && world.getBlockState(hit.getBlockPos()).isOf(Blocks.WAXED_COPPER_GRATE)) {
                MinecraftClient mc = MinecraftClient.getInstance();
                mc.setScreen(FakeSpawnerScreen.create(mc));
                return ActionResult.SUCCESS;
            }
            return ActionResult.PASS;
        });
    }
}

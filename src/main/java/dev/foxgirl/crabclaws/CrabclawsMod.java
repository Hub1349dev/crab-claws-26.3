package dev.foxgirl.crabclaws;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;

public class CrabclawsMod implements ModInitializer {
    // 26.3: las claves de CreativeModeTabs ahora son privadas
    private static final ResourceKey<CreativeModeTab> TOOLS_AND_UTILITIES =
            ResourceKey.create(Registries.CREATIVE_MODE_TAB, Identifier.withDefaultNamespace("tools_and_utilities"));

    @Override
    public void onInitialize() {
        new CrabclawsImpl();

        CreativeModeTabEvents.modifyOutputEvent(TOOLS_AND_UTILITIES)
                .register(output -> output.prepend(CrabclawsImpl.getInstance().getCrabClawItem()));

        ServerTickEvents.START_SERVER_TICK.register(server -> {
            for (ServerPlayer player : server.getPlayerList().getPlayers()) {
                CrabclawsImpl.getInstance().onPlayerPost(player);
            }
        });

        LootTableEvents.MODIFY.register((key, tableBuilder, source, registries) -> {
            CrabclawsImpl impl = CrabclawsImpl.getInstance();
            if (impl.shouldInjectLoot(key)) {
                tableBuilder.withPool(impl.buildClawLootPool());
            }
        });
    }
}

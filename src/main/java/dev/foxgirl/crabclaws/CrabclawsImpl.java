package dev.foxgirl.crabclaws;

import java.util.function.Supplier;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.EmptyLootItem;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

public class CrabclawsImpl {
    private static CrabclawsImpl INSTANCE = null;

    public static CrabclawsImpl getInstance() {
        return INSTANCE;
    }

    public final AttributeModifier reachAttributeModifier;

    public static final Identifier UNDERWATER_RUIN_SMALL = Identifier.parse("minecraft:chests/underwater_ruin_small");
    public static final Identifier UNDERWATER_RUIN_BIG = Identifier.parse("minecraft:chests/underwater_ruin_big");

    public CrabclawsImpl() {
        INSTANCE = this;
        ItemInit.register();
        reachAttributeModifier = new AttributeModifier(
                Identifier.parse("crabclaws:extra_reach"),
                CrabclawsConfig.getConfig().clawExtraReachAmount,
                AttributeModifier.Operation.ADD_VALUE);
    }

    public Item getCrabClawItem() {
        return ItemInit.crabClawItem.get();
    }

    public void onPlayerPost(Player player) {
        AttributeInstance attribute = player.getAttribute(Attributes.BLOCK_INTERACTION_RANGE);
        if (attribute == null) return;

        if (player.getMainHandItem().getItem() instanceof CrabClawItem
                || player.getOffhandItem().getItem() instanceof CrabClawItem) {
            if (!attribute.hasModifier(reachAttributeModifier.id())) {
                attribute.addTransientModifier(reachAttributeModifier);
            }
        } else if (attribute.hasModifier(reachAttributeModifier.id())) {
            attribute.removeModifier(reachAttributeModifier.id());
        }
    }

    public LootPool.Builder buildClawLootPool() {
        // 26.3: los rolls ahora son Holder<ContextIntProvider> (antes ConstantValue.exactly(1.0F))
        return LootPool.lootPool()
                .setRolls(ContextIntProviders.exactly(1))
                .add(EmptyLootItem.emptyItem().setWeight(CrabclawsConfig.getConfig().probabilityOfClawsInRuins))
                .add(LootItem.lootTableItem(getCrabClawItem()).setWeight(1));
    }

    public boolean shouldInjectLoot(ResourceKey<LootTable> key) {
        return CrabclawsConfig.getConfig().shouldSpawnClawsInRuins
                && (key.identifier().equals(UNDERWATER_RUIN_SMALL) || key.identifier().equals(UNDERWATER_RUIN_BIG));
    }

    public static Supplier<Item> registerItem(String name, Supplier<Item> item) {
        Identifier id = Identifier.fromNamespaceAndPath("crabclaws", name);
        return dev.foxgirl.crabclaws.platform.Services.REGISTRY.registerItem(id, item);
    }
}

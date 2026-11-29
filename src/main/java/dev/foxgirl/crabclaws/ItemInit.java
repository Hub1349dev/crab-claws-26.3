package dev.foxgirl.crabclaws;

import dev.foxgirl.crabclaws.platform.Services;
import java.util.function.Supplier;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;

public class ItemInit {
    public static final Supplier<Item> crabClawItem = registerItem("crab_claw", () -> new CrabClawItem(
            new Item.Properties()
                    .stacksTo(1)
                    .rarity(Rarity.COMMON)
                    .setId(ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath("crabclaws", "crab_claw")))));

    public static Supplier<Item> registerItem(String name, Supplier<Item> item) {
        Identifier id = Identifier.fromNamespaceAndPath("crabclaws", name);
        return Services.REGISTRY.registerItem(id, item);
    }

    /** Fuerza la carga de la clase (y el registro del ítem). */
    public static void register() {
    }
}

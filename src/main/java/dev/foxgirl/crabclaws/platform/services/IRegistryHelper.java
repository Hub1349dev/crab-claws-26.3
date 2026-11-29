package dev.foxgirl.crabclaws.platform.services;

import java.util.function.Supplier;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;

public interface IRegistryHelper {
    Supplier<Item> registerItem(Identifier id, Supplier<Item> item);
}

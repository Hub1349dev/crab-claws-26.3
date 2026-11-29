package dev.foxgirl.crabclaws;

import dev.foxgirl.crabclaws.platform.services.IRegistryHelper;
import java.util.function.Supplier;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.Item;

public class FabricRegistryHelper implements IRegistryHelper {
    @Override
    public Supplier<Item> registerItem(Identifier id, Supplier<Item> item) {
        Item registered = Registry.register(BuiltInRegistries.ITEM, id, item.get());
        return () -> registered;
    }
}

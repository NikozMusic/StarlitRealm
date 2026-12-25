package net.zmods.starlit.item;

import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.zmods.starlit.StarlitRealm;

public class GenericItems {

    private static Item registerItem(String name, Item item) {
        return Registry.register(Registries.ITEM, Identifier.of(StarlitRealm.MODID, name), item);
    }

    public static void registerItems() {
        StarlitRealm.LOGGER.info("Registering generic items for Starlit");
    }
}

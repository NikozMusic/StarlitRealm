package net.zmods.starlit.block;

import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;
import net.zmods.starlit.StarlitRealm;

public class GenericBlocks {


    private static Block registerBlock(String name, Block block) {
        registerBlockItem(name, block);
        return Registry.register(Registries.BLOCK, Identifier.of(StarlitRealm.MODID, name), block);
    }

    public static void registerBlockItem(String name, Block block) {
        Registry.register(Registries.ITEM, Identifier.of(StarlitRealm.MODID, name),
                new BlockItem(block, new Item.Settings()));
    }

    public static void registerBlocks() {
        StarlitRealm.LOGGER.info("Registering generic blocks for Starlit");
    }
}

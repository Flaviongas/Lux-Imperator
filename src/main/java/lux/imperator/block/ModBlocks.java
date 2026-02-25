package lux.imperator.block;

import lux.imperator.LuxImperator;
import net.fabricmc.fabric.api.item.v1.FabricItemSettings;
import net.fabricmc.fabric.api.object.builder.v1.block.FabricBlockSettings;
import net.minecraft.block.Block;
import net.minecraft.item.BlockItem;
import net.minecraft.item.Item;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.util.Identifier;

    public class ModBlocks {
        public static final Block RED_LIGHT = registerBlock("red_light",
                new Block(FabricBlockSettings.create()
                        .luminance(state -> 15)
                        .nonOpaque()
                        .noCollision()
                        .strength(-1.0F, 3600000.0F)));
        public static final Block YELLOW_LIGHT = registerBlock("yellow_light",
                new Block(FabricBlockSettings.create()
                        .luminance(state -> 15)
                        .nonOpaque()
                        .noCollision()
                        .strength(-1.0F, 3600000.0F)));

        private static Block registerBlock(String name, Block block) {
            registerBlockItem(name, block);
            return Registry.register(Registries.BLOCK, new Identifier(LuxImperator.MOD_ID, name), block);
        }

        private static Item registerBlockItem(String name, Block block) {
            return Registry.register(Registries.ITEM, new Identifier(LuxImperator.MOD_ID, name),
                    new BlockItem(block, new FabricItemSettings()));
        }

        public static void registerModBlocks() {
            LuxImperator.LOGGER.info("Registering ModBlocks for " + LuxImperator.MOD_ID);
        }
    }

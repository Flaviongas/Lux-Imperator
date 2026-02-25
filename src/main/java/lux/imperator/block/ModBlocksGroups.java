package lux.imperator.block;


import lux.imperator.LuxImperator;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;
import net.minecraft.item.ItemGroup;
import net.minecraft.item.ItemStack;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.text.Text;
import net.minecraft.util.Identifier;

        public class ModBlocksGroups {
        public static final ItemGroup GLOWSTONE_GROUP = Registry.register(Registries.ITEM_GROUP,
                new Identifier(LuxImperator.MOD_ID, "lux"),
                FabricItemGroup.builder().displayName(Text.translatable("Flavio's Blocks"))
                        .icon(() -> new ItemStack(ModBlocks.RED_LIGHT)).entries((displayContext, entries) -> {
                            entries.add(ModBlocks.RED_LIGHT);
                            entries.add(ModBlocks.YELLOW_LIGHT);


                        }).build());


        public static void registerBlockGroups() {
            LuxImperator.LOGGER.info("Registering Item Groups for " + LuxImperator.MOD_ID);
        }
    }

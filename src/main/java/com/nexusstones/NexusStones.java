package com.nexusstones;

import com.nexusstones.blocks.NexusStoneBlock;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

@Mod(NexusStones.MODID)
public final class NexusStones {
    public static final String MODID = "nexusstones";

    private static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, MODID);
    private static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, MODID);
    private static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MODID);

    public static final RegistryObject<Block> NEXUS_STONE = BLOCKS.register("nexus_stone",
            () -> new NexusStoneBlock(BlockBehaviour.Properties.of()
                    .setId(BLOCKS.key("nexus_stone"))
                    .mapColor(MapColor.COLOR_PURPLE)
                    .strength(3.5F, 6.0F)
                    .requiresCorrectToolForDrops()
                    .lightLevel(state -> 10)
                    .noOcclusion()));

    public static final RegistryObject<Item> NEXUS_STONE_ITEM = ITEMS.register("nexus_stone",
            () -> new BlockItem(NEXUS_STONE.get(), new Item.Properties()
                    .setId(ITEMS.key("nexus_stone"))
                    .useBlockDescriptionPrefix()));

    public static final RegistryObject<Item> NEXUS_CRYSTAL = ITEMS.register("nexus_crystal",
            () -> new Item(new Item.Properties().setId(ITEMS.key("nexus_crystal"))));

    public static final RegistryObject<Item> ANCIENT_FRAGMENT = ITEMS.register("ancient_fragment",
            () -> new Item(new Item.Properties().setId(ITEMS.key("ancient_fragment"))));

    public static final RegistryObject<CreativeModeTab> TAB = TABS.register("main",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.nexusstones"))
                    .icon(() -> NEXUS_CRYSTAL.get().getDefaultInstance())
                    .displayItems((parameters, output) -> {
                        output.accept(NEXUS_STONE_ITEM.get());
                        output.accept(NEXUS_CRYSTAL.get());
                        output.accept(ANCIENT_FRAGMENT.get());
                    })
                    .build());

    public NexusStones(FMLJavaModLoadingContext context) {
        var modBus = context.getModBusGroup();
        BLOCKS.register(modBus);
        ITEMS.register(modBus);
        TABS.register(modBus);
    }
}

package net.damon.damonmod.block;

import net.damon.damonmod.DamonMod;
import net.damon.damonmod.item.ModItems;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.security.PublicKey;
import java.util.function.Supplier;

public class ModBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(DamonMod.MODID);

    public static final DeferredBlock<Block> SMEE_BLOCK = registerBlock("smee_block",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(1.5F)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.AMETHYST)
                    ));

    public static final DeferredBlock<Block> SMEE_ORE = registerBlock("smee_ore",
            () -> new Block(BlockBehaviour.Properties.of()
                    .strength(1.5F)
                    .requiresCorrectToolForDrops()
                    .sound(SoundType.MUD)
            ));

    private static <T extends Block> DeferredBlock<T> registerBlock(String name, Supplier<T> block){
        DeferredBlock<T> toReturn = BLOCKS.register(name, block);
        registerBlockItem(name, toReturn);
        return toReturn;
    }

    //automatically registers the item part of the blocks
    private static <T extends Block> void registerBlockItem(String name, DeferredBlock<T> block){
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));

    }


    public static void register(IEventBus eventBus){
        BLOCKS.register(eventBus);
    }
}

package net.damon.damonmod.item;

import net.damon.damonmod.DamonMod;
import net.minecraft.world.item.Item;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public class ModItems {
    public static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(DamonMod.MODID);

    public static final DeferredItem<Item> SMEE = ITEMS.register("smee",
            () -> new Item(new Item.Properties()));
    public static final DeferredItem<Item> RAW_SMEE = ITEMS.register("raw_smee",
            () -> new Item(new Item.Properties()));

    public static void register(IEventBus eventBus) {
        ITEMS.register(eventBus);
    }

}

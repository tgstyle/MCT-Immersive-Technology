package mctmods.immersivetechnology.core.registration;

import mctmods.immersivetechnology.core.util.Reference;

import com.immersiveconvergence.api.block.BaseItem;
import com.immersiveconvergence.api.registration.ItemEntry;
import java.util.HashMap;
import java.util.List;
import java.util.stream.Collectors;
import net.minecraft.Util;
import net.minecraft.world.item.Item;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> REGISTER = DeferredRegister.create(ForgeRegistries.ITEMS, Reference.MODID);
    private static final HashMap<String, RegistryObject<? extends Item>> ITEM_REGISTRY_MAP = new HashMap<>();

    public static HashMap<String, RegistryObject<? extends Item>> getItemRegistryMap() { return ITEM_REGISTRY_MAP; }

    public static final ItemEntry<BaseItem> SALT = new ItemEntry<>(REGISTER.register("salt", () -> Util.make(new BaseItem(Util.make(new Item.Properties(), $ -> { })), $ -> { })));

    public static void initItems() { }

    public static List<Item> getITItems() { return REGISTER.getEntries().stream().map(RegistryObject::get).collect(Collectors.toList()); }

    public static void init(IEventBus event) {
        initItems();
        REGISTER.register(event);
        ITEM_REGISTRY_MAP.put("salt", SALT.regObject());
    }

}

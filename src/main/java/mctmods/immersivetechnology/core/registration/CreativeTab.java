package mctmods.immersivetechnology.core.registration;

import mctmods.immersivetechnology.core.util.Reference;
import mctmods.immersivetechnology.core.util.TranslationKey;

import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

@SuppressWarnings("unused") public class CreativeTab {
    public static final DeferredRegister<CreativeModeTab> REGISTER = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, Reference.MODID);

    public static RegistryObject<CreativeModeTab> MAIN = REGISTER.register(
            "main",
            () -> new CreativeModeTab.Builder(CreativeModeTab.Row.TOP, 0)
                    .icon(() -> ModBlocks.Metal.VALVE_FLUID != null ? ModBlocks.Metal.VALVE_FLUID.get().asItem().getDefaultInstance() : ModItems.SALT.get().getDefaultInstance())
                    .title(Component.translatable(TranslationKey.CREATIVE_TAB.getLocation()))
                    .displayItems(CreativeTab::fillITTab)
                    .build()
    );

    private static void fillITTab(CreativeModeTab.ItemDisplayParameters parms, CreativeModeTab.Output out) { ModItems.getITItems().forEach(item -> out.accept(item.getDefaultInstance())); }
}

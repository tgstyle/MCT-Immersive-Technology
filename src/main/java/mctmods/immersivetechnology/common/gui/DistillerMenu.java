package mctmods.immersivetechnology.common.gui;

import mctmods.immersivetechnology.common.multiblocks.metal.logic.DistillerLogic;

import com.immersiveconvergence.api.energy.ICEnergyStorage;
import com.immersiveconvergence.api.energy.IICEnergyStorage;
import com.immersiveconvergence.api.gui.BaseContainerMenu;
import com.immersiveconvergence.api.gui.MenuSyncData;
import com.immersiveconvergence.api.gui.ModSlot;
import com.immersiveconvergence.api.util.ConstrainedItemHandler;
import com.immersiveconvergence.api.util.ICUtils;
import com.immersiveconvergence.api.util.TankPair;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.item.ItemStack;
import net.neoforged.neoforge.items.IItemHandler;
import javax.annotation.Nonnull;
import java.util.List;

public class DistillerMenu extends BaseContainerMenu {
    public final TankPair tanks;
    public final IICEnergyStorage energy;

    public static DistillerMenu makeServer(MenuType<?> type, int id, Inventory invPlayer, MultiblockMenuContext<DistillerLogic.State> ctx) {
        final DistillerLogic.State state = ctx.mbContext().getState();
        return new DistillerMenu(multiblockCtx(type, id, ctx), invPlayer, state.getInventory(), state.getTanks(), state.getEnergyStorage());
    }

    public static DistillerMenu makeClient(MenuType<?> type, int id, Inventory invPlayer) {
        return new DistillerMenu(
                clientCtx(type, id),
                invPlayer,
                new ConstrainedItemHandler(
                        List.of(
                                ConstrainedItemHandler.IOConstraint.FLUID_INPUT,
                                ConstrainedItemHandler.IOConstraint.OUTPUT,
                                ConstrainedItemHandler.IOConstraint.FLUID_INPUT,
                                ConstrainedItemHandler.IOConstraint.OUTPUT,
                                ConstrainedItemHandler.IOConstraint.OUTPUT
                        ),
                        () -> {}
                ),
                new TankPair(v -> {}, DistillerLogic.inputTankCapacity(), DistillerLogic.outputTankCapacity()),
                new ICEnergyStorage(DistillerLogic.energyCapacity())
        );
    }

    protected DistillerMenu(MenuContext ctx, Inventory inventoryPlayer, IItemHandler inv, TankPair tanks, IICEnergyStorage energy) {
        super(ctx);
        this.tanks = tanks;
        this.energy = energy;
        this.addSlot(new ModSlot.FluidContainer(inv, DistillerLogic.SLOT_INPUT_FILLED, 26, 17, 2) { @Override public boolean mayPlace(@Nonnull ItemStack itemStack) { return super.mayPlace(itemStack) && ICUtils.acceptsMatchingFluid(itemStack, tanks.input()); }});
        this.addSlot(new ModSlot.Output(inv, DistillerLogic.SLOT_INPUT_EMPTY, 26, 53));
        this.addSlot(new ModSlot.FluidContainer(inv, DistillerLogic.SLOT_OUTPUT_EMPTY, 134, 17, 1));
        this.addSlot(new ModSlot.Output(inv, DistillerLogic.SLOT_OUTPUT_FILLED, 134, 53));
        this.addSlot(new ModSlot.Output(inv, DistillerLogic.OUTPUT_SLOT, 80, 35));
        addPlayerInventorySlots(inventoryPlayer);
        addGenericData(MenuSyncData.energy(energy));
        addGenericData(MenuSyncData.fluid(tanks.input()));
        addGenericData(MenuSyncData.fluid(tanks.output()));
    }
}

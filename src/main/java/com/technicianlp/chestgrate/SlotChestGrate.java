package com.technicianlp.chestgrate;

import net.minecraft.inventory.IInventory;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;

public class SlotChestGrate extends Slot {

    private final short type;

    public SlotChestGrate(IInventory inventory, int slotIndex, int x, int y, short type) {
        super(inventory, slotIndex, x, y);
        this.type = type;
    }

    @Override
    public boolean isItemValid(ItemStack stack) {
        return super.isItemValid(stack) && TileChestGrate.isItemValidForGrate(stack, type);
    }
}

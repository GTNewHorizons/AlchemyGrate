package com.technicianlp.chestgrate;

import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.InventoryPlayer;
import net.minecraft.inventory.Container;
import net.minecraft.inventory.Slot;
import net.minecraft.item.ItemStack;

public class ContainerChestGrate extends Container {

    private final TileChestGrate tile;

    public ContainerChestGrate(InventoryPlayer player, TileChestGrate tile) {
        this.tile = tile;

        for (int i = 0; i < tile.getSizeInventory(); ++i) {
            this.addSlotToContainer(new SlotChestGrate(tile, i, 44 + i * 18, 20, (short) tile.getBlockMetadata()));
        }

        for (int y = 0; y < 3; ++y) {
            for (int x = 0; x < 9; ++x) {
                this.addSlotToContainer(new Slot(player, x + y * 9 + 9, 8 + x * 18, y * 18 + 51));
            }
        }

        for (int x = 0; x < 9; ++x) {
            this.addSlotToContainer(new Slot(player, x, 8 + x * 18, 58 + 51));
        }
    }

    @Override
    public boolean canInteractWith(EntityPlayer player) {
        return this.tile.isUseableByPlayer(player);
    }

    @Override
    public ItemStack transferStackInSlot(EntityPlayer player, int index) {
        Slot slot = this.inventorySlots.get(index);

        if (slot == null || !slot.getHasStack()) {
            return null;
        }
        ItemStack stack = slot.getStack();

        if (index < tile.getSizeInventory()) {
            if (!this.mergeItemStack(stack, tile.getSizeInventory(), this.inventorySlots.size(), true)) {
                return null;
            }

            slot.onSlotChange(stack, stack);
        } else if (TileChestGrate.isItemValidForGrate(stack, tile.getBlockMetadata())) {
            if (!this.mergeItemStack(stack, 0, tile.getSizeInventory(), false)) {
                return null;
            }
        }

        if (stack.stackSize == 0) {
            slot.putStack(null);
        } else {
            slot.onSlotChanged();
        }

        return null;
    }
}

package main;

import components.InventorySlot;
import components.Product;
import interfaces.VendingMachineState;
import java.util.HashMap;
import java.util.Map;
import states.Ready;

public class VendingMachine{
    private final static int INVENTORY_SIZE = 10;
    private VendingMachineState currState;
    private final static Map<Integer, InventorySlot> inventory = new HashMap<>();

    static {
        for (int i=0;i<INVENTORY_SIZE;i++) {
            InventorySlot s = new InventorySlot(i);
            inventory.put(i, s);
        }
    }

    public VendingMachine() {
        this.currState = new Ready();
    }

    public static Map<Integer, InventorySlot> getInventory() {
        return VendingMachine.inventory;
    }

    public void setState(VendingMachineState state) {
        this.currState = state;
    }

    public void insertProduct(int slot, Product product, int quantity) {
        currState.insertProduct(this, slot, product, quantity);
    }

    public VendingMachineState getState() {
        return currState;
    }
}
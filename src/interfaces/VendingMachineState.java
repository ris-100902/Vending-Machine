package interfaces;

import components.Product;
import main.VendingMachine;

public interface VendingMachineState {
    public void insertProduct(VendingMachine vendingMachine, int slot, Product product, int quantity);
    public void selectProduct(VendingMachine vendingMachine);
    public void collectMoney(VendingMachine vendingMachine, int money);
    public void dispenseProduct(VendingMachine vendingMachine, String productCode);
    public void dispenseChange(VendingMachine vendingMachine);
    public void cancelTransaction(VendingMachine vendingMachine);
}